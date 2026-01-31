/**
 * Authentication Service
 * Handles all authentication-related API calls
 */

import apiService from './api.service';
import { API_ENDPOINTS, STORAGE_KEYS } from '@/utils/constants';
import type {LoginRequest, LoginResponse, RegisterRequest} from '@/types/auth.types';

class AuthService {
  /**
   * Login user
   * @returns LoginResponse with accessToken, expiresAt, expiresIn, profileCompleted
   */
  async login(credentials: LoginRequest): Promise<LoginResponse> {
    try {
      console.log('Sending login request:', credentials);

      const response = await apiService.post<LoginResponse>(
          API_ENDPOINTS.AUTH.LOGIN,
          credentials
      );

      console.log('Login response:', response);

      if (response.accessToken) {
        localStorage.setItem(STORAGE_KEYS.ACCESS_TOKEN, response.accessToken);
        localStorage.setItem('expiresAt', response.expiresAt.toString());

        // Lưu profileCompleted từ response
        if (response.profileCompleted !== undefined) {
          localStorage.setItem('profileCompleted', response.profileCompleted.toString());
        }
      }

      return response;
    } catch (error: any) {
      console.error('Login error:', error);
      console.error('Error response:', error.response?.data);
      throw error;
    }
  }

  /**
   * Register new user
   * Does NOT auto-login
   */
  async register(data: RegisterRequest): Promise<void> {
    try {
      await apiService.post(API_ENDPOINTS.AUTH.REGISTER, data);
    } catch (error) {
      console.error('Registration error:', error);
      throw error;
    }
  }

  /**
   * Logout user
   * Clears accessToken and refresh_token cookie
   */
  async logout(): Promise<void> {
    try {
      await apiService.post(API_ENDPOINTS.AUTH.LOGOUT);
    } catch (error) {
      console.error('Logout error:', error);
    } finally {
      localStorage.removeItem(STORAGE_KEYS.ACCESS_TOKEN);
      localStorage.removeItem(STORAGE_KEYS.USER);
      localStorage.removeItem('expiresAt');
      localStorage.removeItem('profileCompleted');
    }
  }

  /**
   * Refresh access token using httpOnly cookie
   * Called automatically by axios interceptor
   */
  async refreshToken(): Promise<LoginResponse> {
    try {
      const response = await apiService.post<LoginResponse>(API_ENDPOINTS.AUTH.REFRESH);

      // Update accessToken
      if (response.accessToken) {
        localStorage.setItem(STORAGE_KEYS.ACCESS_TOKEN, response.accessToken);
        localStorage.setItem('expiresAt', response.expiresAt.toString());
      }

      return response;
    } catch (error) {
      console.error('Refresh token error:', error);
      localStorage.removeItem(STORAGE_KEYS.ACCESS_TOKEN);
      localStorage.removeItem(STORAGE_KEYS.USER);
      localStorage.removeItem('expiresAt');
      localStorage.removeItem('profileCompleted');
      throw error;
    }
  }


  /**
   * Get profileCompleted status from localStorage
   */
  getProfileCompleted(): boolean {
    return localStorage.getItem('profileCompleted') === 'true';
  }



}

export default new AuthService();
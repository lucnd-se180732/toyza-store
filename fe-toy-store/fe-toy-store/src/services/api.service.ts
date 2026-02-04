/**
 * API Service
 * Centralized Axios instance with interceptors
 */

import axios from 'axios';
import type {
    AxiosInstance,
    AxiosRequestConfig,
    AxiosError,
} from 'axios';
import { API_BASE_URL, STORAGE_KEYS } from '@/utils/constants';

// Create Axios instance
const apiClient: AxiosInstance = axios.create({
    baseURL: API_BASE_URL,
    timeout: 10000,
    headers: {
        'Content-Type': 'application/json',
    },
    withCredentials: true, // Quan trọng: cho phép gửi/nhận cookie
});

/**
 * Request Interceptor
 */
apiClient.interceptors.request.use(
    (config: any) => {
        const token = localStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    (error: AxiosError) => {
        return Promise.reject(error);
    }
);

/**
 * Response Interceptor
 */
apiClient.interceptors.response.use(
    (response) => response,
    async (error: AxiosError) => {
        const originalRequest: any = error.config;

        const isAuthEndpoint =
            originalRequest.url?.includes('/auth/login') ||
            originalRequest.url?.includes('/auth/register');

        // Nếu lỗi 401 và chưa retry
        if (error.response?.status === 401 && !originalRequest._retry &&
            !isAuthEndpoint) {
            originalRequest._retry = true;

            try {
                // Gọi refresh token
                const response = await apiClient.post('/auth/refresh');
                const { accessToken } = response.data;

                // Cập nhật token mới
                localStorage.setItem(STORAGE_KEYS.ACCESS_TOKEN, accessToken);

                // Cập nhật header và retry request
                originalRequest.headers.Authorization = `Bearer ${accessToken}`;
                return apiClient(originalRequest);
            } catch (refreshError) {
                // Refresh thất bại → clear storage và redirect
                localStorage.removeItem(STORAGE_KEYS.ACCESS_TOKEN);
                localStorage.removeItem(STORAGE_KEYS.USER);
                localStorage.removeItem('expiresAt');
                window.location.href = '/login';
                return Promise.reject(refreshError);
            }
        }

        return Promise.reject(error);
    }
);

/**
 * API Service Methods
 */
class ApiService {
    async get<T>(url: string, config?: AxiosRequestConfig): Promise<T> {
        const response = await apiClient.get<T>(url, config);
        return response.data;
    }

    async post<T>(url: string, data?: unknown, config?: AxiosRequestConfig): Promise<T> {
        const response = await apiClient.post<T>(url, data, config);
        return response.data;
    }

    async put<T>(url: string, data?: unknown, config?: AxiosRequestConfig): Promise<T> {
        const response = await apiClient.put<T>(url, data, config);
        return response.data;
    }

    async patch<T>(url: string, data?: unknown, config?: AxiosRequestConfig): Promise<T> {
        const response = await apiClient.patch<T>(url, data, config);
        return response.data;
    }

    async delete<T>(url: string, config?: AxiosRequestConfig): Promise<T> {
        const response = await apiClient.delete<T>(url, config);
        return response.data;
    }
}

export default new ApiService();
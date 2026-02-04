/**
 * Application-wide constants
 * Centralized configuration values
 */

export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8081';
export const APP_NAME = import.meta.env.VITE_APP_NAME || 'ToyStore';
export const TOKEN_KEY = import.meta.env.VITE_TOKEN_KEY || 'auth_token';

// API Endpoints
export const API_ENDPOINTS = {
  AUTH: {
    LOGIN: '/auth/login',
    REGISTER: '/auth/register',
    LOGOUT: '/auth/logout',
    REFRESH: '/auth/refresh',
    PROFILE: '/auth/profile',
    ME: '/auth/me',
  },
  CATEGORIES: {
    LIST: '/categories',
    DETAIL: (id: string) => `/categories/${id}`,
    CREATE: '/categories',
    UPDATE: (id: string) => `/categories/${id}`,
    DELETE: (id: string) => `/categories/${id}`,
    TOYS_BY_CATEGORY: (id: string) => `/categories/${id}/toys`,
  },

  TOYS: {
    LIST: '/toys',
    DETAIL: (id: string) => `/toys/${id}`,
    CREATE: '/toys',
    UPDATE: (id: string) => `/toys/${id}`,
    DELETE: (id: string) => `/toys/${id}`,

    STANDALONE: '/toys/standalone',
    SETS: '/toys/sets',
    SET_CHILDREN: (parentId: string) => `/toys/sets/${parentId}`,
    CHILDREN_BY_PARENT: (parentId: string) =>
        `/toys/sets/${parentId}/children`,
    CHILDREN: (parentId: string) => `/toys/sets/${parentId}/children`,
  },

  CART: {
    GET_OR_CREATE: '/carts/me',
    GET_BY_ID: (cartId: string) => `/carts/${cartId}`,
    ADD_ITEM: '/carts/me/items',
    REMOVE_ITEM: (cartItemId: string) => `/carts/me/items/${cartItemId}`,
    UPDATE_QUANTITY: (cartItemId: string) => `/carts/me/items/${cartItemId}/quantity`,
    DECREASE_QUANTITY: (cartItemId: string) => `/carts/me/items/${cartItemId}/decrease`,
  },
  PAYMENT: {
    PROCESS: '/payment/process',
    VERIFY: '/payment/verify',
  },
  BLOG: {
    LIST: '/blogs',
    DETAIL: (id: string | number) => `/blogs/${id}`,
  },
};

// Route Paths
export const ROUTES = {
  HOME: '/',
  LOGIN: '/login',
  REGISTER: '/register',
  PRODUCTS: '/products',
  BLOG: '/blog',
  DASHBOARD: '/dashboard',
};

// Local Storage Keys
export const STORAGE_KEYS = {
  TOKEN: 'token', // Có thể xóa nếu không dùng
  ACCESS_TOKEN: 'accessToken',
  USER: 'user',
  THEME: 'theme',
};

// HTTP Status Codes
export const HTTP_STATUS = {
  OK: 200,
  CREATED: 201,
  BAD_REQUEST: 400,
  UNAUTHORIZED: 401,
  FORBIDDEN: 403,
  NOT_FOUND: 404,
  INTERNAL_SERVER_ERROR: 500,
};

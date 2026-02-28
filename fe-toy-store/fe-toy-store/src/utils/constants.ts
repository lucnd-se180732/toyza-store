/**
 * Application-wide constants
 * Centralized configuration values
 */

export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8081';
export const SOCKET_URL = 'http://localhost:8088';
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
  CART: {
    GET_OR_CREATE:   '/carts/me',
    GET_BY_ID:       (cartId: string)     => `/carts/${cartId}`,
    ADD_ITEM:        '/carts/me/items',
    REMOVE_ITEM:     (cartItemId: string) => `/carts/me/items/${cartItemId}`,
    UPDATE_QUANTITY: (cartItemId: string) => `/carts/me/items/${cartItemId}/quantity`,
    DECREASE_QUANTITY: (cartItemId: string) => `/carts/me/items/${cartItemId}/decrease`,
    CLEAR:           '/carts/me/clear',
  },

  WISHLIST: {
    LIST:   '/wishlist/me',
    ADD:    '/wishlist/me/items',
    REMOVE: (productId: string) => `/wishlist/me/items/${productId}`,
    CLEAR:  '/wishlist/me/clear',

  },

  PRODUCTS: {
    LIST: '/products',
    DETAIL: (id: string | number) => `/products/${id}`,
    CREATE: '/products',
    UPDATE: (id: string | number) => `/products/${id}`,
    DELETE: (id: string | number) => `/products/${id}`,
  },
  PAYMENT: {
    PROCESS: '/payment/process',
    VERIFY: '/payment/verify',
  },
  BLOG: {
    LIST: '/blogs',
    DETAIL: (id: string | number) => `/blogs/${id}`,
  },

  MESSAGE: {
    SEND: '/messages',
    GET_BY_CONVERSATION: (conversationId: string) =>
        `/messages/${conversationId}`,
  },
};

// Route Paths
export const ROUTES = {
  // Public
  HOME:           '/',
  LOGIN:          '/login',
  REGISTER:       '/register',
  BLOG:           '/blog',

  // Products
  PRODUCTS:       '/products',
  PRODUCT_DETAIL: '/products/:id',

  // Shopping
  CART:           '/cart',
  CHECKOUT:       '/checkout',
  WISHLIST:       '/wishlist',

  // User
  PROFILE:        '/profile',
  ORDERS:         '/orders',
  ORDER_DETAIL:   '/orders/:id',

  // Staff / Admin
  ADMIN:          '/admin',
  STAFF:          '/staff',

  // Other
  DASHBOARD:      '/dashboard',
  CHAT:           '/chat',
  NOT_FOUND:      '*',
} as const;

// Local Storage Keys
export const STORAGE_KEYS = {
  TOKEN: 'token', // Có thể xóa nếu không dùng
  ACCESS_TOKEN: 'accessToken',
  USER: 'user',
  THEME: 'theme',
  WISHLIST:     'toykingdom_wishlist', // ← thêm mới
  CART:         'toykingdom_cart',     // ← thêm mới
  FILTERS:      'toykingdom_filters',  // ← thêm mới (ProductListingPage)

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

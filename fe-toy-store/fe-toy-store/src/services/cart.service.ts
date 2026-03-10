import apiClient from './api.client';
import type { Cart, AddToCartRequest, UpdateCartRequest } from '../types/cart.types';

export const cartService = {
  getCart: () =>
    apiClient.get<Cart>('/cart'),

  addToCart: (data: AddToCartRequest) =>
    apiClient.post<Cart>('/cart/items', data),

  updateCartItem: (data: UpdateCartRequest) =>
    apiClient.put<Cart>(`/cart/items/${data.cartItemId}`, { quantity: data.quantity }),

  removeCartItem: (cartItemId: number) =>
    apiClient.delete<Cart>(`/cart/items/${cartItemId}`),

  clearCart: () =>
    apiClient.delete<void>('/cart'),

  applyCoupon: (code: string) =>
    apiClient.post<Cart>('/cart/coupon', { code }),

  removeCoupon: () =>
    apiClient.delete<Cart>('/cart/coupon'),
};

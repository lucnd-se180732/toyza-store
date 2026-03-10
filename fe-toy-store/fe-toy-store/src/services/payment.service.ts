import apiClient from './api.client';
import type { Order, ShippingAddress } from '../types/cart.types';

export interface CheckoutRequest {
  cartId: number;
  shippingAddress: ShippingAddress;
  paymentMethod: 'CASH_ON_DELIVERY' | 'VNPAY' | 'MOMO';
  couponCode?: string;
}

export const paymentService = {
  checkout: (data: CheckoutRequest) =>
    apiClient.post<Order>('/orders', data),

  getOrders: () =>
    apiClient.get<Order[]>('/orders'),

  getOrderById: (id: number) =>
    apiClient.get<Order>(`/orders/${id}`),

  cancelOrder: (id: number) =>
    apiClient.put<Order>(`/orders/${id}/cancel`),

  createVnPayUrl: (orderId: number) =>
    apiClient.post<{ paymentUrl: string }>(`/payment/vnpay/${orderId}`),

  createMomoUrl: (orderId: number) =>
    apiClient.post<{ paymentUrl: string }>(`/payment/momo/${orderId}`),

  verifyPayment: (params: Record<string, string>) =>
    apiClient.get<{ success: boolean; orderId: number }>('/payment/verify', { params }),
};

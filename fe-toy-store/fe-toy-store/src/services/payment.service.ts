/**
 * Payment Service
 * Handles payment-related API calls
 */

import apiService from './api.service';
import { API_ENDPOINTS } from '@utils/constants';

export interface PaymentData {
  amount: number;
  currency?: string;
  paymentMethod: string;
  orderId: string | number;
  cardDetails?: CardDetails;
}

export interface CardDetails {
  cardNumber: string;
  cardHolderName: string;
  expiryDate: string;
  cvv: string;
}

export interface PaymentResponse {
  transactionId: string;
  status: 'success' | 'failed' | 'pending';
  message: string;
  amount: number;
  timestamp: string;
}

export interface PaymentVerification {
  transactionId: string;
  orderId: string | number;
}

class PaymentService {
  /**
   * Process payment
   */
  async processPayment(paymentData: PaymentData): Promise<PaymentResponse> {
    try {
      const response = await apiService.post<PaymentResponse>(
        API_ENDPOINTS.PAYMENT.PROCESS,
        paymentData
      );
      return response;
    } catch (error) {
      console.error('Payment processing error:', error);
      throw error;
    }
  }

  /**
   * Verify payment status
   */
  async verifyPayment(verification: PaymentVerification): Promise<PaymentResponse> {
    try {
      const response = await apiService.post<PaymentResponse>(
        API_ENDPOINTS.PAYMENT.VERIFY,
        verification
      );
      return response;
    } catch (error) {
      console.error('Payment verification error:', error);
      throw error;
    }
  }

  /**
   * Mock payment for development
   */
  async mockPayment(paymentData: PaymentData): Promise<PaymentResponse> {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          transactionId: `TXN${Date.now()}`,
          status: 'success',
          message: 'Payment processed successfully',
          amount: paymentData.amount,
          timestamp: new Date().toISOString(),
        });
      }, 2000);
    });
  }
}

export default new PaymentService();

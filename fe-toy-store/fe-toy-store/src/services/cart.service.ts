/**
 * Cart Service
 * Handles all cart-related API calls
 */
import { API_ENDPOINTS } from '@/utils/constants';
import type {
    AddToCartRequest,
    CartResponse,
} from '@/types/cart.types';

import apiService from './api.service';


class CartService {
    /**
     * Get or create cart for current user
     * POST /carts/me?userId={userId}
     */
    async getOrCreateCart(userId: string): Promise<CartResponse> {
        return apiService.post<CartResponse>(
            `${API_ENDPOINTS.CART.GET_OR_CREATE}?userId=${userId}`
        );
    }

    /**
     * Get cart by ID
     * GET /carts/{cartId}
     */
    async getCartById(cartId: string): Promise<CartResponse> {
        return apiService.get<CartResponse>(
            API_ENDPOINTS.CART.GET_BY_ID(cartId)
        );
    }

    /**
     * Add item to cart
     * POST /carts/me/items?userId={userId}
     */
    async addToCart(
        userId: string,
        request: AddToCartRequest
    ): Promise<CartResponse> {
        return apiService.post<CartResponse>(
            `${API_ENDPOINTS.CART.ADD_ITEM}?userId=${userId}`,
            request
        );
    }

    /**
     * Remove item from cart
     * DELETE /carts/me/items/{cartItemId}?userId={userId}
     */
    async removeFromCart(
        userId: string,
        cartItemId: string
    ): Promise<CartResponse> {
        return apiService.delete<CartResponse>(
            `${API_ENDPOINTS.CART.REMOVE_ITEM(cartItemId)}?userId=${userId}`
        );
    }

    /**
     * Update cart item quantity
     * PATCH /carts/me/items/{cartItemId}/quantity?userId={userId}&quantity={quantity}
     */
    async updateQuantity(
        userId: string,
        cartItemId: string,
        quantity: number
    ): Promise<CartResponse> {
        return apiService.patch<CartResponse>(
            `${API_ENDPOINTS.CART.UPDATE_QUANTITY(cartItemId)}?userId=${userId}&quantity=${quantity}`
        );
    }

    /**
     * Decrease cart item quantity by 1
     * PATCH /carts/me/items/{cartItemId}/decrease?userId={userId}
     */
    async decreaseQuantity(
        userId: string,
        cartItemId: string
    ): Promise<CartResponse> {
        return apiService.patch<CartResponse>(
            `${API_ENDPOINTS.CART.DECREASE_QUANTITY(cartItemId)}?userId=${userId}`
        );
    }

}

export default new CartService();
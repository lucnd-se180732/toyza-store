/**
 * Cart Types
 * Type definitions for cart-related data
 */

// ─── Enums ────────────────────────────────────────────────────────────────────

export type CartStatus = 'ACTIVE' | 'CHECKED_OUT' | 'CANCELLED';

// ─── Request Types ────────────────────────────────────────────────────────────

export interface AddToCartRequest {
    toyId:    string;
    quantity: number;
}

export interface UpdateQuantityRequest {
    quantity: number;
}

// ─── Response Types ───────────────────────────────────────────────────────────

export interface CartItemResponse {
    id:       string;
    toyId:    string;
    toyName:  string;
    toyImage?: string;
    price?:   number;
    originalPrice?: number;
    quantity: number;
}

export interface CartResponse {
    id:     string;
    status: CartStatus;
    userId: string;
    items:  CartItemResponse[];
}
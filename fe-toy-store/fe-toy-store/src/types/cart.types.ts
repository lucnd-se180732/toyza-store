import type { Product } from './product.types';

export interface CartItem {
  id: number;
  product: Product;
  quantity: number;
  price: number;
}

export interface Cart {
  id: number;
  userId?: number;
  items: CartItem[];
  totalItems: number;
  totalPrice: number;
  discountAmount?: number;
  finalPrice: number;
  couponCode?: string;
}

export interface AddToCartRequest {
  productId: number;
  quantity: number;
}

export interface UpdateCartRequest {
  cartItemId: number;
  quantity: number;
}

export interface Order {
  id: number;
  userId: number;
  items: CartItem[];
  status: OrderStatus;
  totalPrice: number;
  shippingAddress: ShippingAddress;
  paymentMethod: string;
  createdAt: string;
  updatedAt: string;
}

export type OrderStatus = 'PENDING' | 'CONFIRMED' | 'SHIPPING' | 'DELIVERED' | 'CANCELLED';

export interface ShippingAddress {
  fullName: string;
  phone: string;
  address: string;
  city: string;
  district: string;
  ward: string;
}

export interface WishlistItem {
  id: number;
  product: Product;
  addedAt: string;
}

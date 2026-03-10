import { createContext, useContext, useReducer, useEffect, useCallback } from 'react';
import type { Cart, AddToCartRequest } from '../types/cart.types';
import { cartService } from '../services/cart.service';
import { useAuthContext } from './AuthContext';

interface CartContextType {
  cart: Cart | null;
  isLoading: boolean;
  addToCart: (data: AddToCartRequest) => Promise<void>;
  removeFromCart: (cartItemId: number) => Promise<void>;
  updateQuantity: (cartItemId: number, quantity: number) => Promise<void>;
  clearCart: () => Promise<void>;
  applyCoupon: (code: string) => Promise<void>;
  getTotalItems: () => number;
}

interface CartState {
  cart: Cart | null;
  isLoading: boolean;
}

type CartAction =
  | { type: 'SET_CART'; payload: Cart }
  | { type: 'CLEAR_CART' }
  | { type: 'SET_LOADING'; payload: boolean };

function cartReducer(state: CartState, action: CartAction): CartState {
  switch (action.type) {
    case 'SET_CART':
      return { ...state, cart: action.payload, isLoading: false };
    case 'CLEAR_CART':
      return { ...state, cart: null, isLoading: false };
    case 'SET_LOADING':
      return { ...state, isLoading: action.payload };
    default:
      return state;
  }
}

const CartContext = createContext<CartContextType | undefined>(undefined);

export function CartProvider({ children }: { children: React.ReactNode }) {
  const [state, dispatch] = useReducer(cartReducer, { cart: null, isLoading: false });
  const { isAuthenticated } = useAuthContext();

  const fetchCart = useCallback(async () => {
    try {
      dispatch({ type: 'SET_LOADING', payload: true });
      const res = await cartService.getCart();
      dispatch({ type: 'SET_CART', payload: res.data });
    } catch {
      dispatch({ type: 'SET_LOADING', payload: false });
    }
  }, []);

  useEffect(() => {
    if (isAuthenticated) {
      fetchCart();
    } else {
      dispatch({ type: 'CLEAR_CART' });
    }
  }, [isAuthenticated, fetchCart]);

  const addToCart = async (data: AddToCartRequest) => {
    const res = await cartService.addToCart(data);
    dispatch({ type: 'SET_CART', payload: res.data });
  };

  const removeFromCart = async (cartItemId: number) => {
    const res = await cartService.removeCartItem(cartItemId);
    dispatch({ type: 'SET_CART', payload: res.data });
  };

  const updateQuantity = async (cartItemId: number, quantity: number) => {
    const res = await cartService.updateCartItem({ cartItemId, quantity });
    dispatch({ type: 'SET_CART', payload: res.data });
  };

  const clearCart = async () => {
    await cartService.clearCart();
    dispatch({ type: 'CLEAR_CART' });
  };

  const applyCoupon = async (code: string) => {
    const res = await cartService.applyCoupon(code);
    dispatch({ type: 'SET_CART', payload: res.data });
  };

  const getTotalItems = () => {
    return state.cart?.totalItems || 0;
  };

  return (
    <CartContext.Provider
      value={{
        cart: state.cart,
        isLoading: state.isLoading,
        addToCart,
        removeFromCart,
        updateQuantity,
        clearCart,
        applyCoupon,
        getTotalItems,
      }}
    >
      {children}
    </CartContext.Provider>
  );
}

export function useCartContext() {
  const context = useContext(CartContext);
  if (!context) throw new Error('useCartContext must be used within CartProvider');
  return context;
}

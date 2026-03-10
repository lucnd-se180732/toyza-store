import { createContext, useContext, useReducer, useEffect } from 'react';
import type { WishlistItem } from '../types/cart.types';
import type { Product } from '../types/product.types';
import { useAuthContext } from './AuthContext';

interface WishlistContextType {
  wishlist: WishlistItem[];
  isInWishlist: (productId: number) => boolean;
  addToWishlist: (product: Product) => void;
  removeFromWishlist: (productId: number) => void;
  toggleWishlist: (product: Product) => void;
}

type WishlistAction =
  | { type: 'SET_WISHLIST'; payload: WishlistItem[] }
  | { type: 'ADD_ITEM'; payload: WishlistItem }
  | { type: 'REMOVE_ITEM'; payload: number };

function wishlistReducer(state: WishlistItem[], action: WishlistAction): WishlistItem[] {
  switch (action.type) {
    case 'SET_WISHLIST':
      return action.payload;
    case 'ADD_ITEM':
      return [...state, action.payload];
    case 'REMOVE_ITEM':
      return state.filter((item) => item.product.id !== action.payload);
    default:
      return state;
  }
}

const WishlistContext = createContext<WishlistContextType | undefined>(undefined);

export function WishlistProvider({ children }: { children: React.ReactNode }) {
  const [wishlist, dispatch] = useReducer(wishlistReducer, []);
  const { isAuthenticated } = useAuthContext();

  // Load from localStorage
  useEffect(() => {
    const stored = localStorage.getItem('wishlist');
    if (stored) {
      try {
        dispatch({ type: 'SET_WISHLIST', payload: JSON.parse(stored) });
      } catch {
        // ignore
      }
    }
  }, []);

  // Clear when logged out
  useEffect(() => {
    if (!isAuthenticated) {
      dispatch({ type: 'SET_WISHLIST', payload: [] });
    }
  }, [isAuthenticated]);

  // Persist to localStorage
  useEffect(() => {
    localStorage.setItem('wishlist', JSON.stringify(wishlist));
  }, [wishlist]);

  const isInWishlist = (productId: number) =>
    wishlist.some((item) => item.product.id === productId);

  const addToWishlist = (product: Product) => {
    if (!isInWishlist(product.id)) {
      dispatch({
        type: 'ADD_ITEM',
        payload: { id: Date.now(), product, addedAt: new Date().toISOString() },
      });
    }
  };

  const removeFromWishlist = (productId: number) => {
    dispatch({ type: 'REMOVE_ITEM', payload: productId });
  };

  const toggleWishlist = (product: Product) => {
    if (isInWishlist(product.id)) {
      removeFromWishlist(product.id);
    } else {
      addToWishlist(product);
    }
  };

  return (
    <WishlistContext.Provider
      value={{ wishlist, isInWishlist, addToWishlist, removeFromWishlist, toggleWishlist }}
    >
      {children}
    </WishlistContext.Provider>
  );
}

export function useWishlistContext() {
  const context = useContext(WishlistContext);
  if (!context) throw new Error('useWishlistContext must be used within WishlistProvider');
  return context;
}

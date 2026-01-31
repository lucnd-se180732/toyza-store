import { createContext, useContext, useState, useCallback } from 'react';
import type { ReactNode } from 'react';
import cartService from '@/services/cart.service';
import type {
    CartResponse,
    AddToCartRequest,
} from '@/types/cart.types';

interface CartContextType {
    cart: CartResponse | null;
    isLoading: boolean;
    error: string | null;
    fetchCart: (userId: string) => Promise<void>;
    addItem: (userId: string, request: AddToCartRequest) => Promise<void>;
    removeItem: (userId: string, cartItemId: string) => Promise<void>;
    updateQuantity: (userId: string, cartItemId: string, quantity: number) => Promise<void>;
    decreaseQuantity: (userId: string, cartItemId: string) => Promise<void>;
    clearError: () => void;
}

const CartContext = createContext<CartContextType | undefined>(undefined);

export const CartProvider = ({ children }: { children: ReactNode }) => {
    const [cart, setCart] = useState<CartResponse | null>(null);
    const [isLoading, setIsLoading] = useState(false);
    const [error, setError] = useState<string | null>(null);

    const clearError = () => setError(null);

    const fetchCart = useCallback(async (userId: string) => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await cartService.getOrCreateCart(userId);
            setCart(data);
        } catch (err: any) {
            setError(err.message || 'Failed to fetch cart');
            console.error('Error fetching cart:', err);
        } finally {
            setIsLoading(false);
        }
    }, []);

    const addItem = async (userId: string, request: AddToCartRequest) => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await cartService.addToCart(userId, request);
            setCart(data);
        } catch (err: any) {
            setError(err.message || 'Failed to add item');
            throw err;
        } finally {
            setIsLoading(false);
        }
    };

    const removeItem = async (userId: string, cartItemId: string) => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await cartService.removeFromCart(userId, cartItemId);
            setCart(data);
        } catch (err: any) {
            setError(err.message || 'Failed to remove item');
            throw err;
        } finally {
            setIsLoading(false);
        }
    };

    const updateQuantity = async (
        userId: string,
        cartItemId: string,
        quantity: number
    ) => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await cartService.updateQuantity(userId, cartItemId, quantity);
            setCart(data);
        } catch (err: any) {
            setError(err.message || 'Failed to update quantity');
            throw err;
        } finally {
            setIsLoading(false);
        }
    };

    const decreaseQuantity = async (userId: string, cartItemId: string) => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await cartService.decreaseQuantity(userId, cartItemId);
            setCart(data);
        } catch (err: any) {
            setError(err.message || 'Failed to decrease quantity');
            throw err;
        } finally {
            setIsLoading(false);
        }
    };

    return (
        <CartContext.Provider
            value={{
                cart,
                isLoading,
                error,
                fetchCart,
                addItem,
                removeItem,
                updateQuantity,
                decreaseQuantity,
                clearError,
            }}
        >
            {children}
        </CartContext.Provider>
    );
};

export const useCart = (): CartContextType => {
    const ctx = useContext(CartContext);
    if (!ctx) {
        throw new Error('useCart must be used within CartProvider');
    }
    return ctx;
};

export default CartContext;
/**
 * CartContext
 * Manages cart state — auto inject userId from AuthContext
 * API calls dùng cartService, pattern đồng bộ với AuthContext & WishlistContext
 */

import {
    createContext,
    useCallback,
    useContext,
    useEffect,
    useMemo,
    useState,
} from 'react';
import type { ReactNode } from 'react';
import cartService from '@/services/cart.service';
import type { CartItemResponse, CartResponse } from '@/types/cart.types';
import { useAuthContext } from '@/context/AuthContext';

// ─── Context Type ─────────────────────────────────────────────────────────────

interface CartContextType {
    /** Raw cart response từ API */
    cart: CartResponse | null;

    /** Danh sách items */
    items: CartItemResponse[];

    /** Tổng số lượng sản phẩm (dùng cho badge icon) */
    cartItemCount: number;

    /** Tổng tiền */
    cartTotal: number;

    /** Loading state */
    isLoading: boolean;

    /** Error message */
    error: string | null;

    /** Thêm sản phẩm vào cart */
    addToCart: (toyId: string, quantity?: number) => Promise<void>;

    /** Xóa item khỏi cart */
    removeFromCart: (cartItemId: string) => Promise<void>;

    /** Cập nhật số lượng item */
    updateCartItemQuantity: (cartItemId: string, quantity: number) => Promise<void>;

    /** Giảm số lượng item đi 1 */
    decreaseCartItemQuantity: (cartItemId: string) => Promise<void>;

    /** Refresh cart từ API */
    refreshCart: () => Promise<void>;

    /** Clear error */
    clearError: () => void;
}

// ─── Context ──────────────────────────────────────────────────────────────────

const CartContext = createContext<CartContextType | undefined>(undefined);

// ─── Provider ─────────────────────────────────────────────────────────────────

export const CartProvider = ({ children }: { children: ReactNode }) => {
    const { user, isAuthenticated } = useAuthContext();

    const [cart, setCart]           = useState<CartResponse | null>(null);
    const [isLoading, setIsLoading] = useState(false);
    const [error, setError]         = useState<string | null>(null);

    // ── Derived state ──────────────────────────────────────────────────────────

    const items = cart?.items ?? [];

    const cartItemCount = useMemo(
        () => items.reduce((sum, item) => sum + item.quantity, 0),
        [items],
    );

    const cartTotal = useMemo(
        () => items.reduce((sum, item) => sum + (item.price ?? 0) * item.quantity, 0),
        [items],
    );

    // ── Auto fetch khi user đăng nhập ─────────────────────────────────────────

    useEffect(() => {
        if (isAuthenticated && user?.id) {
            refreshCart();
        } else {
            setCart(null);
        }
    }, [isAuthenticated, user?.id]);

    // ── Helpers ────────────────────────────────────────────────────────────────

    const clearError = useCallback(() => setError(null), []);

    // ── Refresh ────────────────────────────────────────────────────────────────

    const refreshCart = useCallback(async (): Promise<void> => {
        if (!user?.id) return;

        setIsLoading(true);
        setError(null);
        try {
            const data = await cartService.getOrCreateCart(user.id);
            setCart(data);
        } catch (err: any) {
            setError(err.message ?? 'Failed to fetch cart');
            console.error('Error fetching cart:', err);
        } finally {
            setIsLoading(false);
        }
    }, [user?.id]);

    // ── Add to Cart ────────────────────────────────────────────────────────────

    const addToCart = useCallback(
        async (toyId: string, quantity = 1): Promise<void> => {
            if (!user?.id) return;

            setIsLoading(true);
            setError(null);
            try {
                const data = await cartService.addToCart(user.id, { toyId, quantity });
                setCart(data);
            } catch (err: any) {
                setError(err.message ?? 'Failed to add item');
                console.error('Error adding to cart:', err);
                throw err;
            } finally {
                setIsLoading(false);
            }
        },
        [user?.id],
    );

    // ── Remove from Cart ───────────────────────────────────────────────────────

    const removeFromCart = useCallback(
        async (cartItemId: string): Promise<void> => {
            if (!user?.id) return;

            setIsLoading(true);
            setError(null);
            try {
                const data = await cartService.removeFromCart(user.id, cartItemId);
                setCart(data);
            } catch (err: any) {
                setError(err.message ?? 'Failed to remove item');
                console.error('Error removing from cart:', err);
                throw err;
            } finally {
                setIsLoading(false);
            }
        },
        [user?.id],
    );

    // ── Update Quantity ────────────────────────────────────────────────────────

    const updateCartItemQuantity = useCallback(
        async (cartItemId: string, quantity: number): Promise<void> => {
            if (!user?.id) return;

            // Nếu quantity < 1 thì xóa item
            if (quantity < 1) {
                return removeFromCart(cartItemId);
            }

            setIsLoading(true);
            setError(null);
            try {
                const data = await cartService.updateQuantity(user.id, cartItemId, quantity);
                setCart(data);
            } catch (err: any) {
                setError(err.message ?? 'Failed to update quantity');
                console.error('Error updating quantity:', err);
                throw err;
            } finally {
                setIsLoading(false);
            }
        },
        [user?.id, removeFromCart],
    );

    // ── Decrease Quantity ──────────────────────────────────────────────────────

    const decreaseCartItemQuantity = useCallback(
        async (cartItemId: string): Promise<void> => {
            if (!user?.id) return;

            setIsLoading(true);
            setError(null);
            try {
                const data = await cartService.decreaseQuantity(user.id, cartItemId);
                setCart(data);
            } catch (err: any) {
                setError(err.message ?? 'Failed to decrease quantity');
                console.error('Error decreasing quantity:', err);
                throw err;
            } finally {
                setIsLoading(false);
            }
        },
        [user?.id],
    );

    // ── Memoized value ─────────────────────────────────────────────────────────

    const value = useMemo<CartContextType>(
        () => ({
            cart,
            items,
            cartItemCount,
            cartTotal,
            isLoading,
            error,
            addToCart,
            removeFromCart,
            updateCartItemQuantity,
            decreaseCartItemQuantity,
            refreshCart,
            clearError,
        }),
        [
            cart,
            items,
            cartItemCount,
            cartTotal,
            isLoading,
            error,
            addToCart,
            removeFromCart,
            updateCartItemQuantity,
            decreaseCartItemQuantity,
            refreshCart,
            clearError,
        ],
    );

    return (
        <CartContext.Provider value={value}>
            {children}
        </CartContext.Provider>
    );
};

// ─── Hook ─────────────────────────────────────────────────────────────────────

export const useCart = (): CartContextType => {
    const ctx = useContext(CartContext);
    if (!ctx) {
        throw new Error('useCart must be used within CartProvider');
    }
    return ctx;
};

export default CartContext;
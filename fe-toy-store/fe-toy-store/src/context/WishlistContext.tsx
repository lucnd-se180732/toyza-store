/**
 * WishlistContext
 * Manages wishlist state: toggle, add, remove, persist to localStorage
 */

import { createContext, useCallback, useContext, useEffect, useMemo, useState } from 'react';
import type { ReactNode } from 'react';
import { STORAGE_KEYS } from '@/utils/constants';

// ─── Types ────────────────────────────────────────────────────────────────────

interface WishlistContextType {
    wishlistIds:       string[];
    wishlistCount:     number;
    isInWishlist:      (productId: string) => boolean;
    addToWishlist:     (productId: string) => void;
    removeFromWishlist:(productId: string) => void;
    toggleWishlist:    (productId: string) => void;
    clearWishlist:     ()                  => void;
}

// ─── Context ──────────────────────────────────────────────────────────────────

const WishlistContext = createContext<WishlistContextType | undefined>(undefined);

// ─���─ Provider ─────────────────────────────────────────────────────────────────

export const WishlistProvider = ({ children }: { children: ReactNode }) => {

    // ── Init từ localStorage dùng STORAGE_KEYS.WISHLIST ──────────────────────
    const [wishlistIds, setWishlistIds] = useState<string[]>(() => {
        try {
            const stored = localStorage.getItem(STORAGE_KEYS.WISHLIST);
            return stored ? (JSON.parse(stored) as string[]) : [];
        } catch (error) {
            console.error('Error parsing stored wishlist:', error);
            return [];
        }
    });

    // ── Persist khi state thay đổi ────────────────────────────────────────────
    useEffect(() => {
        localStorage.setItem(STORAGE_KEYS.WISHLIST, JSON.stringify(wishlistIds));
    }, [wishlistIds]);

    // ── Handlers ──────────────────────────────────────────────────────────────

    const isInWishlist = useCallback(
        (productId: string): boolean => wishlistIds.includes(productId),
        [wishlistIds],
    );

    const addToWishlist = useCallback((productId: string): void => {
        setWishlistIds((prev) =>
            prev.includes(productId) ? prev : [...prev, productId],
        );
    }, []);

    const removeFromWishlist = useCallback((productId: string): void => {
        setWishlistIds((prev) => prev.filter((id) => id !== productId));
    }, []);

    const toggleWishlist = useCallback((productId: string): void => {
        setWishlistIds((prev) =>
            prev.includes(productId)
                ? prev.filter((id) => id !== productId)
                : [...prev, productId],
        );
    }, []);

    const clearWishlist = useCallback((): void => {
        setWishlistIds([]);
    }, []);

    // ── Memoized value ────────────────────────────────────────────────────────

    const value = useMemo<WishlistContextType>(
        () => ({
            wishlistIds,
            wishlistCount: wishlistIds.length,
            isInWishlist,
            addToWishlist,
            removeFromWishlist,
            toggleWishlist,
            clearWishlist,
        }),
        [
            wishlistIds,
            isInWishlist,
            addToWishlist,
            removeFromWishlist,
            toggleWishlist,
            clearWishlist,
        ],
    );

    return (
        <WishlistContext.Provider value={value}>
            {children}
        </WishlistContext.Provider>
    );
};

// ─── Hook ─────────────────────────────────────────────────────────────────────

export const useWishlistContext = (): WishlistContextType => {
    const ctx = useContext(WishlistContext);
    if (!ctx) {
        throw new Error('useWishlistContext must be used within WishlistProvider');
    }
    return ctx;
};

export default WishlistContext;
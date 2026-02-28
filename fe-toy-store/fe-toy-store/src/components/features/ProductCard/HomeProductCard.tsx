/**
 * HomeProductCard
 * Product card used inside Home page carousels
 */

import React from 'react';
import { Link } from 'react-router-dom';
import { Heart, ShoppingCart } from 'lucide-react';
import { ROUTES } from '@/utils/constants';
import { useCart } from '@/hooks/useCart';
import { useWishlist } from '@/hooks/useWishlist';
import type { Product } from '@/types/product.types';

// ─── Props ────────────────────────────────────────────────────────────────────

interface HomeProductCardProps {
    product: Product & {
        badge?:    string;
        discount?: number;
    };
}

// ─── Component ────────────────────────────────────────────────────────────────

// ✅ named export — đồng bộ với import { HomeProductCard } trong Home.tsx
export const HomeProductCard: React.FC<HomeProductCardProps> = ({ product }) => {
    const { addToCart }                    = useCart();
    const { isInWishlist, toggleWishlist } = useWishlist();

    const inWishlist = isInWishlist(product.id);

    return (
        <div className="px-2">
            <div className="group bg-white rounded-xl shadow-md hover:shadow-2xl transition-all duration-300 overflow-hidden relative border-2 border-transparent hover:border-[#E53935]">

                {/* Top Badge */}
                {product.badge && (
                    <div className="absolute top-2 left-2 z-10">
            <span className="bg-[#E53935] text-white text-xs font-bold px-3 py-1 rounded-full shadow-lg">
              {product.badge}
            </span>
                    </div>
                )}

                {/* Exclusive Online Badge */}
                {product.discount && product.discount >= 20 && (
                    <div className="absolute top-10 left-2 z-10">
            <span className="bg-gradient-to-r from-yellow-400 to-yellow-500 text-gray-900 text-[10px] font-bold px-2 py-1 rounded-full shadow-md">
              GIÁ ĐỘC QUYỀN ONLINE
            </span>
                    </div>
                )}

                {/* Wishlist Button */}
                <button
                    onClick={(e) => {
                        e.preventDefault();
                        toggleWishlist(product.id);
                    }}
                    className={`absolute top-2 right-2 z-20 w-10 h-10 rounded-full flex items-center justify-center shadow-md transition-all duration-200 ${
                        inWishlist
                            ? 'bg-[#E53935] text-white scale-110'
                            : 'bg-white hover:bg-[#E53935] hover:text-white hover:scale-110'
                    }`}
                >
                    <Heart className={`w-5 h-5 ${inWishlist ? 'fill-current' : ''}`} />
                </button>

                {/* Product Image */}
                <Link
                    to={`${ROUTES.PRODUCTS}/${product.id}`}
                    className="aspect-square overflow-hidden block bg-white p-4"
                >
                    <img
                        src={product.image}
                        alt={product.name}
                        className="w-full h-full object-contain group-hover:scale-105 transition-transform duration-500"
                    />
                </Link>

                {/* Product Info */}
                <div className="p-4 pt-2">

                    {/* SKU & Date Badge */}
                    <div className="flex items-center justify-between mb-2">
            <span className="text-xs text-gray-500">
              SKU: {product.sku ?? product.id.toUpperCase()}
            </span>
                        <span className="bg-[#E53935] text-white text-[10px] font-bold px-2 py-1 rounded shadow-md">
              1/1 - 31/1
            </span>
                    </div>

                    {/* Name */}
                    <Link to={`${ROUTES.PRODUCTS}/${product.id}`}>
                        <h3 className="font-semibold text-gray-800 mb-3 line-clamp-2 min-h-[2.5rem] hover:text-[#E53935] transition-colors text-sm">
                            {product.name}
                        </h3>
                    </Link>

                    {/* Price */}
                    <div className="flex items-center gap-2 mb-3">
            <span className="text-xl font-bold text-[#E53935]">
              {product.price.toLocaleString('vi-VN')} ₫
            </span>
                        {product.originalPrice && (
                            <span className="text-sm text-gray-400 line-through">
                {product.originalPrice.toLocaleString('vi-VN')} ₫
              </span>
                        )}
                    </div>

                    {/* Add to Cart */}
                    <button
                        onClick={() => addToCart(product.id)}
                        className="w-full bg-[#E53935] hover:bg-[#C62828] text-white font-bold py-2.5 px-4 rounded-lg transition-colors flex items-center justify-center gap-2 shadow-md"
                    >
                        <ShoppingCart className="w-4 h-4" />
                        Thêm Vào Giỏ Hàng
                    </button>
                </div>
            </div>
        </div>
    );
};
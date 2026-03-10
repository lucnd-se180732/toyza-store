import React from 'react';
import { Link } from 'react-router-dom';
import { Trash2, Heart } from 'lucide-react';
import { useWishlist } from '../../hooks/useWishlist';
import { useCart } from '../../hooks/useCart';
import { Button } from '../common/Button';

export const WishlistPanel: React.FC = () => {
  const { wishlist, removeFromWishlist } = useWishlist();
  const { addToCart } = useCart();

  const handleAddToCart = async (productId: number) => {
    try {
      await addToCart({ productId, quantity: 1 });
    } catch {
      // handle error
    }
  };

  if (wishlist.length === 0) {
    return (
      <div className="flex flex-col items-center justify-center py-16 text-center">
        <Heart size={48} className="text-gray-200 mb-4" />
        <h3 className="text-lg font-semibold text-gray-700 mb-2">Your wishlist is empty</h3>
        <p className="text-gray-500 text-sm mb-6">Save your favorite toys here</p>
        <Link to="/products">
          <Button>Explore Products</Button>
        </Link>
      </div>
    );
  }

  return (
    <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
      {wishlist.map((item) => (
        <div
          key={item.id}
          className="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden hover:shadow-md transition-shadow"
        >
          <Link to={`/products/${item.product.slug || item.product.id}`}>
            <img
              src={item.product.imageUrl || 'https://placehold.co/300x300?text=Toy'}
              alt={item.product.name}
              className="w-full h-48 object-cover"
            />
          </Link>
          <div className="p-4">
            <Link
              to={`/products/${item.product.slug || item.product.id}`}
              className="text-sm font-semibold text-gray-900 hover:text-rose-500 transition-colors line-clamp-2 block mb-2"
            >
              {item.product.name}
            </Link>
            <p className="text-base font-bold text-gray-900 mb-3">
              ${item.product.price.toFixed(2)}
            </p>
            <div className="flex gap-2">
              <Button
                size="sm"
                fullWidth
                onClick={() => handleAddToCart(item.product.id)}
                disabled={item.product.stock === 0}
              >
                Add to Cart
              </Button>
              <button
                onClick={() => removeFromWishlist(item.product.id)}
                className="p-2 text-gray-400 hover:text-red-500 hover:bg-red-50 rounded-lg transition-colors flex-shrink-0"
              >
                <Trash2 size={16} />
              </button>
            </div>
          </div>
        </div>
      ))}
    </div>
  );
};

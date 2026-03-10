import React from 'react';
import { Link } from 'react-router-dom';
import { Trash2, Plus, Minus, ShoppingBag, ArrowRight, Tag } from 'lucide-react';
import { Button } from '../components/common/Button';
import { Spinner } from '../components/common/Spinner';
import { useCart } from '../hooks/useCart';
import { useAuth } from '../hooks/useAuth';

const CartPage: React.FC = () => {
  const { cart, isLoading, removeFromCart, updateQuantity } = useCart();
  const { isAuthenticated } = useAuth();

  if (!isAuthenticated) {
    return (
      <div className="max-w-7xl mx-auto px-4 py-20 text-center">
        <ShoppingBag size={64} className="mx-auto text-gray-200 mb-6" />
        <h2 className="text-2xl font-bold text-gray-900 mb-3">Sign in to view your cart</h2>
        <p className="text-gray-500 mb-6">You need to be logged in to access your cart.</p>
        <Link to="/login">
          <Button size="lg">Sign In</Button>
        </Link>
      </div>
    );
  }

  if (isLoading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    );
  }

  if (!cart || cart.items.length === 0) {
    return (
      <div className="max-w-7xl mx-auto px-4 py-20 text-center">
        <ShoppingBag size={64} className="mx-auto text-gray-200 mb-6" />
        <h2 className="text-2xl font-bold text-gray-900 mb-3">Your cart is empty</h2>
        <p className="text-gray-500 mb-6">Looks like you haven't added anything yet.</p>
        <Link to="/products">
          <Button size="lg">Start Shopping</Button>
        </Link>
      </div>
    );
  }

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold text-gray-900 mb-8">
        Shopping Cart <span className="text-gray-400 font-normal text-lg">({cart.totalItems} items)</span>
      </h1>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        {/* Cart items */}
        <div className="lg:col-span-2 space-y-4">
          {cart.items.map((item) => (
            <div
              key={item.id}
              className="flex gap-4 bg-white p-4 rounded-2xl shadow-sm border border-gray-100"
            >
              <Link to={`/products/${item.product.slug || item.product.id}`} className="flex-shrink-0">
                <img
                  src={item.product.imageUrl || 'https://placehold.co/100x100?text=Toy'}
                  alt={item.product.name}
                  className="w-20 h-20 rounded-xl object-cover bg-gray-50"
                />
              </Link>
              <div className="flex-1 min-w-0">
                <Link
                  to={`/products/${item.product.slug || item.product.id}`}
                  className="text-sm font-semibold text-gray-900 hover:text-rose-500 transition-colors line-clamp-2 block mb-1"
                >
                  {item.product.name}
                </Link>
                <p className="text-xs text-gray-400 mb-3">{item.product.category?.name}</p>
                <div className="flex items-center justify-between gap-4">
                  {/* Quantity */}
                  <div className="flex items-center border border-gray-200 rounded-lg overflow-hidden">
                    <button
                      onClick={() => updateQuantity(item.id, Math.max(1, item.quantity - 1))}
                      className="w-8 h-8 flex items-center justify-center hover:bg-gray-50 text-gray-600"
                    >
                      <Minus size={12} />
                    </button>
                    <span className="w-8 text-center text-sm font-medium">{item.quantity}</span>
                    <button
                      onClick={() => updateQuantity(item.id, item.quantity + 1)}
                      className="w-8 h-8 flex items-center justify-center hover:bg-gray-50 text-gray-600"
                    >
                      <Plus size={12} />
                    </button>
                  </div>
                  <span className="text-base font-bold text-gray-900">
                    ${(item.price * item.quantity).toFixed(2)}
                  </span>
                  <button
                    onClick={() => removeFromCart(item.id)}
                    className="p-1.5 text-gray-400 hover:text-red-500 hover:bg-red-50 rounded-lg transition-colors"
                  >
                    <Trash2 size={16} />
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* Order summary */}
        <div>
          <div className="bg-white rounded-2xl shadow-sm border border-gray-100 p-6 sticky top-24">
            <h2 className="font-semibold text-gray-900 text-lg mb-4">Order Summary</h2>

            {/* Coupon */}
            <div className="flex gap-2 mb-6">
              <div className="flex-1 relative">
                <Tag size={14} className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" />
                <input
                  placeholder="Coupon code"
                  className="w-full pl-8 pr-3 py-2 text-sm border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-rose-300"
                />
              </div>
              <Button variant="outline" size="sm">Apply</Button>
            </div>

            <div className="space-y-3 mb-6">
              <div className="flex justify-between text-sm">
                <span className="text-gray-600">Subtotal</span>
                <span className="font-medium">${cart.totalPrice.toFixed(2)}</span>
              </div>
              {cart.discountAmount && cart.discountAmount > 0 && (
                <div className="flex justify-between text-sm">
                  <span className="text-green-600">Discount</span>
                  <span className="text-green-600 font-medium">-${cart.discountAmount.toFixed(2)}</span>
                </div>
              )}
              <div className="flex justify-between text-sm">
                <span className="text-gray-600">Shipping</span>
                <span className="text-green-600 font-medium">
                  {cart.totalPrice >= 50 ? 'Free' : '$5.99'}
                </span>
              </div>
              <hr className="border-gray-100" />
              <div className="flex justify-between">
                <span className="font-semibold text-gray-900">Total</span>
                <span className="font-bold text-lg text-gray-900">
                  ${(cart.finalPrice + (cart.totalPrice < 50 ? 5.99 : 0)).toFixed(2)}
                </span>
              </div>
            </div>

            <Link to="/checkout">
              <Button fullWidth size="lg" rightIcon={<ArrowRight size={16} />}>
                Proceed to Checkout
              </Button>
            </Link>

            <Link to="/products" className="block text-center mt-3 text-sm text-gray-500 hover:text-rose-500 transition-colors">
              Continue Shopping
            </Link>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CartPage;

import React, { useEffect, useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import {
  ShoppingCart,
  Heart,
  Star,
  Minus,
  Plus,
  Share2,
  Shield,
  Truck,
  RefreshCw,
  ChevronRight,
} from 'lucide-react';
import type { Product } from '../types/product.types';
import { productService } from '../services/product.service';
import { ProductCard } from '../components/features/ProductCard';
import { Button } from '../components/common/Button';
import { Badge } from '../components/common/Badge';
import { Spinner } from '../components/common/Spinner';
import { useCart } from '../hooks/useCart';
import { useWishlist } from '../hooks/useWishlist';

const ProductDetailPage: React.FC = () => {
  const { slug } = useParams<{ slug: string }>();
  const [product, setProduct] = useState<Product | null>(null);
  const [related, setRelated] = useState<Product[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [quantity, setQuantity] = useState(1);
  const [selectedImage, setSelectedImage] = useState(0);
  const [activeTab, setActiveTab] = useState<'description' | 'reviews'>('description');
  const [addingToCart, setAddingToCart] = useState(false);

  const { addToCart } = useCart();
  const { isInWishlist, toggleWishlist } = useWishlist();

  useEffect(() => {
    if (slug) {
      fetchProduct();
    }
  }, [slug]);

  const fetchProduct = async () => {
    setIsLoading(true);
    try {
      const res = await productService.getProductBySlug(slug!);
      setProduct(res.data);
      const relatedRes = await productService.getRelatedProducts(res.data.id);
      setRelated(relatedRes.data);
    } catch {
      // Use mock data
      setProduct(mockProduct);
    } finally {
      setIsLoading(false);
    }
  };

  const handleAddToCart = async () => {
    if (!product) return;
    setAddingToCart(true);
    try {
      await addToCart({ productId: product.id, quantity });
    } catch {
      console.error('Failed to add to cart');
    } finally {
      setAddingToCart(false);
    }
  };

  if (isLoading) return (
    <div className="flex justify-center py-20">
      <Spinner size="lg" />
    </div>
  );

  if (!product) return (
    <div className="max-w-7xl mx-auto px-4 py-20 text-center">
      <p className="text-gray-500 text-lg">Product not found</p>
      <Link to="/products" className="text-rose-500 hover:underline mt-2 block">
        Back to products
      </Link>
    </div>
  );

  const images = product.images?.length ? product.images : [product.imageUrl];
  const inWishlist = isInWishlist(product.id);
  const discountPercent = product.originalPrice
    ? Math.round(((product.originalPrice - product.price) / product.originalPrice) * 100)
    : null;

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      {/* Breadcrumb */}
      <nav className="flex items-center gap-2 text-sm text-gray-500 mb-6">
        <Link to="/" className="hover:text-rose-500">Home</Link>
        <ChevronRight size={14} />
        <Link to="/products" className="hover:text-rose-500">Products</Link>
        <ChevronRight size={14} />
        <span className="text-gray-900 font-medium line-clamp-1">{product.name}</span>
      </nav>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-10 mb-16">
        {/* Images */}
        <div>
          <div className="bg-gray-50 rounded-2xl overflow-hidden mb-4 aspect-square">
            <img
              src={images[selectedImage] || 'https://placehold.co/600x600?text=Toy'}
              alt={product.name}
              className="w-full h-full object-cover"
            />
          </div>
          {images.length > 1 && (
            <div className="flex gap-3 overflow-x-auto pb-2">
              {images.map((img, i) => (
                <button
                  key={i}
                  onClick={() => setSelectedImage(i)}
                  className={`flex-shrink-0 w-16 h-16 rounded-xl overflow-hidden border-2 transition-all ${
                    i === selectedImage ? 'border-rose-500' : 'border-gray-200'
                  }`}
                >
                  <img src={img} alt="" className="w-full h-full object-cover" />
                </button>
              ))}
            </div>
          )}
        </div>

        {/* Info */}
        <div>
          {/* Category & badges */}
          <div className="flex items-center gap-2 mb-3">
            <Link
              to={`/products?category=${product.category?.slug}`}
              className="text-sm text-rose-500 font-medium hover:underline"
            >
              {product.category?.name}
            </Link>
            {product.isNew && <Badge variant="new">New</Badge>}
            {product.isSale && discountPercent && (
              <Badge variant="sale">-{discountPercent}%</Badge>
            )}
          </div>

          <h1 className="text-2xl md:text-3xl font-bold text-gray-900 mb-4">{product.name}</h1>

          {/* Rating */}
          <div className="flex items-center gap-2 mb-4">
            <div className="flex gap-1">
              {[1, 2, 3, 4, 5].map((s) => (
                <Star
                  key={s}
                  size={16}
                  className={s <= Math.round(product.rating) ? 'text-amber-400 fill-amber-400' : 'text-gray-200 fill-gray-200'}
                />
              ))}
            </div>
            <span className="text-sm font-medium text-gray-900">{product.rating.toFixed(1)}</span>
            <span className="text-sm text-gray-400">({product.reviewCount} reviews)</span>
          </div>

          {/* Price */}
          <div className="flex items-center gap-3 mb-6">
            <span className="text-3xl font-bold text-gray-900">${product.price.toFixed(2)}</span>
            {product.originalPrice && (
              <>
                <span className="text-lg text-gray-400 line-through">${product.originalPrice.toFixed(2)}</span>
                <Badge variant="sale">Save {discountPercent}%</Badge>
              </>
            )}
          </div>

          {/* Stock */}
          <div className="mb-6">
            {product.stock > 10 ? (
              <span className="text-sm text-green-600 font-medium">✓ In Stock</span>
            ) : product.stock > 0 ? (
              <span className="text-sm text-amber-600 font-medium">⚠ Only {product.stock} left</span>
            ) : (
              <span className="text-sm text-red-600 font-medium">✗ Out of Stock</span>
            )}
          </div>

          {/* Quantity */}
          <div className="flex items-center gap-4 mb-6">
            <span className="text-sm font-medium text-gray-700">Quantity:</span>
            <div className="flex items-center border border-gray-200 rounded-xl overflow-hidden">
              <button
                onClick={() => setQuantity((q) => Math.max(1, q - 1))}
                className="w-9 h-9 flex items-center justify-center hover:bg-gray-50 transition-colors text-gray-600"
              >
                <Minus size={14} />
              </button>
              <span className="w-12 text-center text-sm font-semibold">{quantity}</span>
              <button
                onClick={() => setQuantity((q) => Math.min(product.stock, q + 1))}
                disabled={product.stock === 0}
                className="w-9 h-9 flex items-center justify-center hover:bg-gray-50 transition-colors text-gray-600 disabled:opacity-50"
              >
                <Plus size={14} />
              </button>
            </div>
          </div>

          {/* Actions */}
          <div className="flex gap-3 mb-8">
            <Button
              size="lg"
              fullWidth
              isLoading={addingToCart}
              disabled={product.stock === 0}
              onClick={handleAddToCart}
              leftIcon={<ShoppingCart size={18} />}
            >
              {product.stock === 0 ? 'Out of Stock' : 'Add to Cart'}
            </Button>
            <button
              onClick={() => toggleWishlist(product)}
              className={`w-12 h-12 rounded-xl border-2 flex items-center justify-center transition-all flex-shrink-0 ${
                inWishlist
                  ? 'border-rose-500 bg-rose-50 text-rose-500'
                  : 'border-gray-200 text-gray-600 hover:border-rose-300 hover:text-rose-400'
              }`}
            >
              <Heart size={20} fill={inWishlist ? 'currentColor' : 'none'} />
            </button>
            <button className="w-12 h-12 rounded-xl border-2 border-gray-200 flex items-center justify-center text-gray-600 hover:bg-gray-50 transition-all flex-shrink-0">
              <Share2 size={18} />
            </button>
          </div>

          {/* Guarantees */}
          <div className="grid grid-cols-3 gap-3">
            {[
              { icon: Truck, text: 'Free Shipping' },
              { icon: Shield, text: 'Safe & Certified' },
              { icon: RefreshCw, text: '30-Day Returns' },
            ].map((g) => (
              <div key={g.text} className="flex flex-col items-center gap-1 p-3 bg-gray-50 rounded-xl text-center">
                <g.icon size={18} className="text-rose-500" />
                <span className="text-xs text-gray-600 font-medium">{g.text}</span>
              </div>
            ))}
          </div>

          {/* Meta info */}
          {(product.brand || product.ageRange) && (
            <div className="mt-4 space-y-1 text-sm text-gray-500">
              {product.brand && <p>Brand: <span className="text-gray-800 font-medium">{product.brand}</span></p>}
              {product.ageRange && <p>Age Range: <span className="text-gray-800 font-medium">{product.ageRange}</span></p>}
            </div>
          )}
        </div>
      </div>

      {/* Tabs */}
      <div className="mb-12">
        <div className="flex border-b border-gray-100 mb-6">
          {(['description', 'reviews'] as const).map((tab) => (
            <button
              key={tab}
              onClick={() => setActiveTab(tab)}
              className={`px-6 py-3 text-sm font-medium capitalize border-b-2 transition-colors ${
                activeTab === tab
                  ? 'border-rose-500 text-rose-600'
                  : 'border-transparent text-gray-500 hover:text-gray-700'
              }`}
            >
              {tab}
            </button>
          ))}
        </div>
        {activeTab === 'description' ? (
          <div className="prose max-w-none text-gray-600 text-sm leading-relaxed">
            <p>{product.description}</p>
          </div>
        ) : (
          <div className="text-center py-12 text-gray-400">
            <Star size={40} className="mx-auto mb-3 opacity-30" />
            <p>No reviews yet. Be the first to review!</p>
          </div>
        )}
      </div>

      {/* Related */}
      {(related.length > 0 || mockRelated.length > 0) && (
        <div>
          <h2 className="text-xl font-bold text-gray-900 mb-6">Related Products</h2>
          <div className="grid grid-cols-2 md:grid-cols-4 gap-6">
            {(related.length > 0 ? related : mockRelated).slice(0, 4).map((p) => (
              <ProductCard key={p.id} product={p} />
            ))}
          </div>
        </div>
      )}
    </div>
  );
};

const mockProduct: Product = {
  id: 1,
  name: 'Super Action Hero Set',
  slug: 'super-action-hero-set',
  description: 'An amazing set of action figures featuring 12 unique characters. Perfect for kids aged 6 and up. Includes collectible accessories and display stand. Made from safe, non-toxic materials that meet all international safety standards.',
  price: 29.99,
  originalPrice: 44.99,
  imageUrl: 'https://placehold.co/600x600/fce7f3/e11d48?text=Action+Hero+Set',
  images: [
    'https://placehold.co/600x600/fce7f3/e11d48?text=Main+Image',
    'https://placehold.co/600x600/f3f4f6/6b7280?text=Side+View',
    'https://placehold.co/600x600/ede9fe/7c3aed?text=Detail+View',
  ],
  category: { id: 1, name: 'Action Figures', slug: 'action-figures' },
  stock: 8,
  rating: 4.5,
  reviewCount: 124,
  brand: 'ToyZa Original',
  ageRange: '6-12 years',
  isNew: true,
  isSale: true,
  isFeatured: true,
  createdAt: new Date().toISOString(),
};

const mockRelated = Array.from({ length: 4 }, (_, i) => ({
  ...mockProduct,
  id: i + 10,
  name: `Related Toy ${i + 1}`,
  slug: `related-toy-${i + 1}`,
  price: 19.99 + i * 5,
  imageUrl: `https://placehold.co/300x300/fce7f3/e11d48?text=Related+${i + 1}`,
  originalPrice: undefined,
  isNew: false,
  isSale: false,
}));

export default ProductDetailPage;

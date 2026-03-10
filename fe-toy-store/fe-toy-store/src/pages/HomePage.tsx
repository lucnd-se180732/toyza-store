import React, { useEffect } from 'react';
import { Link } from 'react-router-dom';
import { ArrowRight, Truck, Shield, RefreshCw, Headphones, Star } from 'lucide-react';
import { Banner } from '../components/features/Banner';
import { ProductCard } from '../components/features/ProductCard';
import { Button } from '../components/common/Button';
import { Spinner } from '../components/common/Spinner';
import { useProducts } from '../hooks/useProducts';

const features = [
  { icon: Truck, title: 'Free Shipping', desc: 'On orders over $50' },
  { icon: Shield, title: 'Safe & Secure', desc: 'Non-toxic, child-safe materials' },
  { icon: RefreshCw, title: 'Easy Returns', desc: '30-day return policy' },
  { icon: Headphones, title: '24/7 Support', desc: 'Always here to help' },
];

const categoryHighlights = [
  { name: 'Action Figures', slug: 'action-figures', emoji: '🤖', color: 'bg-blue-50 text-blue-600' },
  { name: 'Board Games', slug: 'board-games', emoji: '🎲', color: 'bg-purple-50 text-purple-600' },
  { name: 'Dolls & Plush', slug: 'dolls-plush', emoji: '🧸', color: 'bg-pink-50 text-pink-600' },
  { name: 'Educational', slug: 'educational', emoji: '📚', color: 'bg-green-50 text-green-600' },
  { name: 'Outdoor', slug: 'outdoor-sports', emoji: '⚽', color: 'bg-orange-50 text-orange-600' },
  { name: 'Arts & Crafts', slug: 'arts-crafts', emoji: '🎨', color: 'bg-rose-50 text-rose-600' },
];

const HomePage: React.FC = () => {
  const { featured, newArrivals, isLoading, fetchFeatured, fetchNewArrivals } = useProducts();

  useEffect(() => {
    fetchFeatured();
    fetchNewArrivals();
  }, [fetchFeatured, fetchNewArrivals]);

  return (
    <div className="space-y-16">
      {/* Banner */}
      <section className="px-4 pt-6">
        <div className="max-w-7xl mx-auto">
          <Banner />
        </div>
      </section>

      {/* Features */}
      <section className="max-w-7xl mx-auto px-4">
        <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
          {features.map((f) => (
            <div
              key={f.title}
              className="flex items-center gap-3 p-4 bg-white rounded-xl shadow-sm border border-gray-100"
            >
              <div className="w-10 h-10 bg-rose-50 rounded-lg flex items-center justify-center flex-shrink-0">
                <f.icon size={20} className="text-rose-500" />
              </div>
              <div>
                <p className="text-sm font-semibold text-gray-900">{f.title}</p>
                <p className="text-xs text-gray-500">{f.desc}</p>
              </div>
            </div>
          ))}
        </div>
      </section>

      {/* Categories */}
      <section className="max-w-7xl mx-auto px-4">
        <div className="flex items-center justify-between mb-6">
          <h2 className="text-2xl font-bold text-gray-900">Shop by Category</h2>
          <Link to="/products" className="flex items-center gap-1 text-rose-500 text-sm font-medium hover:underline">
            View All <ArrowRight size={14} />
          </Link>
        </div>
        <div className="grid grid-cols-3 md:grid-cols-6 gap-4">
          {categoryHighlights.map((cat) => (
            <Link
              key={cat.slug}
              to={`/products?category=${cat.slug}`}
              className={`flex flex-col items-center gap-2 p-4 rounded-2xl ${cat.color} hover:scale-105 transition-transform`}
            >
              <span className="text-3xl">{cat.emoji}</span>
              <span className="text-xs font-semibold text-center">{cat.name}</span>
            </Link>
          ))}
        </div>
      </section>

      {/* Featured Products */}
      <section className="max-w-7xl mx-auto px-4">
        <div className="flex items-center justify-between mb-6">
          <div>
            <h2 className="text-2xl font-bold text-gray-900">Featured Products</h2>
            <p className="text-sm text-gray-500">Hand-picked by our team</p>
          </div>
          <Link to="/products?isFeatured=true">
            <Button variant="outline" size="sm" rightIcon={<ArrowRight size={14} />}>
              View All
            </Button>
          </Link>
        </div>
        {isLoading ? (
          <div className="flex justify-center py-12">
            <Spinner size="lg" />
          </div>
        ) : featured.length > 0 ? (
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
            {featured.slice(0, 10).map((product) => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>
        ) : (
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
            {mockProducts.slice(0, 10).map((product) => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>
        )}
      </section>

      {/* Promo Banner */}
      <section className="max-w-7xl mx-auto px-4">
        <div className="bg-gradient-to-r from-rose-500 to-pink-600 rounded-2xl p-8 md:p-12 text-white text-center">
          <h2 className="text-3xl font-bold mb-3">Special Offer!</h2>
          <p className="text-rose-100 mb-6">Get 20% off your first order with code WELCOME20</p>
          <Link to="/products">
            <Button variant="secondary" size="lg">Shop Now</Button>
          </Link>
        </div>
      </section>

      {/* New Arrivals */}
      <section className="max-w-7xl mx-auto px-4">
        <div className="flex items-center justify-between mb-6">
          <div>
            <h2 className="text-2xl font-bold text-gray-900">New Arrivals</h2>
            <p className="text-sm text-gray-500">Fresh from the shelf</p>
          </div>
          <Link to="/products?sortBy=newest">
            <Button variant="outline" size="sm" rightIcon={<ArrowRight size={14} />}>
              View All
            </Button>
          </Link>
        </div>
        {newArrivals.length > 0 ? (
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            {newArrivals.slice(0, 8).map((product) => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>
        ) : (
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            {mockProducts.slice(5, 13).map((product) => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>
        )}
      </section>

      {/* Testimonials */}
      <section className="bg-gray-50 py-16">
        <div className="max-w-7xl mx-auto px-4">
          <h2 className="text-2xl font-bold text-gray-900 text-center mb-10">
            What Parents Say
          </h2>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            {testimonials.map((t, i) => (
              <div key={i} className="bg-white p-6 rounded-2xl shadow-sm">
                <div className="flex gap-1 mb-3">
                  {[...Array(5)].map((_, s) => (
                    <Star
                      key={s}
                      size={14}
                      className={s < t.rating ? 'text-amber-400 fill-amber-400' : 'text-gray-200'}
                    />
                  ))}
                </div>
                <p className="text-gray-600 text-sm mb-4">"{t.comment}"</p>
                <div className="flex items-center gap-3">
                  <div className="w-9 h-9 rounded-full bg-rose-100 flex items-center justify-center">
                    <span className="text-rose-600 font-bold text-sm">{t.name[0]}</span>
                  </div>
                  <div>
                    <p className="text-sm font-semibold text-gray-900">{t.name}</p>
                    <p className="text-xs text-gray-400">{t.role}</p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </section>
    </div>
  );
};

// Mock data for display when API is not available
const mockProducts = Array.from({ length: 15 }, (_, i) => ({
  id: i + 1,
  name: `Toy Product ${i + 1}`,
  slug: `toy-product-${i + 1}`,
  description: 'A wonderful toy for kids of all ages.',
  price: 19.99 + i * 5,
  originalPrice: i % 3 === 0 ? 29.99 + i * 5 : undefined,
  imageUrl: `https://placehold.co/300x300/fce7f3/e11d48?text=Toy+${i + 1}`,
  category: { id: 1, name: 'Toys', slug: 'toys' },
  stock: i % 5 === 0 ? 0 : 10,
  rating: 3.5 + (i % 3) * 0.5,
  reviewCount: 20 + i * 3,
  isNew: i < 4,
  isSale: i % 3 === 0,
  isFeatured: i < 8,
  createdAt: new Date().toISOString(),
}));

const testimonials = [
  {
    rating: 5,
    comment: 'Amazing quality toys! My kids absolutely love everything we have bought from ToyZa.',
    name: 'Sarah M.',
    role: 'Mother of 2',
  },
  {
    rating: 5,
    comment: 'Great selection of educational toys. The delivery was fast and packaging was excellent.',
    name: 'James K.',
    role: 'Father of 3',
  },
  {
    rating: 4,
    comment: 'Very happy with my purchase. The toys are well-made and safe for young children.',
    name: 'Linda P.',
    role: 'Grandmother',
  },
];

export default HomePage;

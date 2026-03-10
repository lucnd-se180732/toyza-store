import React, { useEffect, useState } from 'react';
import { useSearchParams } from 'react-router-dom';
import { SlidersHorizontal, ChevronDown, X } from 'lucide-react';
import { ProductCard } from '../components/features/ProductCard';
import { Pagination } from '../components/common/Pagination';
import { Spinner } from '../components/common/Spinner';
import { Button } from '../components/common/Button';
import { useProducts } from '../hooks/useProducts';
import type { ProductFilter } from '../types/product.types';

const sortOptions = [
  { label: 'Most Popular', value: 'popular' },
  { label: 'Newest First', value: 'newest' },
  { label: 'Price: Low to High', value: 'price_asc' },
  { label: 'Price: High to Low', value: 'price_desc' },
  { label: 'Top Rated', value: 'rating' },
];

const ageRanges = ['0-2 years', '3-5 years', '6-8 years', '9-12 years', '12+ years'];
const priceRanges = [
  { label: 'Under $20', min: 0, max: 20 },
  { label: '$20 - $50', min: 20, max: 50 },
  { label: '$50 - $100', min: 50, max: 100 },
  { label: 'Over $100', min: 100, max: 9999 },
];

const categories = [
  { name: 'All Categories', slug: '' },
  { name: 'Action Figures', slug: 'action-figures' },
  { name: 'Board Games', slug: 'board-games' },
  { name: 'Dolls & Plush', slug: 'dolls-plush' },
  { name: 'Educational Toys', slug: 'educational' },
  { name: 'Outdoor & Sports', slug: 'outdoor-sports' },
  { name: 'Building & Construction', slug: 'building' },
  { name: 'Arts & Crafts', slug: 'arts-crafts' },
];

const ProductsPage: React.FC = () => {
  const [searchParams, setSearchParams] = useSearchParams();
  const [showFilters, setShowFilters] = useState(false);
  const [currentPage, setCurrentPage] = useState(0);
  const { products, categories: apiCategories, isLoading, fetchProducts, fetchCategories } = useProducts();

  const search = searchParams.get('search') || '';
  const categorySlug = searchParams.get('category') || '';
  const sortBy = (searchParams.get('sortBy') as ProductFilter['sortBy']) || 'popular';

  useEffect(() => {
    fetchCategories();
  }, [fetchCategories]);

  useEffect(() => {
    const filter: ProductFilter = {
      search: search || undefined,
      sortBy,
      page: currentPage,
      size: 20,
    };
    fetchProducts(filter);
  }, [search, sortBy, currentPage, fetchProducts]);

  const displayedProducts = products?.content || mockProducts;
  const totalPages = products?.totalPages || 1;

  const updateParam = (key: string, value: string) => {
    const params = new URLSearchParams(searchParams);
    if (value) {
      params.set(key, value);
    } else {
      params.delete(key);
    }
    setSearchParams(params);
    setCurrentPage(0);
  };

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      {/* Header */}
      <div className="flex flex-col sm:flex-row items-start sm:items-center justify-between gap-4 mb-6">
        <div>
          <h1 className="text-2xl font-bold text-gray-900">
            {search ? `Results for "${search}"` : 'All Products'}
          </h1>
          <p className="text-sm text-gray-500">
            {displayedProducts.length} products found
          </p>
        </div>
        <div className="flex items-center gap-3">
          <Button
            variant="outline"
            size="sm"
            leftIcon={<SlidersHorizontal size={14} />}
            onClick={() => setShowFilters((v) => !v)}
          >
            Filters
          </Button>
          <div className="relative">
            <select
              value={sortBy}
              onChange={(e) => updateParam('sortBy', e.target.value)}
              className="appearance-none pl-3 pr-8 py-2 text-sm border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-rose-300 bg-white"
            >
              {sortOptions.map((opt) => (
                <option key={opt.value} value={opt.value}>{opt.label}</option>
              ))}
            </select>
            <ChevronDown size={14} className="absolute right-2 top-1/2 -translate-y-1/2 text-gray-400 pointer-events-none" />
          </div>
        </div>
      </div>

      {/* Active filters */}
      {(search || categorySlug) && (
        <div className="flex flex-wrap gap-2 mb-4">
          {search && (
            <span className="flex items-center gap-1 px-3 py-1 bg-rose-50 text-rose-600 rounded-full text-sm">
              Search: {search}
              <button onClick={() => updateParam('search', '')} className="hover:text-rose-800">
                <X size={12} />
              </button>
            </span>
          )}
          {categorySlug && (
            <span className="flex items-center gap-1 px-3 py-1 bg-rose-50 text-rose-600 rounded-full text-sm">
              Category: {categorySlug}
              <button onClick={() => updateParam('category', '')} className="hover:text-rose-800">
                <X size={12} />
              </button>
            </span>
          )}
        </div>
      )}

      <div className="flex gap-6">
        {/* Filter sidebar */}
        {showFilters && (
          <aside className="w-64 flex-shrink-0">
            <div className="bg-white rounded-2xl shadow-sm border border-gray-100 p-4 sticky top-24 space-y-6">
              {/* Categories */}
              <div>
                <h3 className="font-semibold text-gray-900 mb-3">Category</h3>
                <div className="space-y-2">
                  {(apiCategories.length > 0 ? [{ name: 'All Categories', slug: '' }, ...apiCategories.map(c => ({ name: c.name, slug: c.slug }))] : categories).map((cat) => (
                    <label key={cat.slug} className="flex items-center gap-2 cursor-pointer">
                      <input
                        type="radio"
                        name="category"
                        checked={categorySlug === cat.slug}
                        onChange={() => updateParam('category', cat.slug)}
                        className="text-rose-500 focus:ring-rose-300"
                      />
                      <span className="text-sm text-gray-700">{cat.name}</span>
                    </label>
                  ))}
                </div>
              </div>

              {/* Price */}
              <div>
                <h3 className="font-semibold text-gray-900 mb-3">Price Range</h3>
                <div className="space-y-2">
                  {priceRanges.map((range) => (
                    <label key={range.label} className="flex items-center gap-2 cursor-pointer">
                      <input
                        type="checkbox"
                        className="rounded text-rose-500 focus:ring-rose-300"
                      />
                      <span className="text-sm text-gray-700">{range.label}</span>
                    </label>
                  ))}
                </div>
              </div>

              {/* Age Range */}
              <div>
                <h3 className="font-semibold text-gray-900 mb-3">Age Range</h3>
                <div className="space-y-2">
                  {ageRanges.map((age) => (
                    <label key={age} className="flex items-center gap-2 cursor-pointer">
                      <input
                        type="checkbox"
                        className="rounded text-rose-500 focus:ring-rose-300"
                      />
                      <span className="text-sm text-gray-700">{age}</span>
                    </label>
                  ))}
                </div>
              </div>
            </div>
          </aside>
        )}

        {/* Products grid */}
        <div className="flex-1">
          {isLoading ? (
            <div className="flex justify-center py-20">
              <Spinner size="lg" />
            </div>
          ) : displayedProducts.length === 0 ? (
            <div className="text-center py-20">
              <p className="text-gray-500 text-lg mb-2">No products found</p>
              <p className="text-gray-400 text-sm">Try adjusting your filters</p>
            </div>
          ) : (
            <>
              <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-4">
                {displayedProducts.map((product) => (
                  <ProductCard key={product.id} product={product} />
                ))}
              </div>
              <div className="mt-8 flex justify-center">
                <Pagination
                  currentPage={currentPage}
                  totalPages={totalPages}
                  onPageChange={setCurrentPage}
                />
              </div>
            </>
          )}
        </div>
      </div>
    </div>
  );
};

const mockProducts = Array.from({ length: 20 }, (_, i) => ({
  id: i + 1,
  name: `Toy Product ${i + 1}`,
  slug: `toy-product-${i + 1}`,
  description: 'A wonderful toy for kids.',
  price: 14.99 + i * 4,
  originalPrice: i % 4 === 0 ? 24.99 + i * 4 : undefined,
  imageUrl: `https://placehold.co/300x300/fce7f3/e11d48?text=Toy+${i + 1}`,
  category: { id: (i % 6) + 1, name: categories[(i % 6) + 1]?.name || 'Toys', slug: categories[(i % 6) + 1]?.slug || 'toys' },
  stock: i % 7 === 0 ? 0 : 15,
  rating: 3 + (i % 4) * 0.5,
  reviewCount: 10 + i * 5,
  isNew: i < 5,
  isSale: i % 4 === 0,
  isFeatured: i < 10,
  createdAt: new Date().toISOString(),
}));

export default ProductsPage;

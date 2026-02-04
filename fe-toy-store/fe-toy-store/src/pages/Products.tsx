/**
 * Products Page
 * Display list of products
 */

import React, { useState } from 'react';
import Button from '@components/common/Button';
import { formatCurrency } from '@utils/helpers';
import { useCart } from '@/context/CartContext';
import { useAuthContext } from '@/context/AuthContext';

interface Product {
  id: number;
  name: string;
  price: number;
  description: string;
  image?: string;
  category: string;
}

// Mock products data
const mockProducts: Product[] = [
  {
    id: 1,
    name: 'Building Blocks Set',
    price: 29.99,
    description: 'Creative building blocks for endless imagination',
    category: 'Construction',
  },
  {
    id: 2,
    name: 'Remote Control Car',
    price: 49.99,
    description: 'High-speed RC car with advanced controls',
    category: 'Vehicles',
  },
  {
    id: 3,
    name: 'Puzzle Adventure',
    price: 19.99,
    description: '500-piece jigsaw puzzle for family fun',
    category: 'Puzzles',
  },
  {
    id: 4,
    name: 'Action Figure Set',
    price: 34.99,
    description: 'Collectible action figures with accessories',
    category: 'Figures',
  },
  {
    id: 5,
    name: 'Educational Robot',
    price: 79.99,
    description: 'Interactive robot for learning coding',
    category: 'Educational',
  },
  {
    id: 6,
    name: 'Doll House',
    price: 89.99,
    description: 'Beautiful 3-story doll house with furniture',
    category: 'Dolls',
  },
];


export const Products: React.FC = () => {
  const [products] = useState<Product[]>(mockProducts);
  const [selectedCategory, setSelectedCategory] = useState<string>('All');
  const { addItem } = useCart();
  const { user } = useAuthContext();
  const categories = ['All', ...Array.from(new Set(products.map((p) => p.category)))];

  const filteredProducts =
    selectedCategory === 'All'
      ? products
      : products.filter((p) => p.category === selectedCategory);

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="container mx-auto px-4">
        {/* Header */}
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-gray-900 mb-2">Our Products</h1>
          <p className="text-gray-600">Discover our amazing collection of toys</p>
        </div>

        {/* Category Filter */}
        <div className="mb-8 flex flex-wrap gap-2">
          {categories.map((category) => (
            <Button
              key={category}
              variant={selectedCategory === category ? 'primary' : 'outline'}
              size="small"
              onClick={() => setSelectedCategory(category)}
            >
              {category}
            </Button>
          ))}
        </div>

        {/* Products Grid */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          {filteredProducts.map((product) => (
            <div
              key={product.id}
              className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-xl transition-shadow"
            >
              {/* Product Image Placeholder */}
              <div className="h-48 bg-gradient-to-br from-blue-400 to-purple-500 flex items-center justify-center text-white text-4xl">
                🎁
              </div>

              {/* Product Info */}
              <div className="p-6">
                <div className="flex items-start justify-between mb-2">
                  <h3 className="text-xl font-semibold text-gray-900">{product.name}</h3>
                  <span className="text-sm bg-blue-100 text-blue-800 px-2 py-1 rounded">
                    {product.category}
                  </span>
                </div>

                <p className="text-gray-600 mb-4">{product.description}</p>

                <div className="flex items-center justify-between">
                  <span className="text-2xl font-bold text-blue-600">
                    {formatCurrency(product.price)}
                  </span>
                  <Button
                      variant="primary"
                      size="small"
                      onClick={() => {
                        if (!user?.id) {
                          alert('Please login first');
                          return;
                        }

                        addItem(user.id, {
                          toyId: "33333333-3333-3333-3333-333333333333",
                          quantity: 1,
                        });
                      }}
                  >
                    Add to Cart
                  </Button>
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* No Products Message */}
        {filteredProducts.length === 0 && (
          <div className="text-center py-12">
            <p className="text-gray-600 text-lg">No products found in this category.</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default Products;

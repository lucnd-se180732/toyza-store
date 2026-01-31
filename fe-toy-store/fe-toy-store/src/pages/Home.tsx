/**
 * Home Page
 * Landing page with welcome content
 */

import React from 'react';
import { Link } from 'react-router-dom';
import { ROUTES, APP_NAME } from '@utils/constants';
import Button from '@components/common/Button';

export const Home: React.FC = () => {
  return (
    <div className="min-h-screen">
      {/* Hero Section */}
      <section className="bg-gradient-to-r from-blue-500 to-purple-600 text-white py-20">
        <div className="container mx-auto px-4 text-center">
          <h1 className="text-5xl font-bold mb-6">Welcome to {APP_NAME}</h1>
          <p className="text-xl mb-8 max-w-2xl mx-auto">
            Discover amazing toys for children of all ages. Quality products, safe materials, and
            endless fun!
          </p>
          <div className="flex gap-4 justify-center">
            <Link to={ROUTES.PRODUCTS}>
              <Button variant="primary" size="large">
                Shop Now
              </Button>
            </Link>
            <Link to={ROUTES.BLOG}>
              <Button variant="outline" size="large">
                Learn More
              </Button>
            </Link>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-16">
        <div className="container mx-auto px-4">
          <h2 className="text-3xl font-bold text-center mb-12">Why Choose Us?</h2>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
            <div className="text-center p-6 border rounded-lg hover:shadow-lg transition-shadow">
              <div className="text-4xl mb-4">🎯</div>
              <h3 className="text-xl font-semibold mb-2">Quality Products</h3>
              <p className="text-gray-600">
                All our toys are made with safe, high-quality materials
              </p>
            </div>
            <div className="text-center p-6 border rounded-lg hover:shadow-lg transition-shadow">
              <div className="text-4xl mb-4">🚚</div>
              <h3 className="text-xl font-semibold mb-2">Fast Delivery</h3>
              <p className="text-gray-600">
                Get your orders delivered quickly to your doorstep
              </p>
            </div>
            <div className="text-center p-6 border rounded-lg hover:shadow-lg transition-shadow">
              <div className="text-4xl mb-4">💯</div>
              <h3 className="text-xl font-semibold mb-2">Money Back Guarantee</h3>
              <p className="text-gray-600">
                100% satisfaction guaranteed or your money back
              </p>
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="bg-gray-100 py-16">
        <div className="container mx-auto px-4 text-center">
          <h2 className="text-3xl font-bold mb-4">Ready to Start Shopping?</h2>
          <p className="text-lg text-gray-600 mb-8">
            Join thousands of happy customers today!
          </p>
          <Link to={ROUTES.REGISTER}>
            <Button variant="primary" size="large">
              Create Account
            </Button>
          </Link>
        </div>
      </section>
    </div>
  );
};

export default Home;

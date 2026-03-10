import React from 'react';
import { WishlistPanel } from '../components/features/WishlistPanel';

const WishlistPage: React.FC = () => {
  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <div className="mb-8">
        <h1 className="text-2xl font-bold text-gray-900">My Wishlist</h1>
        <p className="text-sm text-gray-500 mt-1">Products you've saved for later</p>
      </div>
      <WishlistPanel />
    </div>
  );
};

export default WishlistPage;

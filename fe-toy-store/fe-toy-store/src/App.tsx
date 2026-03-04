/**
 * App Root
 * Wraps all providers in correct order and renders router
 */

import React from 'react';
import { BrowserRouter }    from 'react-router-dom';
import { AuthProvider }     from '@/context/AuthContext';
import { CartProvider }     from '@/context/CartContext';
import { WishlistProvider } from '@/context/WishlistContext';
import    AppRouter           from '@/routes/AppRouter';
import './App.css';

const App: React.FC = () => {
  return (
      <BrowserRouter>
        <AuthProvider>
          <CartProvider>
            <WishlistProvider>
              <AppRouter />
            </WishlistProvider>
          </CartProvider>
        </AuthProvider>
      </BrowserRouter>
  );
};

export default App;
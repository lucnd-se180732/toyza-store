/**
 * App Component
 * Main application entry point with routing and providers
 */

import React from 'react';
import { BrowserRouter as Router } from 'react-router-dom';
import { AuthProvider } from '@context/AuthContext';
import AppRoutes from './routes/AppRoutes';
import { Header } from '@components/layout/Header/Header.tsx';
import Footer from '@components/layout/Footer';
import './App.css';

const App: React.FC = () => {
  return (
    <Router>
      <AuthProvider>
        <div className="flex flex-col min-h-screen">
          <Header />
          <main className="flex-grow">
            <AppRoutes />
          </main>
          <Footer />
        </div>
      </AuthProvider>
    </Router>
  );
};

export default App;

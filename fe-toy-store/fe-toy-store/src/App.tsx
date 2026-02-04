/**
 * App Component
 * Main application entry point with routing and providers
 */

import React from 'react';
import {BrowserRouter as Router} from 'react-router-dom';
import {AuthProvider} from '@context/AuthContext';
import {CartProvider} from "@context/CartContext.tsx";
import AppRoutes from './routes/AppRoutes';
import Header from '@components/layout/Header';
import Footer from '@components/layout/Footer';
import {ProductProvider} from '@context/ProductContext.tsx';
import {CategoryProvider} from '@context/CategoryContext.tsx';
import './App.css';

const App: React.FC = () => {
    return (
        <Router>
            <AuthProvider>
                <CategoryProvider>
                    <ProductProvider>
                        <CartProvider>
                            <div className="flex flex-col min-h-screen">
                                <Header/>
                                <main className="flex-grow">
                                    <AppRoutes/>
                                </main>
                                <Footer/>
                            </div>
                        </CartProvider>
                    </ProductProvider>
                </CategoryProvider>
            </AuthProvider>
        </Router>
    );
};

export default App;

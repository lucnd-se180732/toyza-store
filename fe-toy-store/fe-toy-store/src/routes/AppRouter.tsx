/**
 * AppRouter
 * Layout wrapper + tất cả routes
 */

import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import { ROUTES } from '@/utils/constants';
import { useAuthContext } from '@/context/AuthContext';

import { Header } from '@components/layout/Header/Header';
import { Footer } from '@components/layout/Footer';

import { Home }  from '@/pages/Home';
import Login     from '@/pages/Login';
import Register  from '@/pages/Register';
import Products  from '@/pages/Products';
import Blog      from '@/pages/Blog';
import Dashboard from '@/pages/Dashboard';
import Chat      from '@/pages/Chat';

// ─── Protected Route ──────────────────────────────────────────────────────────

interface ProtectedRouteProps {
    children: React.ReactElement;
}

const ProtectedRoute: React.FC<ProtectedRouteProps> = ({ children }) => {
    const { isAuthenticated, isLoading } = useAuthContext();

    if (isLoading) {
        return (
            <div className="min-h-screen flex items-center justify-center">
                <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-[#E53935] mx-auto" />
            </div>
        );
    }

    return isAuthenticated ? children : <Navigate to={ROUTES.LOGIN} replace />;
};

// ─── Public Route ───────────────────────────────────────────────��─────────────

interface PublicRouteProps {
    children:    React.ReactElement;
    restricted?: boolean;
}

const PublicRoute: React.FC<PublicRouteProps> = ({ children, restricted = false }) => {
    const { isAuthenticated } = useAuthContext();

    if (isAuthenticated && restricted) {
        return <Navigate to={ROUTES.DASHBOARD} replace />;
    }

    return children;
};

// ─── AppRouter ────────────────────────────────────────────────────────────────

const AppRouter: React.FC = () => {
    return (
        <div className="flex flex-col min-h-screen">
            <Header />

            <main className="flex-grow">
                <Routes>
                    {/* Public */}
                    <Route path={ROUTES.HOME}     element={<Home />} />
                    <Route path={ROUTES.PRODUCTS} element={<Products />} />
                    <Route path={ROUTES.BLOG}     element={<Blog />} />

                    {/* Auth */}
                    <Route
                        path={ROUTES.LOGIN}
                        element={
                            <PublicRoute restricted>
                                <Login />
                            </PublicRoute>
                        }
                    />
                    <Route
                        path={ROUTES.REGISTER}
                        element={
                            <PublicRoute restricted>
                                <Register />
                            </PublicRoute>
                        }
                    />

                    {/* Protected */}
                    <Route
                        path={ROUTES.DASHBOARD}
                        element={
                            <ProtectedRoute>
                                <Dashboard />
                            </ProtectedRoute>
                        }
                    />
                    <Route
                        path={ROUTES.CHAT}
                        element={
                            <ProtectedRoute>
                                <Chat />
                            </ProtectedRoute>
                        }
                    />

                    {/* 404 */}
                    <Route
                        path={ROUTES.NOT_FOUND}
                        element={
                            <div className="min-h-screen flex items-center justify-center">
                                <div className="text-center">
                                    <h1 className="text-6xl font-bold text-gray-900 mb-4">404</h1>
                                    <p className="text-xl text-gray-600 mb-8">Page not found</p>
                                    <a
                                        href={ROUTES.HOME}
                                        className="px-6 py-3 bg-[#E53935] text-white rounded-lg hover:bg-[#C62828] transition-colors"
                                    >
                                        Go Home
                                    </a>
                                </div>
                            </div>
                        }
                    />
                </Routes>
            </main>

            <Footer />
        </div>
    );
};

export default AppRouter;
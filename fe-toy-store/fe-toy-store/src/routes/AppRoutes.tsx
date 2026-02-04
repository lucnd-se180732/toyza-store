/**
 * Application Routes
 * Defines all routes and protected route logic
 */

import React from 'react';
import {Routes, Route, Navigate} from 'react-router-dom';
import {useAuth} from '@hooks/useAuth';
import {ROUTES} from '@utils/constants';

// Pages
import Home from '@pages/Home';
import Login from '@pages/Login';
import Register from '@pages/Register';
import Products from '@pages/Products';
import Blog from '@pages/Blog';
import Dashboard from '@pages/Dashboard';
import ProductDetail from '@/pages/ProductDetailPage';

/**
 * ProtectedRoute Component
 * Redirects to login if user is not authenticated
 */
interface ProtectedRouteProps {
    children: React.ReactElement;
}

const ProtectedRoute: React.FC<ProtectedRouteProps> = ({children}) => {
    const {isAuthenticated, isLoading} = useAuth();

    if (isLoading) {
        return (
            <div className="min-h-screen flex items-center justify-center">
                <div className="text-center">
                    <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600 mx-auto"></div>
                    <p className="mt-4 text-gray-600">Loading...</p>
                </div>
            </div>
        );
    }

    if (!isAuthenticated) {
        return <Navigate to={ROUTES.LOGIN} replace/>;
    }

    return children;
};

/**
 * PublicRoute Component
 * Redirects to dashboard if user is already authenticated
 */
interface PublicRouteProps {
    children: React.ReactElement;
    restricted?: boolean;
}

const PublicRoute: React.FC<PublicRouteProps> = ({children, restricted = false}) => {
    const {isAuthenticated} = useAuth();

    if (isAuthenticated && restricted) {
        return <Navigate to={ROUTES.DASHBOARD} replace/>;
    }

    return children;
};

/**
 * AppRoutes Component
 * Main routing configuration
 */
export const AppRoutes: React.FC = () => {
    return (
        <Routes>
            {/* Public Routes */}
            <Route path={ROUTES.HOME} element={<Home/>}/>
            <Route path={ROUTES.PRODUCTS} element={<Products/>}/>
            <Route path={`${ROUTES.PRODUCTS}/:id`} element={<ProductDetail/>}/>
            <Route path={ROUTES.BLOG} element={<Blog/>}/>

            {/* Auth Routes - Redirect to dashboard if already logged in */}
            <Route
                path={ROUTES.LOGIN}
                element={
                    <PublicRoute restricted>
                        <Login/>
                    </PublicRoute>
                }
            />
            <Route
                path={ROUTES.REGISTER}
                element={
                    <PublicRoute restricted>
                        <Register/>
                    </PublicRoute>
                }
            />

            {/* Protected Routes - Require authentication */}
            <Route
                path={ROUTES.DASHBOARD}
                element={
                    <ProtectedRoute>
                        <Dashboard/>
                    </ProtectedRoute>
                }
            />

            {/* 404 Not Found - Catch all */}
            <Route
                path="*"
                element={
                    <div className="min-h-screen flex items-center justify-center">
                        <div className="text-center">
                            <h1 className="text-6xl font-bold text-gray-900 mb-4">404</h1>
                            <p className="text-xl text-gray-600 mb-8">Page not found</p>
                            <a
                                href={ROUTES.HOME}
                                className="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-colors"
                            >
                                Go Home
                            </a>
                        </div>
                    </div>
                }
            />
        </Routes>
    );
};

export default AppRoutes;

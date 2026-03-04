    /**
     * UserMenu Component
     * Right-side icons: Search (mobile), Wishlist, User dropdown, Cart
     */

    import { useState, useRef, useEffect } from 'react';
    import { Link } from 'react-router-dom';
    import { Search, Heart, ShoppingCart, User, ChevronDown, LogOut } from 'lucide-react';
    import { useAuthContext } from '@context/AuthContext';
    import { useCart } from '@hooks/useCart';
    import { useWishlist } from '@hooks/useWishlist';
    import { ROUTES } from '@utils/constants';
    import { SearchBar } from './SearchBar';
    
    export function UserMenu() {
        const { user, isAuthenticated, logout } = useAuthContext();
        const { cartItemCount } = useCart();
        const { wishlistCount } = useWishlist();

        const [isUserMenuOpen, setIsUserMenuOpen]   = useState(false);
        const [isMobileSearch, setIsMobileSearch]   = useState(false);
        const userMenuRef = useRef<HTMLDivElement>(null);

        // Close on outside click
        useEffect(() => {
            const handler = (e: MouseEvent) => {
                if (userMenuRef.current && !userMenuRef.current.contains(e.target as Node)) {
                    setIsUserMenuOpen(false);
                }
            };
            document.addEventListener('mousedown', handler);
            return () => document.removeEventListener('mousedown', handler);
        }, []);

        return (
            <div className="flex items-center gap-1">

                {/* Search icon — mobile only */}
                <button
                    className="md:hidden p-2 hover:bg-gray-100 rounded-lg"
                    onClick={() => setIsMobileSearch(!isMobileSearch)}
                >
                    <Search className="w-6 h-6" />
                </button>

                {/* Mobile Search Bar (toggle) */}
                {isMobileSearch && (
                    <div className="absolute top-16 left-0 right-0 z-50 bg-white border-b border-gray-200 px-4 py-3 md:hidden">
                        <SearchBar placeholder="Search for toys..." />
                    </div>
                )}

                {/* Wishlist */}
                <Link
                    to={ROUTES.WISHLIST}
                    className="hidden sm:flex p-2 hover:bg-gray-100 rounded-lg relative"
                >
                    <Heart className="w-6 h-6" />
                    {wishlistCount > 0 && (
                        <span className="absolute -top-1 -right-1 w-5 h-5 bg-[#E53935] text-white text-xs rounded-full flex items-center justify-center font-semibold">
                {wishlistCount}
              </span>
                    )}
                </Link>

                {/* User — authenticated */}
                {isAuthenticated ? (
                    <div className="relative" ref={userMenuRef}>
                        <button
                            onClick={() => setIsUserMenuOpen(!isUserMenuOpen)}
                            className="hidden sm:flex items-center gap-2 px-3 py-2 hover:bg-gray-100 rounded-lg"
                        >
                            {/* Avatar */}
                            <div className="w-8 h-8 bg-[#E53935] rounded-full flex items-center justify-center text-white text-sm font-bold">
                                {user?.firstName?.charAt(0)}
                                {user?.lastName?.charAt(0)}
                            </div>
                            <ChevronDown
                                className={`w-4 h-4 transition-transform duration-200 ${isUserMenuOpen ? 'rotate-180' : ''}`}
                            />
                        </button>

                        {/* Dropdown */}
                        {isUserMenuOpen && (
                            <div className="absolute right-0 top-full mt-2 w-64 bg-white border-2 border-gray-200 rounded-2xl shadow-xl overflow-hidden z-50">
                                {/* User Info */}
                                <div className="p-4 bg-gray-50 border-b border-gray-200">
                                    <p className="font-semibold text-gray-900">
                                        {user?.firstName} {user?.lastName}
                                    </p>
                                    <p className="text-sm text-gray-500">{user?.email}</p>
                                    {user?.role && (
                                        <span
                                            className={`inline-block mt-2 px-2 py-1 text-xs font-semibold rounded-full ${
                                                user.role === 'ADMIN'
                                                    ? 'bg-[#E53935] text-white'
                                                    : user.role === 'STAFF'
                                                        ? 'bg-blue-500 text-white'
                                                        : 'bg-gray-200 text-gray-700'
                                            }`}
                                        >
                        {user.role}
                      </span>
                                    )}
                                </div>

                                {/* Menu Items */}
                                <div className="py-2">
                                    {user?.role === 'ADMIN' && (
                                        <Link
                                            to={ROUTES.ADMIN}
                                            onClick={() => setIsUserMenuOpen(false)}
                                            className="block px-4 py-2 text-gray-700 hover:bg-red-50 transition-colors"
                                        >
                                            Admin Dashboard
                                        </Link>
                                    )}
                                    {user?.role === 'STAFF' && (
                                        <Link
                                            to={ROUTES.STAFF}
                                            onClick={() => setIsUserMenuOpen(false)}
                                            className="block px-4 py-2 text-gray-700 hover:bg-red-50 transition-colors"
                                        >
                                            Staff Dashboard
                                        </Link>
                                    )}
                                    <Link
                                        to={ROUTES.ORDERS}
                                        onClick={() => setIsUserMenuOpen(false)}
                                        className="block px-4 py-2 text-gray-700 hover:bg-red-50 transition-colors"
                                    >
                                        My Orders
                                    </Link>
                                    <Link
                                        to={ROUTES.WISHLIST}
                                        onClick={() => setIsUserMenuOpen(false)}
                                        className="block px-4 py-2 text-gray-700 hover:bg-red-50 transition-colors"
                                    >
                                        My Wishlist
                                    </Link>

                                    <div className="border-t border-gray-200 my-2" />

                                    <button
                                        onClick={() => { logout(); setIsUserMenuOpen(false); }}
                                        className="w-full text-left px-4 py-2 text-[#E53935] hover:bg-red-50 transition-colors flex items-center gap-2"
                                    >
                                        <LogOut className="w-4 h-4" />
                                        Logout
                                    </button>
                                </div>
                            </div>
                        )}
                    </div>
                ) : (
                    // User — not authenticated
                    <Link
                        to={ROUTES.LOGIN}
                        className="hidden sm:flex p-2 hover:bg-gray-100 rounded-lg"
                    >
                        <User className="w-6 h-6" />
                    </Link>
                )}

                {/* Cart */}
                <Link
                    to={ROUTES.CART}
                    className="relative p-2 hover:bg-gray-100 rounded-lg"
                >
                    <ShoppingCart className="w-6 h-6" />
                    {cartItemCount > 0 && (
                        <span className="absolute -top-1 -right-1 w-5 h-5 bg-[#E53935] text-white text-xs rounded-full flex items-center justify-center font-semibold">
                {cartItemCount}
              </span>
                    )}
                </Link>
            </div>
        );
    }
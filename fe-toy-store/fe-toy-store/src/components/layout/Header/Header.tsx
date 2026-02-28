/**
 * Header Component
 * Main navigation header with logo, categories, search, and user menu
 */

import { useState } from 'react';
import { Menu, X } from 'lucide-react';
import { Link } from 'react-router-dom';
import { motion, AnimatePresence } from 'framer-motion';
import { CategoriesDropdown } from './CategoriesDropdown';
import { UserMenu } from '../Header/UserMenu';
import { MobileMenu } from './MobileMenu';
import { SearchBar } from './SearchBar';
import { ROUTES } from '@utils/constants';

export function Header() {
  const [isMobileOpen, setIsMobileOpen] = useState(false);

  return (
      <header className="bg-white border-b border-gray-200 sticky top-0 z-50 shadow-sm">
        <div className="container mx-auto px-4">

          {/* ── Main Row ── */}
          <div className="flex items-center justify-between py-4 gap-4">

            {/* Logo */}
            <div className="flex items-center gap-2">
              <button
                  className="lg:hidden p-2 hover:bg-gray-100 rounded-lg"
                  onClick={() => setIsMobileOpen(!isMobileOpen)}
              >
                {isMobileOpen ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
              </button>

              <Link to={ROUTES.HOME} className="flex items-center gap-2">
                <div className="w-10 h-10 bg-[#E53935] rounded-xl flex items-center justify-center text-2xl">
                  🧸
                </div>
                <span className="text-2xl font-bold text-[#E53935] hidden sm:block">
                ToyKingdom
              </span>
              </Link>
            </div>

            {/* Search Bar — Desktop */}
            <div className="hidden md:flex flex-1 max-w-2xl">
              <SearchBar />
            </div>

            {/* Right Side: Categories (desktop) + UserMenu */}
            <div className="hidden lg:block">
              <CategoriesDropdown />
            </div>

            <UserMenu />
          </div>

          {/* ── Desktop Nav Links ── */}
          <div className="hidden lg:flex items-center gap-6 pb-4">
            {(['New Arrivals', 'Best Sellers', 'Brands', 'Sale'] as const).map((label) => (
                <Link
                    key={label}
                    to={ROUTES.PRODUCTS}
                    className="text-gray-700 hover:text-[#E53935] font-medium transition-colors"
                >
                  {label}
                </Link>
            ))}
          </div>
        </div>

        {/* ── Mobile Menu ── */}
        <AnimatePresence>
          {isMobileOpen && (
              <motion.div
                  initial={{ height: 0, opacity: 0 }}
                  animate={{ height: 'auto', opacity: 1 }}
                  exit={{ height: 0, opacity: 0 }}
                  transition={{ duration: 0.3 }}
                  className="overflow-hidden"
              >
                <MobileMenu close={() => setIsMobileOpen(false)} />
              </motion.div>
          )}
        </AnimatePresence>
      </header>
  );
}
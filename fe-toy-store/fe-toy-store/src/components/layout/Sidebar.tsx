/**
 * Sidebar Component
 * Navigation sidebar for dashboard or admin sections
 */

import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import { ROUTES } from '@utils/constants';

interface SidebarItem {
  path: string;
  label: string;
  icon?: string;
}

const sidebarItems: SidebarItem[] = [
  { path: ROUTES.DASHBOARD, label: 'Dashboard' },
  { path: ROUTES.PRODUCTS, label: 'Products' },
  { path: ROUTES.BLOG, label: 'Blog' },
];

export const Sidebar: React.FC = () => {
  const location = useLocation();

  const isActive = (path: string): boolean => {
    return location.pathname === path;
  };

  return (
    <aside className="bg-gray-800 text-white w-64 min-h-screen p-4">
      <nav className="space-y-2">
        {sidebarItems.map((item) => (
          <Link
            key={item.path}
            to={item.path}
            className={`block px-4 py-3 rounded-lg transition-colors ${
              isActive(item.path)
                ? 'bg-blue-600 text-white'
                : 'text-gray-300 hover:bg-gray-700 hover:text-white'
            }`}
          >
            {item.label}
          </Link>
        ))}
      </nav>
    </aside>
  );
};

export default Sidebar;

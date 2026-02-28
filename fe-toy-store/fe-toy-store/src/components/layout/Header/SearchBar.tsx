/**
 * SearchBar Component
 * Reusable search input for Header (desktop & mobile)
 */

import { useState } from 'react';
import { Search } from 'lucide-react';
import { useNavigate } from 'react-router-dom';
import { ROUTES } from '@utils/constants';

interface SearchBarProps {
    placeholder?: string;
    className?: string;
}

export function SearchBar({
                              placeholder = 'Search for toys, brands, and more...',
                              className = '',
                          }: SearchBarProps) {
    const [query, setQuery] = useState('');
    const navigate = useNavigate();

    const handleSubmit = (e: React.FormEvent) => {
        e.preventDefault();
        if (query.trim()) {
            navigate(`${ROUTES.PRODUCTS}?search=${encodeURIComponent(query.trim())}`);
        }
    };

    return (
        <form onSubmit={handleSubmit} className={`relative w-full ${className}`}>
            <input
                type="text"
                value={query}
                onChange={(e) => setQuery(e.target.value)}
                placeholder={placeholder}
                className="w-full pl-12 pr-4 py-3 bg-gray-100 rounded-xl focus:outline-none focus:ring-2 focus:ring-[#E53935] transition-all"
            />
            <button type="submit" className="absolute left-4 top-1/2 -translate-y-1/2">
                <Search className="w-5 h-5 text-gray-500" />
            </button>
        </form>
    );
}
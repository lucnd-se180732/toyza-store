/**
 * AnnouncementBar Component
 * Rotating announcement banner at the top of the page
 */

import { useState, useEffect } from 'react';
import { Truck, Gift, Tag, Zap, X } from 'lucide-react';

const ANNOUNCEMENTS = [
    { icon: <Truck className="w-4 h-4" />,  text: 'Free Shipping on Orders Over 500.000đ' },
    { icon: <Gift className="w-4 h-4" />,   text: 'Get 20% OFF Your First Order' },
    { icon: <Tag className="w-4 h-4" />,    text: 'Tết Sale - Giảm Đến 40%' },
    { icon: <Zap className="w-4 h-4" />,    text: 'Sản Phẩm Mới Về Mỗi Tuần' },
];

export function AnnouncementBar() {
    const [currentIndex, setCurrentIndex] = useState(0);
    const [isVisible, setIsVisible]       = useState(true);

    useEffect(() => {
        const interval = setInterval(() => {
            setCurrentIndex((prev) => (prev + 1) % ANNOUNCEMENTS.length);
        }, 4000);
        return () => clearInterval(interval);
    }, []);

    if (!isVisible) return null;

    return (
        <div className="bg-[#E53935] text-white py-2.5 text-center relative overflow-hidden">
            <div className="container mx-auto px-4 relative">

                {/* Text */}
                <div className="flex items-center justify-center gap-2 text-sm font-medium transition-all duration-500">
                    {ANNOUNCEMENTS[currentIndex].icon}
                    <span>{ANNOUNCEMENTS[currentIndex].text}</span>
                </div>

                {/* Close Button */}
                <button
                    onClick={() => setIsVisible(false)}
                    className="absolute right-0 top-1/2 -translate-y-1/2 p-1 hover:bg-white/20 rounded transition-colors"
                >
                    <X className="w-4 h-4" />
                </button>

                {/* Progress Dots */}
                <div className="absolute left-1/2 -translate-x-1/2 bottom-0 flex gap-1">
                    {ANNOUNCEMENTS.map((_, index) => (
                        <div
                            key={index}
                            className={`h-0.5 rounded-full transition-all duration-300 ${
                                index === currentIndex ? 'w-4 bg-white' : 'w-2 bg-white/40'
                            }`}
                        />
                    ))}
                </div>
            </div>
        </div>
    );
}
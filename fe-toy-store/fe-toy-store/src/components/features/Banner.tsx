import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { ChevronLeft, ChevronRight } from 'lucide-react';
import { Button } from '../common/Button';

interface BannerSlide {
  id: number;
  title: string;
  subtitle: string;
  description: string;
  image: string;
  ctaText: string;
  ctaLink: string;
  bgColor: string;
  textColor: string;
}

const slides: BannerSlide[] = [
  {
    id: 1,
    title: 'Spark Their',
    subtitle: 'Imagination',
    description: 'Discover thousands of toys that make learning fun and exciting for kids of all ages.',
    image: 'https://placehold.co/600x400/fce7f3/e11d48?text=Toys+Collection',
    ctaText: 'Shop Now',
    ctaLink: '/products',
    bgColor: 'from-rose-50 to-pink-100',
    textColor: 'text-rose-900',
  },
  {
    id: 2,
    title: 'New Arrivals',
    subtitle: 'Just In!',
    description: 'Check out the latest toys and games that kids are going crazy about right now.',
    image: 'https://placehold.co/600x400/ede9fe/7c3aed?text=New+Arrivals',
    ctaText: 'Explore New',
    ctaLink: '/products?sortBy=newest',
    bgColor: 'from-violet-50 to-purple-100',
    textColor: 'text-purple-900',
  },
  {
    id: 3,
    title: 'Big Sale',
    subtitle: 'Up to 50% Off',
    description: 'Limited time deals on popular toys and educational games. Grab them before they are gone!',
    image: 'https://placehold.co/600x400/fef9c3/ca8a04?text=Big+Sale',
    ctaText: 'View Deals',
    ctaLink: '/products?sortBy=sale',
    bgColor: 'from-yellow-50 to-amber-100',
    textColor: 'text-amber-900',
  },
];

export const Banner: React.FC = () => {
  const [current, setCurrent] = useState(0);

  useEffect(() => {
    const timer = setInterval(() => {
      setCurrent((c) => (c + 1) % slides.length);
    }, 5000);
    return () => clearInterval(timer);
  }, []);

  const prev = () => setCurrent((c) => (c - 1 + slides.length) % slides.length);
  const next = () => setCurrent((c) => (c + 1) % slides.length);
  const slide = slides[current];

  return (
    <div className={`relative overflow-hidden rounded-2xl bg-gradient-to-br ${slide.bgColor} transition-all duration-500`}>
      <div className="max-w-7xl mx-auto px-6 py-10 md:py-16 flex flex-col md:flex-row items-center gap-8">
        {/* Text */}
        <div className="flex-1 text-center md:text-left">
          <h1 className={`text-3xl md:text-5xl font-bold ${slide.textColor} mb-2`}>
            {slide.title}
            <br />
            <span className="text-rose-500">{slide.subtitle}</span>
          </h1>
          <p className="text-gray-600 text-base md:text-lg mb-6 max-w-md">{slide.description}</p>
          <Link to={slide.ctaLink}>
            <Button size="lg">{slide.ctaText}</Button>
          </Link>
        </div>

        {/* Image */}
        <div className="flex-1 flex justify-center">
          <img
            src={slide.image}
            alt={slide.title}
            className="w-full max-w-sm rounded-xl shadow-lg object-cover"
          />
        </div>
      </div>

      {/* Navigation */}
      <button
        onClick={prev}
        className="absolute left-4 top-1/2 -translate-y-1/2 w-10 h-10 bg-white/80 hover:bg-white rounded-full shadow-md flex items-center justify-center transition-all"
      >
        <ChevronLeft size={20} />
      </button>
      <button
        onClick={next}
        className="absolute right-4 top-1/2 -translate-y-1/2 w-10 h-10 bg-white/80 hover:bg-white rounded-full shadow-md flex items-center justify-center transition-all"
      >
        <ChevronRight size={20} />
      </button>

      {/* Dots */}
      <div className="absolute bottom-4 left-1/2 -translate-x-1/2 flex gap-2">
        {slides.map((_, i) => (
          <button
            key={i}
            onClick={() => setCurrent(i)}
            className={`h-2 rounded-full transition-all duration-300 ${
              i === current ? 'w-6 bg-rose-500' : 'w-2 bg-gray-300'
            }`}
          />
        ))}
      </div>
    </div>
  );
};

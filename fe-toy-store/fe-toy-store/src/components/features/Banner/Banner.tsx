import React from 'react';
import { Link } from 'react-router-dom';

const Banner: React.FC = () => {
    return (
        <section className="bg-gradient-to-r from-blue-50 to-yellow-50 py-16">
            <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
                <div className="flex flex-col md:flex-row items-center justify-between gap-10">
                    {/* Text Content */}
                    <div className="flex-1 text-center md:text-left">
            <span className="inline-block bg-yellow-100 text-yellow-700 text-sm font-semibold px-3 py-1 rounded-full mb-4">
              🎉 New Arrivals 2026
            </span>
                        <h1 className="text-4xl md:text-5xl font-extrabold text-gray-800 leading-tight mb-4">
                            Discover the Best <br />
                            <span className="text-blue-600">Toys for Kids</span>
                        </h1>
                        <p className="text-gray-500 text-lg mb-8">
                            Safe, fun, and educational toys for children of all ages. Shop now and spark imagination!
                        </p>
                        <div className="flex gap-4 justify-center md:justify-start">
                            <Link
                                to="/products"
                                className="bg-blue-600 text-white px-6 py-3 rounded-full font-semibold hover:bg-blue-700 transition-colors"
                            >
                                Shop Now
                            </Link>
                            <Link
                                to="/categories"
                                className="border border-blue-600 text-blue-600 px-6 py-3 rounded-full font-semibold hover:bg-blue-50 transition-colors"
                            >
                                Browse Categories
                            </Link>
                        </div>
                    </div>
                    {/* Image */}
                    <div className="flex-1 flex justify-center">
                        <img
                            src="/assets/images/banner-hero.png"
                            alt="Toys Banner"
                            className="w-full max-w-md drop-shadow-xl"
                        />
                    </div>
                </div>
            </div>
        </section>
    );
};

export default Banner;
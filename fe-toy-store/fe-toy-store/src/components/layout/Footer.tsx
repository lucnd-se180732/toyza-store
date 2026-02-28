/**
 * Footer Component
 */

import React from 'react';
import { Link } from 'react-router-dom';
import { Mail, Phone, MapPin } from 'lucide-react';
import { FaFacebookF, FaInstagram, FaYoutube, FaTwitter } from 'react-icons/fa';

import { APP_NAME } from '@utils/constants';
import { Button } from '@/components/common/Button';
import { Input } from '@/components/common/Input';

export const Footer: React.FC = () => {
  const currentYear = new Date().getFullYear();

  return (
      <footer className="bg-toy-gray-900 text-white mt-20">

        {/* Newsletter */}
        <div className="bg-toy-red">
          <div className="container mx-auto px-4 py-12">
            <div className="max-w-3xl mx-auto text-center">
              <h3 className="text-2xl font-bold mb-2">
                Join Our Toy Kingdom!
              </h3>
              <p className="mb-6 text-white/90">
                Subscribe to get special offers, free giveaways, and exclusive deals.
              </p>

              <div className="flex gap-3 max-w-md mx-auto">
                <Input
                    type="email"
                    placeholder="Enter your email"
                    className="bg-white/20 border-white/30 text-white placeholder:text-white/70 focus:bg-white/30"
                />
                <Button variant="secondary">
                  Subscribe
                </Button>
              </div>
            </div>
          </div>
        </div>

        {/* Main Footer */}
        <div className="container mx-auto px-4 py-16">
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-8">

            {/* About */}
            <div>
              <div className="flex items-center gap-2 mb-4">
                <div className="w-10 h-10 bg-toy-red rounded-xl flex items-center justify-center text-2xl">
                  🧸
                </div>
                <span className="text-xl font-bold">{APP_NAME}</span>
              </div>

              <p className="text-toy-gray-400 mb-4">
                Your trusted destination for quality toys that inspire creativity,
                learning, and endless fun.
              </p>

              <div className="flex gap-3">
                {[FaFacebookF, FaInstagram, FaYoutube, FaTwitter].map((Icon, i) => (
                    <a
                        key={i}
                        href="#"
                        className="w-10 h-10 bg-white/10 hover:bg-toy-red rounded-lg flex items-center justify-center transition-colors"
                    >
                      <Icon className="w-5 h-5" />
                    </a>
                ))}
              </div>
            </div>

            {/* Customer Service */}
            <div>
              <h4 className="font-bold text-lg mb-4">Customer Service</h4>
              <ul className="space-y-2 text-toy-gray-400">
                <li><Link to="/help" className="hover:text-white">Help Center</Link></li>
                <li><Link to="/track-order" className="hover:text-white">Track Your Order</Link></li>
                <li><Link to="/returns" className="hover:text-white">Returns & Exchanges</Link></li>
                <li><Link to="/shipping" className="hover:text-white">Shipping Info</Link></li>
              </ul>
            </div>

            {/* Quick Links */}
            <div>
              <h4 className="font-bold text-lg mb-4">Quick Links</h4>
              <ul className="space-y-2 text-toy-gray-400">
                <li><Link to="/about" className="hover:text-white">About Us</Link></li>
                <li><Link to="/privacy" className="hover:text-white">Privacy Policy</Link></li>
                <li><Link to="/terms" className="hover:text-white">Terms & Conditions</Link></li>
              </ul>
            </div>

            {/* Contact */}
            <div>
              <h4 className="font-bold text-lg mb-4">Contact Us</h4>
              <ul className="space-y-3 text-toy-gray-400">
                <li className="flex items-start gap-3">
                  <MapPin className="w-5 h-5 text-toy-red mt-0.5" />
                  123 Toy Street, Play City
                </li>

                <li className="flex items-center gap-3">
                  <Phone className="w-5 h-5 text-toy-red" />
                  <a href="tel:+1234567890" className="hover:text-white">
                    +1 (234) 567-890
                  </a>
                </li>

                <li className="flex items-center gap-3">
                  <Mail className="w-5 h-5 text-toy-red" />
                  <a href="mailto:hello@toykingdom.com" className="hover:text-white">
                    hello@toykingdom.com
                  </a>
                </li>
              </ul>
            </div>

          </div>
        </div>

        {/* Bottom */}
        <div className="border-t border-white/10">
          <div className="container mx-auto px-4 py-6 flex flex-col md:flex-row items-center justify-between text-sm text-toy-gray-400">
            <p>
              © {currentYear} {APP_NAME}. All rights reserved.
            </p>
          </div>
        </div>

      </footer>
  );
};

export default Footer;

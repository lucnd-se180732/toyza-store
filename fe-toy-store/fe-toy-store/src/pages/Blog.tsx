/**
 * Blog Page
 * Display blog posts and articles
 */

import React, { useState } from 'react';
import { formatDate } from '@utils/helpers';

interface BlogPost {
  id: number;
  title: string;
  excerpt: string;
  author: string;
  date: string;
  category: string;
  readTime: string;
}

// Mock blog posts
const mockPosts: BlogPost[] = [
  {
    id: 1,
    title: 'Top 10 Educational Toys for Kids in 2026',
    excerpt: 'Discover the best educational toys that combine fun and learning...',
    author: 'Sarah Johnson',
    date: '2026-01-20',
    category: 'Education',
    readTime: '5 min read',
  },
  {
    id: 2,
    title: 'Safety Guidelines for Choosing Toys',
    excerpt: 'Learn about important safety features to look for when buying toys...',
    author: 'Michael Chen',
    date: '2026-01-15',
    category: 'Safety',
    readTime: '4 min read',
  },
  {
    id: 3,
    title: 'The Benefits of STEM Toys',
    excerpt: 'How STEM toys can help develop critical thinking and problem-solving skills...',
    author: 'Emily Davis',
    date: '2026-01-10',
    category: 'Education',
    readTime: '6 min read',
  },
  {
    id: 4,
    title: 'Best Outdoor Toys for Active Play',
    excerpt: 'Get kids moving with these exciting outdoor toys and activities...',
    author: 'David Wilson',
    date: '2026-01-05',
    category: 'Outdoor',
    readTime: '5 min read',
  },
];

export const Blog: React.FC = () => {
  const [posts] = useState<BlogPost[]>(mockPosts);

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="container mx-auto px-4">
        {/* Header */}
        <div className="mb-12 text-center">
          <h1 className="text-4xl font-bold text-gray-900 mb-2">Our Blog</h1>
          <p className="text-gray-600 max-w-2xl mx-auto">
            Insights, tips, and guides for choosing the perfect toys for your children
          </p>
        </div>

        {/* Blog Posts Grid */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-8 max-w-6xl mx-auto">
          {posts.map((post) => (
            <article
              key={post.id}
              className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-xl transition-shadow cursor-pointer"
            >
              {/* Featured Image Placeholder */}
              <div className="h-48 bg-gradient-to-br from-green-400 to-blue-500 flex items-center justify-center text-white text-5xl">
                📝
              </div>

              {/* Post Content */}
              <div className="p-6">
                {/* Category & Read Time */}
                <div className="flex items-center justify-between mb-3">
                  <span className="text-sm bg-blue-100 text-blue-800 px-3 py-1 rounded-full">
                    {post.category}
                  </span>
                  <span className="text-sm text-gray-500">{post.readTime}</span>
                </div>

                {/* Title */}
                <h2 className="text-2xl font-bold text-gray-900 mb-2 hover:text-blue-600 transition-colors">
                  {post.title}
                </h2>

                {/* Excerpt */}
                <p className="text-gray-600 mb-4">{post.excerpt}</p>

                {/* Meta Info */}
                <div className="flex items-center justify-between pt-4 border-t border-gray-200">
                  <div className="flex items-center">
                    <div className="w-10 h-10 bg-gray-300 rounded-full flex items-center justify-center text-gray-600 font-semibold mr-3">
                      {post.author.charAt(0)}
                    </div>
                    <div>
                      <p className="text-sm font-medium text-gray-900">{post.author}</p>
                      <p className="text-xs text-gray-500">{formatDate(post.date)}</p>
                    </div>
                  </div>
                  <button className="text-blue-600 hover:text-blue-800 font-medium text-sm">
                    Read More →
                  </button>
                </div>
              </div>
            </article>
          ))}
        </div>

        {/* Load More Button */}
        <div className="text-center mt-12">
          <button className="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-colors">
            Load More Posts
          </button>
        </div>
      </div>
    </div>
  );
};

export default Blog;

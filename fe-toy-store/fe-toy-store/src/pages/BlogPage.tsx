import React from 'react';
import { Calendar, Clock, ArrowRight, Tag } from 'lucide-react';
import { Button } from '../components/common/Button';

const blogPosts = [
  {
    id: 1,
    title: '10 Best Educational Toys for Kids Ages 3-5',
    excerpt: 'Discover the top educational toys that help develop cognitive skills, creativity, and problem-solving abilities in young children.',
    image: 'https://placehold.co/600x400/fce7f3/e11d48?text=Educational+Toys',
    date: '2024-01-15',
    readTime: '5 min read',
    category: 'Educational',
    author: { name: 'Emma Wilson', avatar: null },
  },
  {
    id: 2,
    title: 'Why Board Games Are Great for Family Bonding',
    excerpt: 'Family game nights are making a comeback. Learn how board games can strengthen family relationships and develop important life skills.',
    image: 'https://placehold.co/600x400/ede9fe/7c3aed?text=Board+Games',
    date: '2024-01-10',
    readTime: '4 min read',
    category: 'Family',
    author: { name: 'James Park', avatar: null },
  },
  {
    id: 3,
    title: 'Top 5 STEM Toys Every Future Engineer Should Have',
    excerpt: 'Building a passion for science and engineering starts young. These STEM toys spark curiosity and inspire the next generation.',
    image: 'https://placehold.co/600x400/fef9c3/ca8a04?text=STEM+Toys',
    date: '2024-01-05',
    readTime: '6 min read',
    category: 'STEM',
    author: { name: 'Sarah Chen', avatar: null },
  },
  {
    id: 4,
    title: 'Safe Toy Shopping Guide for Parents',
    excerpt: 'How to identify quality, age-appropriate, and safe toys for your children. A comprehensive guide every parent needs to read.',
    image: 'https://placehold.co/600x400/d1fae5/059669?text=Safety+Guide',
    date: '2023-12-28',
    readTime: '7 min read',
    category: 'Safety',
    author: { name: 'Dr. Michael Brown', avatar: null },
  },
  {
    id: 5,
    title: "Top Toy Trends for 2024",
    excerpt: "From interactive robots to eco-friendly toys, discover what's hot in the toy industry this year and what kids are loving.",
    image: 'https://placehold.co/600x400/fce7f3/e11d48?text=Toy+Trends+2024',
    date: '2023-12-20',
    readTime: '5 min read',
    category: 'Trends',
    author: { name: 'Lisa Taylor', avatar: null },
  },
  {
    id: 6,
    title: 'Creative Play: Benefits of Art and Craft Toys',
    excerpt: 'Explore how arts and crafts toys help children express themselves, develop fine motor skills, and build creative confidence.',
    image: 'https://placehold.co/600x400/ede9fe/7c3aed?text=Arts+and+Crafts',
    date: '2023-12-15',
    readTime: '4 min read',
    category: 'Creative',
    author: { name: 'Anna Kim', avatar: null },
  },
];

const BlogPage: React.FC = () => {
  const [featured, ...rest] = blogPosts;

  const formatDate = (dateStr: string) =>
    new Date(dateStr).toLocaleDateString('en-US', { month: 'long', day: 'numeric', year: 'numeric' });

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      {/* Header */}
      <div className="text-center mb-12">
        <h1 className="text-4xl font-bold text-gray-900 mb-3">ToyZa Blog</h1>
        <p className="text-gray-500 text-lg max-w-2xl mx-auto">
          Tips, guides, and inspiration for parents and toy enthusiasts
        </p>
      </div>

      {/* Featured post */}
      <div className="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden mb-10">
        <div className="grid grid-cols-1 md:grid-cols-2">
          <img
            src={featured.image}
            alt={featured.title}
            className="w-full h-64 md:h-full object-cover"
          />
          <div className="p-8 flex flex-col justify-center">
            <span className="inline-flex items-center gap-1 text-xs font-semibold text-rose-500 bg-rose-50 px-3 py-1 rounded-full mb-4 w-fit">
              <Tag size={12} />
              {featured.category}
            </span>
            <h2 className="text-2xl font-bold text-gray-900 mb-3 hover:text-rose-500 transition-colors cursor-pointer">
              {featured.title}
            </h2>
            <p className="text-gray-500 text-sm mb-4">{featured.excerpt}</p>
            <div className="flex items-center gap-4 text-xs text-gray-400 mb-6">
              <span className="flex items-center gap-1">
                <Calendar size={12} />
                {formatDate(featured.date)}
              </span>
              <span className="flex items-center gap-1">
                <Clock size={12} />
                {featured.readTime}
              </span>
            </div>
            <Button rightIcon={<ArrowRight size={14} />} className="w-fit">
              Read Article
            </Button>
          </div>
        </div>
      </div>

      {/* Grid posts */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {rest.map((post) => (
          <article
            key={post.id}
            className="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden hover:shadow-md transition-shadow group"
          >
            <div className="overflow-hidden">
              <img
                src={post.image}
                alt={post.title}
                className="w-full h-48 object-cover group-hover:scale-105 transition-transform duration-500"
              />
            </div>
            <div className="p-5">
              <span className="inline-flex items-center gap-1 text-xs font-semibold text-rose-500 bg-rose-50 px-2 py-0.5 rounded-full mb-3">
                <Tag size={10} />
                {post.category}
              </span>
              <h3 className="font-bold text-gray-900 mb-2 group-hover:text-rose-500 transition-colors line-clamp-2">
                {post.title}
              </h3>
              <p className="text-sm text-gray-500 mb-4 line-clamp-3">{post.excerpt}</p>
              <div className="flex items-center justify-between text-xs text-gray-400">
                <div className="flex items-center gap-3">
                  <span className="flex items-center gap-1">
                    <Calendar size={11} />
                    {formatDate(post.date)}
                  </span>
                  <span className="flex items-center gap-1">
                    <Clock size={11} />
                    {post.readTime}
                  </span>
                </div>
                <button className="flex items-center gap-1 text-rose-500 font-medium hover:underline text-xs">
                  Read <ArrowRight size={11} />
                </button>
              </div>
            </div>
          </article>
        ))}
      </div>

      {/* Load more */}
      <div className="text-center mt-10">
        <Button variant="outline" size="lg">Load More Articles</Button>
      </div>
    </div>
  );
};

export default BlogPage;

export interface Category {
  id: number;
  name: string;
  slug: string;
  imageUrl?: string;
}

export interface Product {
  id: number;
  name: string;
  slug: string;
  description: string;
  price: number;
  originalPrice?: number;
  imageUrl: string;
  images?: string[];
  category: Category;
  stock: number;
  rating: number;
  reviewCount: number;
  tags?: string[];
  isFeatured?: boolean;
  isNew?: boolean;
  isSale?: boolean;
  ageRange?: string;
  brand?: string;
  createdAt: string;
}

export interface ProductFilter {
  categoryId?: number;
  minPrice?: number;
  maxPrice?: number;
  search?: string;
  sortBy?: 'price_asc' | 'price_desc' | 'newest' | 'rating' | 'popular';
  ageRange?: string;
  brand?: string;
  page?: number;
  size?: number;
}

export interface Review {
  id: number;
  productId: number;
  userId: number;
  userName: string;
  userAvatar?: string;
  rating: number;
  comment: string;
  createdAt: string;
}

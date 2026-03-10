import apiClient from './api.client';
import type { Product, ProductFilter, Category, Review } from '../types/product.types';
import type { Page } from '../types/pagination.types';

export const productService = {
  getProducts: (filter: ProductFilter = {}) => {
    const params = new URLSearchParams();
    if (filter.categoryId) params.append('categoryId', filter.categoryId.toString());
    if (filter.minPrice !== undefined) params.append('minPrice', filter.minPrice.toString());
    if (filter.maxPrice !== undefined) params.append('maxPrice', filter.maxPrice.toString());
    if (filter.search) params.append('search', filter.search);
    if (filter.sortBy) params.append('sortBy', filter.sortBy);
    if (filter.ageRange) params.append('ageRange', filter.ageRange);
    if (filter.brand) params.append('brand', filter.brand);
    if (filter.page !== undefined) params.append('page', filter.page.toString());
    if (filter.size !== undefined) params.append('size', filter.size.toString());
    return apiClient.get<Page<Product>>(`/products?${params.toString()}`);
  },

  getProductById: (id: number) =>
    apiClient.get<Product>(`/products/${id}`),

  getProductBySlug: (slug: string) =>
    apiClient.get<Product>(`/products/slug/${slug}`),

  getFeaturedProducts: () =>
    apiClient.get<Product[]>('/products/featured'),

  getNewProducts: () =>
    apiClient.get<Product[]>('/products/new'),

  getSaleProducts: () =>
    apiClient.get<Product[]>('/products/sale'),

  getRelatedProducts: (productId: number) =>
    apiClient.get<Product[]>(`/products/${productId}/related`),

  getCategories: () =>
    apiClient.get<Category[]>('/categories'),

  getReviews: (productId: number) =>
    apiClient.get<Review[]>(`/products/${productId}/reviews`),

  createReview: (productId: number, data: { rating: number; comment: string }) =>
    apiClient.post<Review>(`/products/${productId}/reviews`, data),
};

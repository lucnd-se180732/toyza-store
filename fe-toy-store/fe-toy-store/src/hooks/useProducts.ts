import { useState, useCallback } from 'react';
import type { Product, ProductFilter, Category } from '../types/product.types';
import type { Page } from '../types/pagination.types';
import { productService } from '../services/product.service';

export function useProducts() {
  const [products, setProducts] = useState<Page<Product> | null>(null);
  const [featured, setFeatured] = useState<Product[]>([]);
  const [newArrivals, setNewArrivals] = useState<Product[]>([]);
  const [saleProducts, setSaleProducts] = useState<Product[]>([]);
  const [categories, setCategories] = useState<Category[]>([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const fetchProducts = useCallback(async (filter: ProductFilter = {}) => {
    try {
      setIsLoading(true);
      setError(null);
      const res = await productService.getProducts(filter);
      setProducts(res.data);
    } catch {
      setError('Failed to load products');
    } finally {
      setIsLoading(false);
    }
  }, []);

  const fetchFeatured = useCallback(async () => {
    try {
      const res = await productService.getFeaturedProducts();
      setFeatured(res.data);
    } catch {
      console.error('Failed to load featured products');
    }
  }, []);

  const fetchNewArrivals = useCallback(async () => {
    try {
      const res = await productService.getNewProducts();
      setNewArrivals(res.data);
    } catch {
      console.error('Failed to load new arrivals');
    }
  }, []);

  const fetchSaleProducts = useCallback(async () => {
    try {
      const res = await productService.getSaleProducts();
      setSaleProducts(res.data);
    } catch {
      console.error('Failed to load sale products');
    }
  }, []);

  const fetchCategories = useCallback(async () => {
    try {
      const res = await productService.getCategories();
      setCategories(res.data);
    } catch {
      console.error('Failed to load categories');
    }
  }, []);

  return {
    products,
    featured,
    newArrivals,
    saleProducts,
    categories,
    isLoading,
    error,
    fetchProducts,
    fetchFeatured,
    fetchNewArrivals,
    fetchSaleProducts,
    fetchCategories,
  };
}

/**
 * useProducts Hook
 * Fetch products từ API thật với pagination
 */

import { useState, useEffect, useCallback } from 'react';
import productService from '@/services/product.service';
import type { Product } from '@/types/product.types';
import type { PageRequest } from '@/types/pagination.types';
import type { ProductPageResponse } from '@/services/product.service';

interface UseProductsReturn {
    products:      Product[];
    totalElements: number;
    totalPages:    number;
    currentPage:   number;
    isLoading:     boolean;
    error:         string | null;
    fetchProducts: (params?: PageRequest) => Promise<void>;
    goToPage:      (page: number) => void;
}

export const useProducts = (initialParams: PageRequest = {}): UseProductsReturn => {
    const [data, setData]         = useState<ProductPageResponse | null>(null);
    const [isLoading, setLoading] = useState(false);
    const [error, setError]       = useState<string | null>(null);
    const [params, setParams]     = useState<PageRequest>({
        page:      0,
        size:      10,
        sortBy:    'name',
        direction: 'ASC',
        ...initialParams,
    });

    const fetchProducts = useCallback(async (newParams?: PageRequest) => {
        setLoading(true);
        setError(null);
        try {
            const merged = { ...params, ...newParams };
            setParams(merged);
            const result = await productService.getAll(merged);
            setData(result);
        } catch (err: any) {
            setError(err.message ?? 'Failed to fetch products');
            console.error('Error fetching products:', err);
        } finally {
            setLoading(false);
        }
    }, [params]);

    useEffect(() => {
        fetchProducts();
    }, []); // chỉ fetch 1 lần khi mount

    const goToPage = useCallback((page: number) => {
        fetchProducts({ page });
    }, [fetchProducts]);

    return {
        products:      data?.products      ?? [],
        totalElements: data?.totalElements ?? 0,
        totalPages:    data?.totalPages    ?? 0,
        currentPage:   data?.currentPage   ?? 0,
        isLoading,
        error,
        fetchProducts,
        goToPage,
    };
};
/**
 * Product Service
 * Gọi API thật từ BE — GET /toys
 */

import apiService               from './api.service';
import { mapToyToProduct, mapToysToProducts } from '@/utils/mappers';
import { API_ENDPOINTS }        from '@/utils/constants';
import type { ToyResponseDTO, Product } from '@/types/product.types';
import type { PageResponse, PageRequest } from '@/types/pagination.types';

// ─── Response Types ───────────────────────────────────────────────────────────

export interface ProductPageResponse {
    products:      Product[];
    totalElements: number;
    totalPages:    number;
    currentPage:   number;
    size:          number;
    first:         boolean;
    last:          boolean;
}

// ─── Service ────────────────────────────────────────────────────────────���─────

const productService = {
    /**
     * GET /toys
     * Lấy danh sách sản phẩm có pagination
     */
    getAll: async (params: PageRequest = {}): Promise<ProductPageResponse> => {
        const {
            page      = 0,
            size      = 10,
            sortBy    = 'name',
            direction = 'ASC',
        } = params;

        const query = new URLSearchParams({
            page:      String(page),
            size:      String(size),
            sortBy,
            direction,
        }).toString();

        const data = await apiService.get<PageResponse<ToyResponseDTO>>(
            `${API_ENDPOINTS.PRODUCTS.LIST}?${query}`
        );

        return {
            products:      mapToysToProducts(data.content),
            totalElements: data.totalElements,
            totalPages:    data.totalPages,
            currentPage:   data.number,
            size:          data.size,
            first:         data.first,
            last:          data.last,
        };
    },

    /**
     * GET /toys/{id}
     * Lấy chi tiết sản phẩm theo ID
     */
    getById: async (id: string): Promise<Product> => {
        const data = await apiService.get<ToyResponseDTO>(
            API_ENDPOINTS.PRODUCTS.DETAIL(id)
        );
        return mapToyToProduct(data);
    },
};

export default productService;
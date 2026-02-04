import ApiService from '@/services/api.service';
import type {CategoryResponseDto} from '@/types/category.types';
import { API_ENDPOINTS } from '@/utils/constants';

class CategoryService {
    getAll(): Promise<CategoryResponseDto[]> {
        return ApiService.get(API_ENDPOINTS.CATEGORIES.LIST);
    }

    getById(id: string): Promise<CategoryResponseDto> {
        return ApiService.get(API_ENDPOINTS.CATEGORIES.DETAIL(id));
    }

    create(payload: Partial<CategoryResponseDto>): Promise<CategoryResponseDto> {
        return ApiService.post(API_ENDPOINTS.CATEGORIES.CREATE, payload);
    }

    update(
        id: string,
        payload: Partial<CategoryResponseDto>
    ): Promise<CategoryResponseDto> {
        return ApiService.put(API_ENDPOINTS.CATEGORIES.UPDATE(id), payload);
    }

    delete(id: string): Promise<void> {
        return ApiService.delete(API_ENDPOINTS.CATEGORIES.DELETE(id));
    }
}

export default new CategoryService();

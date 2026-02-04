import ApiService from '@/services/api.service';
import { API_ENDPOINTS } from '@/utils/constants';
import type {PageDto} from '@/types/page.types';
import type {ToyResponseDto} from '@/types/toy.types';

interface GetToysParams {
    page?: number;
    size?: number;
    sortBy?: string;
    direction?: 'ASC' | 'DESC';
    categoryId?: string | null;
}

class ToyService {
    getAll(params?: GetToysParams): Promise<PageDto<ToyResponseDto>> {
        return ApiService.get(API_ENDPOINTS.TOYS.LIST, {
            params: {
                page: params?.page ?? 0,
                size: params?.size ?? 12,
                sortBy: params?.sortBy ?? 'name',
                direction: params?.direction ?? 'ASC',
                categoryId: params?.categoryId ?? undefined,
            },
        });
    }

    getById(id: string): Promise<ToyResponseDto> {
        return ApiService.get(API_ENDPOINTS.TOYS.DETAIL(id));
    }

    // Toy Sets (parent toys)
    getToySets(params?: GetToysParams): Promise<PageDto<ToyResponseDto>> {
        return ApiService.get(API_ENDPOINTS.TOYS.SETS, {
            params: {
                page: params?.page ?? 0,
                size: params?.size ?? 12,
                sortBy: params?.sortBy ?? 'name',
                direction: params?.direction ?? 'ASC',
                categoryId: params?.categoryId ?? undefined,
            },
        });
    }

    // Standalone toys
    getStandaloneToys(params?: GetToysParams): Promise<PageDto<ToyResponseDto>> {
        return ApiService.get(API_ENDPOINTS.TOYS.STANDALONE, {
            params: {
                page: params?.page ?? 0,
                size: params?.size ?? 12,
                sortBy: params?.sortBy ?? 'name',
                direction: params?.direction ?? 'ASC',
                categoryId: params?.categoryId ?? undefined,
            },
        });
    }

    // Child toys by parent
    getChildToys(parentId: string, params?: GetToysParams): Promise<PageDto<ToyResponseDto>> {
        return ApiService.get(API_ENDPOINTS.TOYS.CHILDREN(parentId), {
            params: {
                page: params?.page ?? 0,
                size: params?.size ?? 12,
                sortBy: params?.sortBy ?? 'name',
                direction: params?.direction ?? 'ASC',
                categoryId: params?.categoryId ?? undefined,
            },
        });
    }

    create(payload: Partial<ToyResponseDto>): Promise<ToyResponseDto> {
        return ApiService.post(API_ENDPOINTS.TOYS.CREATE, payload);
    }

    update(id: string, payload: Partial<ToyResponseDto>): Promise<ToyResponseDto> {
        return ApiService.put(API_ENDPOINTS.TOYS.UPDATE(id), payload);
    }

    delete(id: string): Promise<void> {
        return ApiService.delete(API_ENDPOINTS.TOYS.DELETE(id));
    }
}

export default new ToyService();
/**
 * Mock Products Data
 * Sync với ToyResponseDTO từ BE:
 *   id, name, description, price, sku, status, categoryId, parentToyId, childToys, toyImages
 */

import type { ToyResponseDTO } from '@/types/product.types';

export const MOCK_TOYS: ToyResponseDTO[] = [
    {
        id:          'a1b2c3d4-0001-0000-0000-000000000001',
        name:        'LEGO Ninjago City Markets 60271',
        description: 'Bộ LEGO Ninjago siêu hot dành cho trẻ 8-12 tuổi',
        price:       850000,
        sku:         'LG-60271',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 1, imageUrl: 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0002-0000-0000-000000000002',
        name:        'LEGO Classic Creative Building Set 11002',
        description: 'Bộ LEGO Classic sáng tạo không giới hạn',
        price:       450000,
        sku:         'LG-11002',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 2, imageUrl: 'https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0003-0000-0000-000000000003',
        name:        'LEGO Technic Monster Jam Grave Digger',
        description: 'Xe tải LEGO Technic địa hình mạnh mẽ',
        price:       1200000,
        sku:         'LG-42118',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 3, imageUrl: 'https://images.unsplash.com/photo-1566576912321-d58ddd7a6088?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0004-0000-0000-000000000004',
        name:        'LEGO Star Wars The Mandalorian',
        description: 'LEGO Star Wars phiên bản The Mandalorian',
        price:       980000,
        sku:         'LG-75292',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 4, imageUrl: 'https://images.unsplash.com/photo-1608889335941-32ac5f2041b9?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0005-0000-0000-000000000005',
        name:        'LEGO Harry Potter Hogwarts Castle',
        description: 'Lâu đài Hogwarts huyền thoại',
        price:       3500000,
        sku:         'LG-71043',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 5, imageUrl: 'https://images.unsplash.com/photo-1535378917042-10a22c95931a?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0006-0000-0000-000000000006',
        name:        'LEGO City Police Station 60316',
        description: 'Đồn cảnh sát LEGO City',
        price:       1100000,
        sku:         'LG-60316',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 6, imageUrl: 'https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0007-0000-0000-000000000007',
        name:        'Robot Lập Trình STEM Thông Minh',
        description: 'Robot lập trình STEM cho bé 8-12 tuổi',
        price:       650000,
        sku:         'RT-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000002',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 7, imageUrl: 'https://images.unsplash.com/photo-1546776230-bb86256870ce?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0008-0000-0000-000000000008',
        name:        'Bộ Xếp Hình Sáng Tạo 500 Mảnh',
        description: 'Bộ xếp hình giáo dục 500 mảnh',
        price:       320000,
        sku:         'ED-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000003',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 8, imageUrl: 'https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0009-0000-0000-000000000009',
        name:        'Búp Bê Barbie Fashionista 2026',
        description: 'Búp bê Barbie thời trang 2026',
        price:       285000,
        sku:         'DL-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000004',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 9, imageUrl: 'https://images.unsplash.com/photo-1601361364311-950d35186297?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0010-0000-0000-000000000010',
        name:        'Xe Điều Khiển Từ Xa Tốc Độ Cao',
        description: 'Xe điều khiển từ xa tốc độ cao',
        price:       480000,
        sku:         'RC-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000002',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 10, imageUrl: 'https://images.unsplash.com/photo-1594736797933-d0501ba2fe65?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0011-0000-0000-000000000011',
        name:        'Bộ Đồ Chơi Nấu Ăn Mini Kitchen',
        description: 'Bộ đồ chơi nấu ăn mini cho bé',
        price:       390000,
        sku:         'DP-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000004',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 11, imageUrl: 'https://images.unsplash.com/photo-1555664424-778a1e5e1b48?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0012-0000-0000-000000000012',
        name:        'Board Game Cờ Tỷ Phú Việt Nam',
        description: 'Board game Cờ Tỷ Phú phiên bản Việt Nam',
        price:       250000,
        sku:         'BG-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000005',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 12, imageUrl: 'https://images.unsplash.com/photo-1611996575749-79a3a250f948?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0013-0000-0000-000000000013',
        name:        'Combo LEGO Tết - Rồng Vàng May Mắn',
        description: 'Combo LEGO Tết đặc biệt Rồng Vàng May Mắn',
        price:       750000,
        sku:         'CB-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000006',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 13, imageUrl: 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0014-0000-0000-000000000014',
        name:        'Combo Đồ Chơi Tết Thiếu Nhi 2026',
        description: 'Combo đồ chơi Tết dành cho thiếu nhi 2026',
        price:       580000,
        sku:         'CB-002',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000006',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 14, imageUrl: 'https://images.unsplash.com/photo-1553158399-3796bdbc82fd?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0015-0000-0000-000000000015',
        name:        'Set Bút Màu + Sách Tô Màu Cho Bé',
        description: 'Set bút màu kèm sách tô màu cho bé',
        price:       180000,
        sku:         'AC-001',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000007',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 15, imageUrl: 'https://images.unsplash.com/photo-1513364776144-60967b0f800f?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0016-0000-0000-000000000016',
        name:        'Combo Xếp Hình Giáo Dục STEM 3-in-1',
        description: 'Combo xếp hình giáo dục STEM 3 trong 1',
        price:       420000,
        sku:         'CB-003',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000006',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 16, imageUrl: 'https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0017-0000-0000-000000000017',
        name:        'Combo Búp Bê + Nhà Búp Bê Mini',
        description: 'Combo búp bê kèm nhà búp bê thu nhỏ',
        price:       680000,
        sku:         'CB-004',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000006',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 17, imageUrl: 'https://images.unsplash.com/photo-1601361364311-950d35186297?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0018-0000-0000-000000000018',
        name:        'Combo Robot + Bộ Dụng Cụ Lắp Ráp',
        description: 'Combo robot kèm bộ dụng cụ lắp ráp',
        price:       790000,
        sku:         'CB-005',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000006',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 18, imageUrl: 'https://images.unsplash.com/photo-1546776230-bb86256870ce?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0019-0000-0000-000000000019',
        name:        'LEGO City Garbage Truck 60386',
        description: 'Xe rác LEGO City',
        price:       520000,
        sku:         'LG-60386',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 19, imageUrl: 'https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0020-0000-0000-000000000020',
        name:        'LEGO City Hospital 60330',
        description: 'Bệnh viện LEGO City',
        price:       1800000,
        sku:         'LG-60330',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 20, imageUrl: 'https://images.unsplash.com/photo-1566576912321-d58ddd7a6088?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0021-0000-0000-000000000021',
        name:        'LEGO City Fire Station 60320',
        description: 'Trạm cứu hỏa LEGO City',
        price:       950000,
        sku:         'LG-60320',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 21, imageUrl: 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0022-0000-0000-000000000022',
        name:        'LEGO City Train Station 60335',
        description: 'Ga tàu hỏa LEGO City',
        price:       2100000,
        sku:         'LG-60335',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 22, imageUrl: 'https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0023-0000-0000-000000000023',
        name:        'LEGO City Shopping Mall 40574',
        description: 'Trung tâm thương mại LEGO City',
        price:       680000,
        sku:         'LG-40574',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 23, imageUrl: 'https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=400', isPrimary: true },
        ],
    },
    {
        id:          'a1b2c3d4-0024-0000-0000-000000000024',
        name:        'LEGO City Airport 60261',
        description: 'Sân bay LEGO City',
        price:       1450000,
        sku:         'LG-60261',
        status:      'ACTIVE',
        categoryId:  'cat-0000-0000-0000-000000000001',
        parentToyId: null,
        childToys:   [],
        toyImages: [
            { id: 24, imageUrl: 'https://images.unsplash.com/photo-1566576912321-d58ddd7a6088?w=400', isPrimary: true },
        ],
    },
];

// ─── Mock PageResponse (giả lập BE trả về) ───────────────────────────────────

import type { PageResponse } from '@/types/pagination.types';

export const MOCK_PAGE_RESPONSE: PageResponse<ToyResponseDTO> = {
    content:          MOCK_TOYS,
    totalElements:    MOCK_TOYS.length,
    totalPages:       Math.ceil(MOCK_TOYS.length / 10),
    number:           0,
    size:             10,
    first:            true,
    last:             false,
    empty:            false,
    numberOfElements: 10,
};

// ─── Helpers ──────────────────────────────────────────────────────────────────

import { mapToyToProduct, mapToysToProducts } from '@/utils/mappers';
import type { Product } from '@/types/product.types';

export const PRODUCTS: Product[] = mapToysToProducts(MOCK_TOYS);

export const getProductById = (id: string): Product | undefined =>
    PRODUCTS.find((p) => p.id === id);

export const getProductsByCategory = (categoryId: string): Product[] =>
    PRODUCTS.filter((p) => p.categoryId === categoryId);

export const getFeaturedProducts = (limit = 8): Product[] =>
    PRODUCTS.slice(0, limit);
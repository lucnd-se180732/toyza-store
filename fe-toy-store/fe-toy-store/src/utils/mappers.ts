/**
 * Mappers
 * Convert BE response types → FE types
 */

import type { ToyResponseDTO, ToyImageResponseDTO, Product } from '@/types/product.types';

// ─── Helper ───────────────────────────────────────────────────────────────────

/**
 * Lấy ảnh chính từ toyImages
 * BE field: imageUrl (không phải url)
 * Ưu tiên isPrimary = true, fallback về index 0
 */
const getPrimaryImage = (images: ToyImageResponseDTO[]): string => {
    if (!images || images.length === 0) return '/placeholder-toy.png';
    const primary = images.find((img) => img.isPrimary === true);
    return primary?.imageUrl ?? images[0].imageUrl;
};

// ─── Mapper ───────────────────────────────────────────────────────────────────

/**
 * Map ToyResponseDTO → Product
 */
export const mapToyToProduct = (toy: ToyResponseDTO): Product => ({
    // ── Từ BE ──────────────────────────────────────────────────
    id:          toy.id,
    name:        toy.name,
    description: toy.description,
    price:       toy.price,
    sku:         toy.sku,
    status:      toy.status,
    categoryId:  toy.categoryId,
    parentToyId: toy.parentToyId ?? null,
    childToys:   toy.childToys?.map(mapToyToProduct) ?? [],
    toyImages:   toy.toyImages ?? [],

    // ── Computed ───────────────────────────────────────────────
    image: getPrimaryImage(toy.toyImages ?? []),
});

/**
 * Map ToyResponseDTO[] → Product[]
 */
export const mapToysToProducts = (toys: ToyResponseDTO[]): Product[] =>
    toys.map(mapToyToProduct);
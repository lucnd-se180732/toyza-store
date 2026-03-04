/**
 * Product Types
 * Sync với BE: ToyResponseDTO, ToyImageResponseDTO, Status
 */

// ─── Enums — đồng bộ với BE ───────────────────────────────────────────────────

export type ToyStatus = 'ACTIVE' | 'INACTIVE';  // BE: public enum Status

// ─── BE Response Types (raw từ API) ──────────────────────────────────────────

export interface ToyImageResponseDTO {
    id:         number;        // BE: Long
    imageUrl:   string;        // BE: imageUrl (không phải url)
    isPrimary:  boolean;       // BE: Boolean
}

export interface ToyResponseDTO {
    id:           string;                  // BE: UUID → string
    name:         string;
    description:  string;
    price:        number;                  // BE: BigDecimal → number
    sku:          string;
    status:       ToyStatus;              // BE: Status enum
    categoryId:   string;                 // BE: UUID → string
    parentToyId:  string | null;          // BE: UUID → string | null
    childToys:    ToyResponseDTO[];       // BE: Set<ToyResponseDTO>
    toyImages:    ToyImageResponseDTO[];  // BE: List<ToyImageResponseDTO>
}

// ─── FE Product Type (mapped từ ToyResponseDTO) ──────────────────────────────

export interface Product {
    // ── Fields từ BE ───────────────────────────────────────────
    id:           string;
    name:         string;
    description?: string;
    price:        number;
    sku?:         string;
    status?:      ToyStatus;
    categoryId?:  string;
    parentToyId?: string | null;
    childToys?:   Product[];
    toyImages?:   ToyImageResponseDTO[];

    // ── Computed cho FE ────────────────────────────────────────
    image:          string;     // lấy từ toyImages[isPrimary=true].imageUrl hoặc toyImages[0].imageUrl
    originalPrice?: number;     // FE only
    discount?:      number;     // FE only
    badge?:         string;     // FE only

    // ── Optional FE-only ───────────────────────────────────────
    category?:  string;
    brand?:     string;
    ageRange?:  string;
    rating?:    number;
    reviews?:   number;
    stock?:     number;
}
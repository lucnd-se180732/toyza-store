export type Status = 'ACTIVE' | 'INACTIVE';

export interface ToyRequestDto {
    name: string;
    description: string;
    price: number;
    sku: string;
    status: Status;
    categoryId: string;
    parentToyId?: string | null;
}

export interface ToyResponseDto {
    id: string;
    name: string;
    description: string;
    price: number;
    sku: string;
    status: Status;
    categoryId: string;
    parentToyId?: string | null;
    childToys?: ToyResponseDto[];
}

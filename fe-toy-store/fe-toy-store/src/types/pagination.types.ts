/**
 * Pagination Types
 * Sync với Spring Boot Page<T>
 */

export interface PageResponse<T> {
    content:          T[];
    totalElements:    number;
    totalPages:       number;
    number:           number;
    size:             number;
    first:            boolean;
    last:             boolean;
    empty:            boolean;
    numberOfElements: number;
}

export interface PageRequest {
    page?:      number;
    size?:      number;
    sortBy?:    string;
    direction?: 'ASC' | 'DESC';
}
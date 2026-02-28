/**
 * Product Types
 * Type definitions for product-related data
 */

export interface Product {
    id:            string;
    name:          string;
    price:         number;
    originalPrice?: number;
    discount?:     number;
    image:         string;
    category?:     string;
    brand?:        string;
    ageRange?:     string;
    description?:  string;
    rating?:       number;
    reviews?:      number;
    stock?:        number;
    sku?:          string;
    badge?: {
        text:    string;
        variant: 'sale' | 'new' | 'hot' | 'bestseller';
    };
}
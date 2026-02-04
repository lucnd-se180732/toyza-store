import {
    createContext,
    useContext,
    useEffect,
    useState,
    useCallback,
    type ReactNode,
} from 'react';
import ToyService from '@/services/toy.service';
import type {ToyResponseDto} from '@/types/toy.types';

interface ProductContextState {
    // List products
    products: ToyResponseDto[];
    loading: boolean;
    error: string | null;
    page: number;
    size: number;
    sortBy: string;
    direction: 'ASC' | 'DESC';
    totalPages: number;
    totalElements: number;

    // Single product
    selectedProduct: ToyResponseDto | null;
    loadingProduct: boolean;
    productError: string | null;

    // Filters
    categoryId: string | null;

    // Actions
    setPage: (page: number) => void;
    setSortBy: (sortBy: string) => void;
    setDirection: (direction: 'ASC' | 'DESC') => void;
    setCategoryId: (categoryId: string | null) => void;
    getProductById: (id: string) => Promise<ToyResponseDto | null>;
    clearSelectedProduct: () => void;
    reload: () => void;
}

const ProductContext = createContext<ProductContextState | undefined>(undefined);

export const ProductProvider = ({ children }: { children: ReactNode }) => {
    // List states
    const [products, setProducts] = useState<ToyResponseDto[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);
    const [page, setPage] = useState(0);
    const [size] = useState(12);
    const [sortBy, setSortBy] = useState('name');
    const [direction, setDirection] = useState<'ASC' | 'DESC'>('ASC');
    const [totalPages, setTotalPages] = useState(0);
    const [totalElements, setTotalElements] = useState(0);
    const [categoryId, setCategoryId] = useState<string | null>(null);
    const [reloadKey, setReloadKey] = useState(0);

    // Single product states
    const [selectedProduct, setSelectedProduct] = useState<ToyResponseDto | null>(null);
    const [loadingProduct, setLoadingProduct] = useState(false);
    const [productError, setProductError] = useState<string | null>(null);

    // Fetch list
    useEffect(() => {
        let isMounted = true;

        const fetchProducts = async () => {
            try {
                setLoading(true);
                setError(null);
                const res = await ToyService.getAll({
                    page,
                    size,
                    sortBy,
                    direction,
                    categoryId,
                });

                if (isMounted) {
                    setProducts(res.content);
                    setTotalPages(res.totalPages);
                    setTotalElements(res.totalElements);
                }
            } catch (err: any) {
                if (isMounted) {
                    setError(err.message || 'Failed to load products');
                }
            } finally {
                if (isMounted) {
                    setLoading(false);
                }
            }
        };

        fetchProducts();

        return () => {
            isMounted = false;
        };
    }, [page, size, sortBy, direction, categoryId, reloadKey]);

    // Get product by ID - wrapped with useCallback to prevent infinite loop
    const getProductById = useCallback(async (id: string): Promise<ToyResponseDto | null> => {
        try {
            setLoadingProduct(true);
            setProductError(null);

            const product = await ToyService.getById(id);
            setSelectedProduct(product);
            return product;
        } catch (err: any) {
            setProductError(err.message || 'Failed to load product');
            return null;
        } finally {
            setLoadingProduct(false);
        }
    }, []); // No dependencies - function is stable

    const clearSelectedProduct = useCallback(() => {
        setSelectedProduct(null);
        setProductError(null);
    }, []);

    const reload = useCallback(() => setReloadKey((k) => k + 1), []);

    return (
        <ProductContext.Provider
            value={{
                products,
                loading,
                error,
                page,
                size,
                sortBy,
                direction,
                totalPages,
                totalElements,
                categoryId,
                selectedProduct,
                loadingProduct,
                productError,
                setPage,
                setSortBy,
                setDirection,
                setCategoryId,
                getProductById,
                clearSelectedProduct,
                reload,
            }}
        >
            {children}
        </ProductContext.Provider>
    );
};

export const useProducts = () => {
    const context = useContext(ProductContext);
    if (!context) {
        throw new Error('useProducts must be used within ProductProvider');
    }
    return context;
};
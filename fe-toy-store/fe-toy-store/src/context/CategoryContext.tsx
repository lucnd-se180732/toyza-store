// contexts/CategoryContext.tsx
import {
    createContext,
    useContext,
    useEffect,
    useState,
    type ReactNode,
} from 'react';
import CategoryService from '@/services/category.service';
import type {CategoryResponseDto} from '@/types/category.types';

interface CategoryContextState {
    categories: CategoryResponseDto[];
    loading: boolean;
    error: string | null;
    selectedCategory: CategoryResponseDto | null;
    getCategoryById: (id: string) => Promise<CategoryResponseDto | null>;
    reload: () => void;
}

const CategoryContext = createContext<CategoryContextState | undefined>(undefined);

export const CategoryProvider = ({ children }: { children: ReactNode }) => {
    const [categories, setCategories] = useState<CategoryResponseDto[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);
    const [selectedCategory, setSelectedCategory] = useState<CategoryResponseDto | null>(null);

    useEffect(() => {
        const fetchCategories = async () => {
            try {
                setLoading(true);
                setError(null);
                const data = await CategoryService.getAll();
                setCategories(data);
            } catch (err: any) {
                setError(err.message || 'Failed to load categories');
            } finally {
                setLoading(false);
            }
        };

        fetchCategories();
    }, []);

    const getCategoryById = async (id: string): Promise<CategoryResponseDto | null> => {
        try {
            const category = await CategoryService.getById(id);
            setSelectedCategory(category);
            return category;
        } catch (err: any) {
            return null;
        }
    };

    const reload = async () => {
        const data = await CategoryService.getAll();
        setCategories(data);
    };

    return (
        <CategoryContext.Provider
            value={{
                categories,
                loading,
                error,
                selectedCategory,
                getCategoryById,
                reload,
            }}
        >
            {children}
        </CategoryContext.Provider>
    );
};

export const useCategories = () => {
    const context = useContext(CategoryContext);
    if (!context) {
        throw new Error('useCategories must be used within CategoryProvider');
    }
    return context;
};
import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useProducts } from '@/context/ProductContext';
import { useCategories } from '@/context/CategoryContext';
import ProductGrid from '@/components/product/ProductGrid';
import Pagination from '@/components/pagi/Pagination';
import { ROUTES } from '@/utils/constants';

const ProductsPage: React.FC = () => {
    const navigate = useNavigate();
    const {
        products,
        loading,
        error,
        page,
        totalPages,
        totalElements,
        sortBy,
        direction,
        setPage,
        setSortBy,
        setDirection,
    } = useProducts();

    const { categories } = useCategories();

    const handleSelectProduct = (id: string) => {
        navigate(`${ROUTES.PRODUCTS}/${id}`);
    };

    const handleSortChange = (newSortBy: string) => {
        if (sortBy === newSortBy) {
            setDirection(direction === 'ASC' ? 'DESC' : 'ASC');
        } else {
            setSortBy(newSortBy);
            setDirection('ASC');
        }
    };

    const handleDirectionToggle = () => {
        setDirection(direction === 'ASC' ? 'DESC' : 'ASC');
    };

    const handleCategoryChange = (categoryId: string) => {
        // TODO: Implement category filter
        console.log('Selected category:', categoryId);
    };

    if (loading) {
        return (
            <div className="flex items-center justify-center min-h-screen">
                <div className="text-xl">Loading products...</div>
            </div>
        );
    }

    if (error) {
        return (
            <div className="flex items-center justify-center min-h-screen">
                <div className="text-xl text-red-500">Error: {error}</div>
            </div>
        );
    }

    return (
        <div className="container mx-auto p-8">
            <div className="mb-8">
                <h1 className="text-3xl font-bold mb-2">Products</h1>
                <p className="text-gray-600">
                    Showing {products.length} of {totalElements} products
                </p>
            </div>

            <div className="flex flex-wrap gap-4 mb-6 items-center justify-between">
                <div className="flex gap-4 items-center">
                    <label className="font-semibold">Sort by:</label>
                    <select
                        value={sortBy}
                        onChange={(e) => handleSortChange(e.target.value)}
                        className="px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
                    >
                        <option value="name">Name</option>
                        <option value="price">Price</option>
                        <option value="createdAt">Newest</option>
                    </select>

                    <button
                        onClick={handleDirectionToggle}
                        className="px-4 py-2 border rounded-lg hover:bg-gray-100 transition"
                        title={direction === 'ASC' ? 'Ascending' : 'Descending'}
                    >
                        {direction === 'ASC' ? '↑ Asc' : '↓ Desc'}
                    </button>
                </div>

                {categories && categories.length > 0 && (
                    <div className="flex gap-4 items-center">
                        <label className="font-semibold">Category:</label>
                        <select
                            onChange={(e) => handleCategoryChange(e.target.value)}
                            className="px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
                        >
                            <option value="">All Categories</option>
                            {categories.map((cat) => (
                                <option key={cat.id} value={cat.id}>
                                    {cat.name}
                                </option>
                            ))}
                        </select>
                    </div>
                )}
            </div>

            {products.length === 0 ? (
                <div className="flex items-center justify-center py-20">
                    <div className="text-center">
                        <h2 className="text-2xl font-semibold mb-2">No products found</h2>
                        <p className="text-gray-600">Try adjusting your filters</p>
                    </div>
                </div>
            ) : (
                <>
                    <ProductGrid
                        products={products}
                        onSelect={handleSelectProduct}
                    />

                    <Pagination
                        currentPage={page}
                        totalPages={totalPages}
                        onPageChange={setPage}
                    />
                </>
            )}
        </div>
    );
};

export default ProductsPage;
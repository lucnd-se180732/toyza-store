import { useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useProducts } from '@/context/ProductContext';
import { useCart } from '@/context/CartContext';
import { useAuth } from '@hooks/useAuth';
import { ROUTES } from '@/utils/constants';

const ProductDetailPage = () => {
    const { id } = useParams<{ id: string }>();
    const navigate = useNavigate();
    const {
        selectedProduct,
        loadingProduct,
        productError,
        getProductById,
    } = useProducts();
    const { addItem } = useCart();
    const { user } = useAuth();

    useEffect(() => {
        if (id) {
            getProductById(id);
        }
    }, [id, getProductById]);

    const handleAddToCart = async () => {
        if (!selectedProduct || !user?.id) return;

        try {
            await addItem(user.id, {
                toyId: selectedProduct.id,
                quantity: 1,
            });
            // Optional: Show success notification
            alert('Product added to cart!');
        } catch (error) {
            console.error('Failed to add to cart:', error);
            alert('Failed to add product to cart');
        }
    };

    const handleGoBack = () => {
        navigate(ROUTES.PRODUCTS);
    };

    if (loadingProduct) {
        return (
            <div className="flex items-center justify-center min-h-screen">
                <div className="text-xl">Loading product...</div>
            </div>
        );
    }

    if (productError) {
        return (
            <div className="flex items-center justify-center min-h-screen">
                <div className="text-center">
                    <div className="text-xl text-red-500 mb-4">Error: {productError}</div>
                    <button
                        onClick={handleGoBack}
                        className="px-4 py-2 bg-blue-500 text-white rounded hover:bg-blue-600"
                    >
                        Back to Products
                    </button>
                </div>
            </div>
        );
    }

    if (!selectedProduct) {
        return (
            <div className="flex items-center justify-center min-h-screen">
                <div className="text-center">
                    <div className="text-xl mb-4">Product not found</div>
                    <button
                        onClick={handleGoBack}
                        className="px-4 py-2 bg-blue-500 text-white rounded hover:bg-blue-600"
                    >
                        Back to Products
                    </button>
                </div>
            </div>
        );
    }

    return (
        <div className="container mx-auto p-8">
            <button
                onClick={handleGoBack}
                className="mb-6 px-4 py-2 border rounded hover:bg-gray-100 transition"
            >
                ← Back to Products
            </button>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
                <div className="bg-gray-100 rounded-lg flex items-center justify-center p-8">
                    <div className="text-6xl">🧸</div>
                </div>

                <div>
                    <h1 className="text-3xl font-bold mb-4">{selectedProduct.name}</h1>

                    <p className="text-gray-600 mb-6 leading-relaxed">
                        {selectedProduct.description}
                    </p>

                    <div className="mb-6">
                        <span className="text-3xl font-bold text-blue-600">
                            {selectedProduct.price.toLocaleString()} ₫
                        </span>
                    </div>

                    <div className="flex gap-4">
                        <button
                            onClick={handleAddToCart}
                            disabled={!user}
                            className="flex-1 px-6 py-3 bg-blue-500 text-white rounded-lg hover:bg-blue-600 transition font-semibold disabled:bg-gray-300 disabled:cursor-not-allowed"
                        >
                            {user ? 'Add to Cart' : 'Login to Add'}
                        </button>
                        <button
                            disabled={!user}
                            className="px-6 py-3 border border-blue-500 text-blue-500 rounded-lg hover:bg-blue-50 transition font-semibold disabled:border-gray-300 disabled:text-gray-300"
                        >
                            Buy Now
                        </button>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default ProductDetailPage;
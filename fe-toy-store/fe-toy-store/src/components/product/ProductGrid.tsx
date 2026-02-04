import type {ToyResponseDto} from '@/types/toy.types';
import ProductCard from './ProductCard';

interface Props {
    products: ToyResponseDto[];
    onSelect: (id: string) => void;
}

const ProductGrid = ({ products, onSelect }: Props) => {
    return (
        <div className="grid grid-cols-4 gap-6">
            {products.map((toy) => (
                <ProductCard key={toy.id} toy={toy} onSelect={onSelect} />
            ))}
        </div>
    );
};

export default ProductGrid;

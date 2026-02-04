import type {ToyResponseDto} from '@/types/toy.types';

interface Props {
    toy: ToyResponseDto;
    onSelect: (id: string) => void;
}

const ProductCard = ({ toy, onSelect }: Props) => {
    return (
        <div
            className="border rounded p-4 cursor-pointer hover:shadow"
            onClick={() => onSelect(toy.id)}
        >
            <h3 className="font-semibold">{toy.name}</h3>
            <p className="text-sm text-gray-500 line-clamp-2">
                {toy.description}
            </p>
            <div className="mt-2 font-bold">
                {toy.price.toLocaleString()} ₫
            </div>
        </div>
    );
};

export default ProductCard;

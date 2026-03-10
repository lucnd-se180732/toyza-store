import { useCartContext } from '../context/CartContext';

export function useCart() {
  const context = useCartContext();
  return context;
}

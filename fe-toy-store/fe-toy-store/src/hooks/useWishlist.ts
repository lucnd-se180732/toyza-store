import { useWishlistContext } from '../context/WishlistContext';

export function useWishlist() {
  const context = useWishlistContext();
  return context;
}

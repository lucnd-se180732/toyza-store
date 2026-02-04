export interface AddToCartRequest{
    toyId:string;
    quantity:number ;
}

export type CartStatus =
    | 'ACTIVE'
    | 'CHECKED_OUT'
    | 'CANCELLED';


export  interface CartResponse{
    id: string;
    status: CartStatus;
    userId: string;
    items: CartItemResponse[];
}

export interface CartItemResponse {
    id: string;
    toyId: string;
    toyName: string;
    quantity: number;
}
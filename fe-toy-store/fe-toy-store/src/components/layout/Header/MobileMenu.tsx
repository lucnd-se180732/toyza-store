import { Link } from "react-router-dom";

interface Props {
    close: () => void;
}

export function MobileMenu({ close }: Props) {
    return (
        <div className="lg:hidden border-t bg-white">
            <div className="container mx-auto px-4 py-4 space-y-3">
                <Link to="/products" onClick={close} className="block">
                    Products
                </Link>
                <Link to="/sale" onClick={close} className="block">
                    Sale
                </Link>
            </div>
        </div>
    );
}

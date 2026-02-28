import { useState, useRef } from "react";
import { Menu, ChevronDown } from "lucide-react";
import { motion, AnimatePresence } from "framer-motion";
import { useClickOutside } from "@/hooks/useClickOutside";
import { useNavigate } from "react-router-dom";

const categories = [
    "LEGO",
    "Educational Toys",
    "Action Figures",
    "Dolls & Playsets",
    "Robots & Tech",
    "Arts & Crafts",
    "Outdoor Toys",
    "Board Games",
];

export function CategoriesDropdown() {
    const [open, setOpen] = useState(false);
    const ref = useRef<HTMLDivElement>(null);
    const navigate = useNavigate();

    useClickOutside(ref, () => setOpen(false));

    return (
        <div className="relative" ref={ref}>
            <button
                onClick={() => setOpen(!open)}
                className="flex items-center gap-2 px-6 py-2.5 bg-toy-red text-white rounded-xl"
            >
                <Menu className="w-5 h-5" />
                All Categories
                <ChevronDown
                    className={`w-4 h-4 transition-transform ${
                        open ? "rotate-180" : ""
                    }`}
                />
            </button>

            <AnimatePresence>
                {open && (
                    <motion.div
                        initial={{ opacity: 0, y: -10 }}
                        animate={{ opacity: 1, y: 0 }}
                        exit={{ opacity: 0, y: -10 }}
                        transition={{ duration: 0.2 }}
                        className="absolute top-full mt-2 w-64 bg-white border rounded-2xl shadow-xl"
                    >
                        {categories.map((c) => (
                            <button
                                key={c}
                                onClick={() => {
                                    navigate(`/products?category=${c}`);
                                    setOpen(false);
                                }}
                                className="block w-full text-left px-4 py-3 hover:bg-toy-red-light"
                            >
                                {c}
                            </button>
                        ))}
                    </motion.div>
                )}
            </AnimatePresence>
        </div>
    );
}

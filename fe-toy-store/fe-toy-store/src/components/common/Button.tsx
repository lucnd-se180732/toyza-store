// src/components/common/Button.tsx
import React from 'react';

interface ButtonProps {
    type?: 'button' | 'submit' | 'reset';
    onClick?: () => void;
    loading?: boolean;
    disabled?: boolean;
    fullWidth?: boolean;
    children: React.ReactNode;
    variant?: 'primary' | 'secondary';
    size?: 'sm' | 'md' | 'lg';
}

export const Button: React.FC<ButtonProps> = ({
                                                  type = 'button',
                                                  onClick,
                                                  loading = false,
                                                  disabled = false,
                                                  fullWidth,
                                                  children,
                                                  variant = 'primary',
                                                  size = 'md',
                                              }) => {
    const sizeClasses = {
        sm: 'py-2 px-4 text-sm',
        md: 'py-3 px-6',
        lg: 'py-4 px-8 text-lg',
    };

    const variantClasses = {
        primary: 'bg-toy-red text-white hover:bg-toy-red-dark shadow-md',
        secondary: 'bg-toy-gray-100 text-toy-gray-700 hover:bg-toy-gray-200',
    };

    return (
        <button
            type={type}
            onClick={onClick}
            disabled={disabled || loading}
            className={`${fullWidth ? 'w-full' : ''} ${sizeClasses[size]} ${
                variantClasses[variant]
            } font-semibold rounded-xl transition-all focus:outline-none focus:ring-2 focus:ring-toy-red disabled:opacity-50 disabled:cursor-not-allowed`}
        >
            {loading ? 'Loading...' : children}
        </button>
    );
};

export default Button;
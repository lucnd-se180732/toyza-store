import React from 'react';

export interface ButtonProps
    extends React.ButtonHTMLAttributes<HTMLButtonElement> {
    variant?: 'primary' | 'secondary' | 'outline' | 'ghost';
    size?: 'sm' | 'md' | 'lg';
    loading?: boolean;
    fullWidth?: boolean;
}

export const Button: React.FC<ButtonProps> = ({
                                                  variant = 'primary',
                                                  size = 'md',
                                                  children,
                                                  fullWidth = false,
                                                  className = '',
                                                  ...props
                                              }) => {
    const baseStyles =
        'inline-flex items-center justify-center gap-2 rounded-xl transition-all duration-200 disabled:opacity-50 disabled:cursor-not-allowed';

    const variantStyles = {
        primary:
            'bg-toy-red hover:bg-toy-red-hover text-white shadow-sm hover:shadow-md active:scale-[0.98]',
        secondary:
            'bg-toy-yellow hover:bg-toy-yellow/90 text-toy-gray-900 shadow-sm hover:shadow-md active:scale-[0.98]',
        outline:
            'border-2 border-toy-red text-toy-red hover:bg-toy-red-light active:scale-[0.98]',
        ghost:
            'text-toy-gray-700 hover:bg-toy-gray-100 active:scale-[0.98]',
    };

    const sizeStyles = {
        sm: 'px-4 py-2 text-sm',
        md: 'px-6 py-3',
        lg: 'px-8 py-4 text-lg',
    };

    const widthStyle = fullWidth ? 'w-full' : '';

    return (
        <button
            className={`${baseStyles} ${variantStyles[variant]} ${sizeStyles[size]} ${widthStyle} ${className}`}
            {...props}
        >
            {children}
        </button>
    );
};

import React from 'react';

type BadgeVariant = 'default' | 'success' | 'warning' | 'danger' | 'info' | 'new' | 'sale';

interface BadgeProps {
  variant?: BadgeVariant;
  children: React.ReactNode;
  className?: string;
}

const variantClasses: Record<BadgeVariant, string> = {
  default: 'bg-gray-100 text-gray-700',
  success: 'bg-green-100 text-green-700',
  warning: 'bg-yellow-100 text-yellow-700',
  danger: 'bg-red-100 text-red-700',
  info: 'bg-blue-100 text-blue-700',
  new: 'bg-emerald-500 text-white',
  sale: 'bg-rose-500 text-white',
};

export const Badge: React.FC<BadgeProps> = ({
  variant = 'default',
  children,
  className = '',
}) => (
  <span
    className={`inline-flex items-center px-2 py-0.5 text-xs font-semibold rounded-full ${variantClasses[variant]} ${className}`}
  >
    {children}
  </span>
);

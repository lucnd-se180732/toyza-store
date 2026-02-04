// src/components/common/Input.tsx
import React from 'react';

interface InputProps {
  label?: string;
  type?: string;
  name?: string;
  value: string;
  onChange: (e: React.ChangeEvent<HTMLInputElement>) => void;
  error?: string;
  placeholder?: string;
  fullWidth?: boolean;
  required?: boolean;
  icon?: React.ReactNode;
}

export const Input: React.FC<InputProps> = ({
                                              label,
                                              type = 'text',
                                              name,
                                              value,
                                              onChange,
                                              error,
                                              placeholder,
                                              fullWidth,
                                              required,
                                              icon,
                                            }) => {
  return (
      <div className={fullWidth ? 'w-full' : ''}>
        {label && (
            <label className="block text-sm font-semibold text-toy-gray-900 mb-2">
              {label}
              {required && <span className="text-toy-red ml-1">*</span>}
            </label>
        )}<div className="relative">
        {icon && (
            <div className="absolute left-4 top-1/2 -translate-y-1/2 text-toy-gray-500">
              {icon}
            </div>
        )}
        <input
            type={type}
            name={name}
            value={value}
            onChange={onChange}
            placeholder={placeholder}
            className={`w-full ${icon ? 'pl-12' : 'pl-4'} pr-4 py-3 border-2 ${
                error ? 'border-red-500' : 'border-toy-gray-300'
            } rounded-xl focus:outline-none focus:ring-2 focus:ring-toy-red focus:border-transparent transition-all`}
            required={required}
        />
      </div>
        {error && <p className="mt-2 text-sm text-red-600">{error}</p>}
      </div>
  );
};

export default Input;
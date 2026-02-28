import React, { useId } from 'react';

export interface InputProps
    extends React.InputHTMLAttributes<HTMLInputElement> {
  label?: string;
  error?: string;
  icon?: React.ReactNode;
  fullWidth?: boolean;

}

export const Input: React.FC<InputProps> = ({
                                              label,
                                              error,
                                              icon,
                                              className = '',
                                              id,
                                              ...props
                                            }) => {
  const generatedId = useId();
  const inputId = id ?? generatedId;
  const errorId = `${inputId}-error`;

  return (
      <div className="w-full">
        {label && (
            <label
                htmlFor={inputId}
                className="block mb-2 text-toy-gray-700"
            >
              {label}
            </label>
        )}

        <div className="relative">
          {icon && (
              <div className="absolute left-4 top-1/2 -translate-y-1/2 text-toy-gray-500 pointer-events-none">
                {icon}
              </div>
          )}

          <input
              id={inputId}
              aria-invalid={!!error}
              aria-describedby={error ? errorId : undefined}
              className={`w-full px-4 py-3 ${
                  icon ? 'pl-12' : ''
              } bg-toy-gray-100 border-2 rounded-xl 
          focus:outline-none focus:border-toy-red focus:bg-white 
          transition-all duration-200 
          ${error ? 'border-toy-red' : 'border-transparent'} 
          ${className}`}
              {...props}
          />
        </div>

        {error && (
            <p id={errorId} className="mt-1 text-sm text-toy-red">
              {error}
            </p>
        )}
      </div>
  );
};

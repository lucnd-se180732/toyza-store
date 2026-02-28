import React from 'react';

interface AuthLayoutProps {
    title: string;
    subtitle: string;
    rightTitle: string;
    children: React.ReactNode;
}

export const AuthLayout: React.FC<AuthLayoutProps> = ({
                                                          title,
                                                          subtitle,
                                                          rightTitle,
                                                          children,
                                                      }) => {
    return (
        <div className="min-h-screen flex font-sans">
            {/* Left Side - Form */}
            <div className="w-full lg:w-1/2 flex items-center justify-center p-8 bg-white">
                <div className="w-full max-w-md bg-white rounded-2xl p-8 shadow-xl">
                    <h2 className="text-3xl font-bold mb-2 text-gray-900">{title}</h2>
                    <p className="text-gray-500 mb-8">{subtitle}</p>
                    {children}
                </div>
            </div>

            {/* Right Side - Gradient */}
            <div className="hidden lg:flex lg:w-1/2 bg-gradient-to-br from-toy-red-light via-toy-yellow-light to-toy-blue-light items-center justify-center">
                <h2 className="text-4xl font-bold text-gray-900 text-center px-10">
                    {rightTitle}
                </h2>
            </div>
        </div>
    );
};

export default AuthLayout;

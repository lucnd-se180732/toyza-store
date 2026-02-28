/**
 * Login Page
 */

import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { Eye, EyeOff } from 'lucide-react';
import { useAuth } from '@hooks/useAuth';
import { ROUTES } from '@utils/constants';
import { Input } from '@components/common/Input';
import { Button } from '@components/common/Button';
import { isValidEmailOrPhone } from '@utils/helpers';
import AuthLayout from "@components/layout/AuthLayout.tsx";

export const Login: React.FC = () => {
  const navigate = useNavigate();
  const { login } = useAuth();

  const [showPassword, setShowPassword] = useState(false);
  const [isLoading, setIsLoading] = useState(false);

  const [formData, setFormData] = useState({
    identifier: '',
    password: '',
  });

  const [errors, setErrors] = useState({
    identifier: '',
    password: '',
    general: '',
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;

    setFormData((prev) => ({ ...prev, [name]: value }));
    setErrors((prev) => ({ ...prev, [name]: '', general: '' }));
  };

  const validate = () => {
    const newErrors = { identifier: '', password: '', general: '' };
    let isValid = true;

    if (!formData.identifier) {
      newErrors.identifier = 'Email or phone is required';
      isValid = false;
    } else if (!isValidEmailOrPhone(formData.identifier)) {
      newErrors.identifier = 'Invalid email or phone format';
      isValid = false;
    }

    if (!formData.password) {
      newErrors.password = 'Password is required';
      isValid = false;
    }

    setErrors(newErrors);
    return isValid;
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!validate()) return;

    try {
      setIsLoading(true);
      await login(formData);
      navigate(ROUTES.DASHBOARD);
    } catch (error: any) {
      setErrors((prev) => ({
        ...prev,
        general:
            error.response?.data?.message ||
            'Login failed. Please try again.',
      }));
    } finally {
      setIsLoading(false);
    }
  };

  return (
      <AuthLayout
          title="Welcome Back!"
          subtitle="Login to continue shopping"
          rightTitle="Join the Fun 🎉"
      >
        <form onSubmit={handleSubmit} className="space-y-5">
          {errors.general && (
              <div className="bg-red-50 border border-red-400 text-red-700 px-4 py-3 rounded-lg text-sm">
                {errors.general}
              </div>
          )}

          <Input
              label="Email or Phone"
              name="identifier"
              type="text"
              placeholder="your@email.com"
              value={formData.identifier}
              onChange={handleChange}
              error={errors.identifier}
              fullWidth
          />

          <div className="relative">
            <Input
                label="Password"
                name="password"
                type={showPassword ? 'text' : 'password'}
                placeholder="••••••••"
                value={formData.password}
                onChange={handleChange}
                error={errors.password}
                fullWidth
            />

            <button
                type="button"
                onClick={() => setShowPassword(!showPassword)}
                className="absolute right-4 top-[46px] text-gray-400 hover:text-gray-600 transition"
            >
              {showPassword ? (
                  <EyeOff className="w-5 h-5" />
              ) : (
                  <Eye className="w-5 h-5" />
              )}
            </button>
          </div>

          <Button type="submit" fullWidth loading={isLoading}>
            Sign In
          </Button>

          <p className="text-sm text-center text-gray-500">
            Don't have an account?{' '}
            <Link to={ROUTES.REGISTER} className="text-toy-red font-semibold">
              Create one
            </Link>
          </p>
        </form>
      </AuthLayout>
  );
};

export default Login;

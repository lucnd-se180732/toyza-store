/**
 * Login Page
 * User authentication page
 */

import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '@hooks/useAuth';
import { ROUTES } from '@utils/constants';
import Input from '@components/common/Input';
import Button from '@components/common/Button';
import { isValidEmailOrPhone } from '@utils/helpers';

export const Login: React.FC = () => {
  const navigate = useNavigate();
  const { login } = useAuth();

  const [formData, setFormData] = useState({
    identifier: '',
    password: '',
  });

  const [errors, setErrors] = useState({
    identifier: '',
    password: '',
    general: '',
  });

  const [isLoading, setIsLoading] = useState(false);

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;

    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));

    setErrors((prev) => ({
      ...prev,
      [name]: '',
      general: '',
    }));
  };

  const validate = (): boolean => {
    const newErrors = {
      identifier: '',
      password: '',
      general: '',
    };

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
    } else if (formData.password.length < 6) {
      newErrors.password = 'Password must be at least 6 characters';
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
      await login(formData); // ✔ { identifier, password }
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
      <div className="min-h-screen flex items-center justify-center bg-gray-50 py-12 px-4">
        <div className="max-w-md w-full space-y-8">
          <div className="text-center">
            <h2 className="text-3xl font-bold text-gray-900">
              Sign in to your account
            </h2>
            <p className="mt-2 text-sm text-gray-600">
              Or{' '}
              <Link
                  to={ROUTES.REGISTER}
                  className="text-blue-600 hover:text-blue-500"
              >
                create a new account
              </Link>
            </p>
          </div>

          <form className="mt-8 space-y-6" onSubmit={handleSubmit}>
            {errors.general && (
                <div className="bg-red-50 border border-red-400 text-red-700 px-4 py-3 rounded">
                  {errors.general}
                </div>
            )}

            <div className="space-y-4">
              <Input
                  label="Email or Phone"
                  type="text"
                  name="identifier"
                  value={formData.identifier}
                  onChange={handleChange}
                  error={errors.identifier}
                  placeholder="Email or phone number"
                  fullWidth
                  required
              />

              <Input
                  label="Password"
                  type="password"
                  name="password"
                  value={formData.password}
                  onChange={handleChange}
                  error={errors.password}
                  placeholder="••••••••"
                  fullWidth
                  required
              />
            </div>

            <Button type="submit" fullWidth loading={isLoading}>
              Sign in
            </Button>
          </form>
        </div>
      </div>
  );
};

export default Login;

import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '@hooks/useAuth';
import { ROUTES } from '@utils/constants';
import RegisterForm from '@components/auth/RegisterForm';
import type {RegisterRequest} from '@/types/auth.types';

export const Register: React.FC = () => {
  const navigate = useNavigate();
  const { register } = useAuth();
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState('');

  const handleRegister = async (credentials: RegisterRequest) => {  // ✅ Use type
    try {
      setIsLoading(true);
      setError('');
      await register(credentials);
      navigate(ROUTES.DASHBOARD);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Registration failed. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  return <RegisterForm onSubmit={handleRegister} loading={isLoading} error={error} />;
};

export default Register;
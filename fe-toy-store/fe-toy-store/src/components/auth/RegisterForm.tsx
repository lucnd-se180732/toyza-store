import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import { Eye, EyeOff, Mail, Lock, User, Phone } from 'lucide-react';
import Input from '@components/common/Input';
import Button from '@components/common/Button';
import { ROUTES } from '@utils/constants';
import type {RegisterFormProps} from '@/types/auth.types';


export const RegisterForm: React.FC<RegisterFormProps> = ({ onSubmit, loading, error }) => {
    const [formData, setFormData] = useState({
        email: '',
        password: '',
        confirmPassword: '',
        firstName: '',
        lastName: '',
        phone: '',
        gender: '',
    });

    const [errors, setErrors] = useState({
        email: '',
        password: '',
        confirmPassword: '',
        firstName: '',
        lastName: '',
        phone: '',
        gender: '',
    });

    const [showPassword, setShowPassword] = useState(false);
    const [showConfirmPassword, setShowConfirmPassword] = useState(false);
    const [agreeTerms, setAgreeTerms] = useState(false);

    const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
        const { name, value } = e.target;
        setFormData((prev) => ({ ...prev, [name]: value }));
        setErrors((prev) => ({ ...prev, [name]: '' }));
    };

    const validate = (): boolean => {
        const newErrors = {
            email: '',
            password: '',
            confirmPassword: '',
            firstName: '',
            lastName: '',
            phone: '',
            gender: '',
        };
        let isValid = true;

        if (!formData.firstName.trim()) {
            newErrors.firstName = 'First name is required';
            isValid = false;
        }

        if (!formData.lastName.trim()) {
            newErrors.lastName = 'Last name is required';
            isValid = false;
        }

        if (!formData.gender) {
            newErrors.gender = 'Gender is required';
            isValid = false;
        }

        if (!formData.email) {
            newErrors.email = 'Email is required';
            isValid = false;
        } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(formData.email)) {
            newErrors.email = 'Invalid email format';
            isValid = false;
        }

        if (!formData.phone) {
            newErrors.phone = 'Phone number is required';
            isValid = false;
        } else if (!/^[0-9+\-\s()]+$/.test(formData.phone)) {
            newErrors.phone = 'Invalid phone format';
            isValid = false;
        }

        if (!formData.password) {
            newErrors.password = 'Password is required';
            isValid = false;
        } else if (formData.password.length < 6) {
            newErrors.password = 'Password must be at least 6 characters';
            isValid = false;
        }

        if (!formData.confirmPassword) {
            newErrors.confirmPassword = 'Please confirm your password';
            isValid = false;
        } else if (formData.password !== formData.confirmPassword) {
            newErrors.confirmPassword = 'Passwords do not match';
            isValid = false;
        }

        setErrors(newErrors);
        return isValid;
    };

    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault();
        if (!validate()) return;
        if (!agreeTerms) {
            alert('Please agree to Terms & Conditions');
            return;
        }

        await onSubmit(formData);
    };

    return (
        <div className="min-h-screen flex">
            {/* Left Side - Form */}
            <div className="w-full lg:w-1/2 flex items-center justify-center p-8 bg-white">
                <div className="w-full max-w-md">
                    {/* Logo */}
                    <div className="flex items-center gap-2 mb-8">
                        <div className="w-12 h-12 bg-toy-red rounded-xl flex items-center justify-center text-3xl">
                            🧸
                        </div>
                        <span className="text-3xl font-bold text-toy-red">ToyKingdom</span>
                    </div>

                    <h2 className="text-3xl font-bold text-toy-gray-900 mb-2">Create Account</h2>
                    <p className="text-toy-gray-600 mb-8">Join our toy kingdom family today!</p>

                    <form className="space-y-5" onSubmit={handleSubmit}>
                        {error && (
                            <div className="bg-red-50 border-l-4 border-red-500 p-4 rounded">
                                <p className="text-red-700">{error}</p>
                            </div>
                        )}

                        {/* Name Fields */}
                        <div className="grid grid-cols-2 gap-4">
                            <Input
                                type="text"
                                label="First Name"
                                name="firstName"
                                placeholder="John"
                                icon={<User className="w-5 h-5" />}
                                value={formData.firstName}
                                onChange={handleChange}
                                error={errors.firstName}
                                required
                            />
                            <Input
                                type="text"
                                label="Last Name"
                                name="lastName"
                                placeholder="Doe"
                                icon={<User className="w-5 h-5" />}
                                value={formData.lastName}
                                onChange={handleChange}
                                error={errors.lastName}
                                required
                            />
                        </div>

                        {/* Email */}
                        <Input
                            type="email"
                            label="Email Address Or Phone"
                            name="email"
                            placeholder="your@email.com"
                            icon={<Mail className="w-5 h-5" />}
                            value={formData.email}
                            onChange={handleChange}
                            error={errors.email}
                            fullWidth
                            required
                        />

                        {/* Phone & Gender */}
                        <div className="grid grid-cols-2 gap-4">
                            <Input
                                type="tel"
                                label="Phone Number"
                                name="phone"
                                placeholder="+1 234 567 890"
                                icon={<Phone className="w-5 h-5" />}
                                value={formData.phone}
                                onChange={handleChange}
                                error={errors.phone}
                                required
                            />

                            <div>
                                <label className="block text-sm font-semibold text-toy-gray-700 mb-2">
                                    Gender <span className="text-toy-red">*</span>
                                </label>
                                <select
                                    name="gender"
                                    value={formData.gender}
                                    onChange={handleChange}
                                    className="w-full px-4 py-3 border-2 border-toy-gray-300 rounded-xl focus:border-toy-red focus:ring-2 focus:ring-toy-red/20 outline-none transition-all"
                                >
                                    <option value="">Select</option>
                                    <option value="MALE">Male</option>
                                    <option value="FEMALE">Female</option>
                                    <option value="OTHER">Other</option>
                                </select>
                                {errors.gender && (
                                    <p className="text-red-500 text-xs mt-1">{errors.gender}</p>
                                )}
                            </div>
                        </div>

                        {/* Password */}
                        <div className="relative">
                            <Input
                                type={showPassword ? 'text' : 'password'}
                                label="Password"
                                name="password"
                                placeholder="Create a password"
                                icon={<Lock className="w-5 h-5" />}
                                value={formData.password}
                                onChange={handleChange}
                                error={errors.password}
                                fullWidth
                                required
                            />
                            <button
                                type="button"
                                onClick={() => setShowPassword(!showPassword)}
                                className="absolute right-4 top-[46px] text-toy-gray-500 hover:text-toy-gray-700"
                            >
                                {showPassword ? <EyeOff className="w-5 h-5" /> : <Eye className="w-5 h-5" />}
                            </button>
                        </div>

                        {/* Confirm Password */}
                        <div className="relative">
                            <Input
                                type={showConfirmPassword ? 'text' : 'password'}
                                label="Confirm Password"
                                name="confirmPassword"
                                placeholder="Confirm your password"
                                icon={<Lock className="w-5 h-5" />}
                                value={formData.confirmPassword}
                                onChange={handleChange}
                                error={errors.confirmPassword}
                                fullWidth
                                required
                            />
                            <button
                                type="button"
                                onClick={() => setShowConfirmPassword(!showConfirmPassword)}
                                className="absolute right-4 top-[46px] text-toy-gray-500 hover:text-toy-gray-700"
                            >
                                {showConfirmPassword ? <EyeOff className="w-5 h-5" /> : <Eye className="w-5 h-5" />}
                            </button>
                        </div>

                        {/* Terms & Conditions */}
                        <label className="flex items-start gap-2 cursor-pointer">
                            <input
                                type="checkbox"
                                className="w-5 h-5 rounded border-toy-gray-300 text-toy-red focus:ring-toy-red mt-0.5"
                                checked={agreeTerms}
                                onChange={(e) => setAgreeTerms(e.target.checked)}
                            />
                            <span className="text-sm text-toy-gray-700">
                I agree to the{' '}
                                <a href="#" className="text-toy-red hover:underline font-semibold">
                  Terms & Conditions
                </a>{' '}
                                and{' '}
                                <a href="#" className="text-toy-red hover:underline font-semibold">
                  Privacy Policy
                </a>
              </span>
                        </label>

                        <Button type="submit" variant="primary" fullWidth loading={loading}>
                            Create Account
                        </Button>

                        <div className="relative my-6">
                            <div className="absolute inset-0 flex items-center">
                                <div className="w-full border-t border-toy-gray-300"></div>
                            </div>
                            <div className="relative flex justify-center text-sm">
                                <span className="px-4 bg-white text-toy-gray-600">Or continue with</span>
                            </div>
                        </div>

                        <button
                            type="button"
                            className="w-full flex items-center justify-center gap-3 px-6 py-3 border-2 border-toy-gray-300 rounded-xl hover:bg-toy-gray-50 transition-colors"
                        >
                            <svg className="w-5 h-5" viewBox="0 0 24 24">
                                <path
                                    fill="#4285F4"
                                    d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z"
                                />
                                <path
                                    fill="#34A853"
                                    d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z"
                                />
                                <path
                                    fill="#FBBC05"
                                    d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z"
                                />
                                <path
                                    fill="#EA4335"
                                    d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z"
                                />
                            </svg><span className="font-semibold text-toy-gray-700">Sign up with Google</span>
                        </button>

                        <p className="text-center text-toy-gray-600 mt-6">
                            Already have an account?{' '}
                            <Link to={ROUTES.LOGIN} className="text-toy-red hover:underline font-semibold">
                                Sign in
                            </Link>
                        </p>
                    </form>
                </div>
            </div>

            {/* Right Side - Illustration */}
            <div className="hidden lg:flex lg:w-1/2 bg-gradient-to-br from-toy-red-light via-toy-yellow-light to-toy-blue-light items-center justify-center p-12">
                <div className="max-w-lg text-center">
                    <div className="mb-8">
                        <img
                            src="https://images.unsplash.com/photo-1759409972704-1ad86e5a62cf?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHx0b3lzJTIwY2hpbGRyZW4lMjBpbGx1c3RyYXRpb258ZW58MXx8fHwxNzY4MDMzMzMyfDA&ixlib=rb-4.1.0&q=80&w=1080"
                            alt="Toys illustration"
                            className="w-full max-w-md mx-auto rounded-3xl shadow-2xl"
                        />
                    </div>
                    <h2 className="text-4xl font-bold text-toy-gray-900 mb-4">Join the Fun! 🎉</h2>
                    <p className="text-xl text-toy-gray-700 leading-relaxed">
                        Discover thousands of amazing toys, get exclusive deals, and track your orders all in one place.
                    </p>

                    {/* Features */}
                    <div className="mt-12 space-y-4 text-left">
                        <div className="flex items-center gap-4 bg-white/50 backdrop-blur-sm rounded-2xl p-4">
                            <div className="w-12 h-12 bg-toy-yellow rounded-xl flex items-center justify-center text-2xl flex-shrink-0">
                                🎁
                            </div>
                            <div>
                                <div className="font-semibold text-toy-gray-900">Exclusive Deals</div>
                                <div className="text-sm text-toy-gray-700">Get special offers for members</div>
                            </div>
                        </div>
                        <div className="flex items-center gap-4 bg-white/50 backdrop-blur-sm rounded-2xl p-4">
                            <div className="w-12 h-12 bg-toy-blue rounded-xl flex items-center justify-center text-2xl flex-shrink-0">
                                📦
                            </div>
                            <div>
                                <div className="font-semibold text-toy-gray-900">Track Orders</div>
                                <div className="text-sm text-toy-gray-700">Monitor your deliveries in real-time</div>
                            </div>
                        </div><div className="flex items-center gap-4 bg-white/50 backdrop-blur-sm rounded-2xl p-4">
                        <div className="w-12 h-12 bg-toy-purple rounded-xl flex items-center justify-center text-2xl flex-shrink-0">
                            ❤️
                        </div>
                        <div>
                            <div className="font-semibold text-toy-gray-900">Save Favorites</div>
                            <div className="text-sm text-toy-gray-700">Create wishlists for your kids</div>
                        </div>
                    </div>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default RegisterForm;
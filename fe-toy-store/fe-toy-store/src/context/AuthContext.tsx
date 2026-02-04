import { createContext, useContext, useEffect, useState } from 'react';
import type { ReactNode } from 'react';
import authService from '@/services/auth.service';
import type { LoginRequest, RegisterRequest, User } from '@/types/auth.types';
import { STORAGE_KEYS } from '@/utils/constants';
import { getUserIdFromToken } from '@/utils/helpers.ts';

interface AuthContextType {
    user: User | null;
    isAuthenticated: boolean;
    isLoading: boolean;
    login: (credentials: LoginRequest) => Promise<void>;
    register: (data: RegisterRequest) => Promise<void>;
    logout: () => Promise<void>;
    refreshUser: () => void;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider = ({ children }: { children: ReactNode }) => {
    const [user, setUser] = useState<User | null>(null);
    const [isLoading, setIsLoading] = useState(true);

    // useEffect(() => {
    //   const token = localStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);
    //   const storedUser = localStorage.getItem(STORAGE_KEYS.USER);
    //
    //   if (!token || !storedUser) {
    //     setIsLoading(false);
    //     return;
    //   }
    //
    //   try {
    //     const parsedUser = JSON.parse(storedUser);
    //     const profileCompleted = authService.getProfileCompleted();
    //
    //     setUser({
    //       ...parsedUser,
    //       profileCompleted,
    //     });
    //   } catch (error) {
    //     console.error('Error parsing stored user:', error);
    //   }
    //
    //   setIsLoading(false);
    // }, []);
    useEffect(() => {
        const token = localStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);
        if (!token) {
            setIsLoading(false);
            return;
        }

        const storedUser = localStorage.getItem(STORAGE_KEYS.USER);
        if (!storedUser) {
            setIsLoading(false);
            return;
        }

        try {
            const parsedUser = JSON.parse(storedUser);
            setUser(parsedUser);
        } catch (e) {
            console.error(e);
        }

        setIsLoading(false);
    }, []);


    const login = async (credentials: LoginRequest) => {
        setIsLoading(true);
        try {
            const response = await authService.login(credentials);

            const userId = getUserIdFromToken();

            const newUser: User = {
                id: userId ?? 'TEMP_USER', // fallback an toàn
                email: credentials.identifier,
                firstName: '',
                lastName: '',
                profileCompleted: response.profileCompleted ?? false,
            };

            setUser(newUser);
            localStorage.setItem(STORAGE_KEYS.USER, JSON.stringify(newUser));
        } catch (error) {
            throw error;
        } finally {
            setIsLoading(false);
        }
    };

    const register = async (data: RegisterRequest) => {
        setIsLoading(true);
        try {
            await authService.register(data);
        } finally {
            setIsLoading(false);
        }
    };

    const logout = async () => {
        setIsLoading(true);
        try {
            await authService.logout();
            setUser(null);
        } finally {
            setIsLoading(false);
        }
    };

    const refreshUser = () => {
        const storedUser = localStorage.getItem(STORAGE_KEYS.USER);
        const profileCompleted = authService.getProfileCompleted();

        if (storedUser) {
            try {
                const parsedUser = JSON.parse(storedUser);
                const updatedUser = {
                    ...parsedUser,
                    profileCompleted,
                };

                setUser(updatedUser);
                localStorage.setItem(STORAGE_KEYS.USER, JSON.stringify(updatedUser));
            } catch (error) {
                console.error('Error refreshing user:', error);
            }
        }
    };

    return (
        <AuthContext.Provider
            value={{
                user,
                isAuthenticated: Boolean(user),
                isLoading,
                login,
                register,
                logout,
                refreshUser,
            }}
        >
            {children}
        </AuthContext.Provider>
    );
};

export const useAuthContext = (): AuthContextType => {
    const ctx = useContext(AuthContext);
    if (!ctx) {
        throw new Error('useAuthContext must be used within AuthProvider');
    }
    return ctx;
};

export default AuthContext;

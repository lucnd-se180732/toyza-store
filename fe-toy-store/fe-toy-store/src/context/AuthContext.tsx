import {
    createContext,
    useContext,
    useEffect,
    useMemo,
    useState,
    type ReactNode,
} from 'react';
import type { LoginRequest, LoginResponse, AuthState } from '../types/auth.type';
import { authService } from '../services/auth.service';
import api from '../services/api.service';

const ACCESS_TOKEN_KEY = 'accessToken';

type AuthContextType = AuthState & {
    login: (payload: LoginRequest) => Promise<LoginResponse>;
    logout: () => Promise<void>;
};

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider = ({ children }: { children: ReactNode }) => {
    const [accessToken, setAccessToken] = useState<string | null>(null);

    /**
     * Restore token on app load
     */
    useEffect(() => {
        const token = localStorage.getItem(ACCESS_TOKEN_KEY);
        if (token) {
            setAccessToken(token);
        }
    }, []);

    const isAuthenticated = Boolean(accessToken);

    const login = async (payload: LoginRequest): Promise<LoginResponse> => {

        localStorage.removeItem(ACCESS_TOKEN_KEY);
        setAccessToken(null);

        const response = await authService.login(payload);

        localStorage.setItem(ACCESS_TOKEN_KEY, response.accessToken);
        setAccessToken(response.accessToken);

        return response;
    };

    const logout = async () => {
        try {
            await api.post('/auth/logout');
        } finally {
            localStorage.removeItem(ACCESS_TOKEN_KEY);
            setAccessToken(null);
        }
    };

    const value = useMemo<AuthContextType>(
        () => ({
            user: null, // BE chưa expose user info
            accessToken,
            isAuthenticated,
            login,
            logout,
        }),
        [accessToken, isAuthenticated],
    );

    return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export const useAuth = (): AuthContextType => {
    const ctx = useContext(AuthContext);
    if (!ctx) {
        throw new Error('useAuth must be used within AuthProvider');
    }
    return ctx;
};

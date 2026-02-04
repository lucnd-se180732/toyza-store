// src/types/auth.type.ts

export type UserRole = 'ADMIN' | 'CUSTOMER' | 'STAFF';

export interface User {
    id: string;
    email: string;
    name: string;
    role: UserRole;
}

export interface LoginRequest {
    identifier: string;
    password: string;
}

export interface LoginResponse {
    accessToken: string;
    expiresAt: number;
    expiresIn: number;
    profileCompleted: boolean;
}

export interface AuthState {
    user: User | null;
    accessToken: string | null;
    isAuthenticated: boolean;
}

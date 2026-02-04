export interface LoginRequest {
    identifier: string;
    password: string;
}

export interface LoginResponse {
    accessToken: string;
    expiresAt: number;
    expiresIn: number;
    profileCompleted?: boolean;
}

export interface RegisterRequest {
    firstName: string;
    lastName: string;
    gender: string;
    email: string;
    phone: string;
    password: string;
    confirmPassword: string;
}

export interface User {
    id: string;
    email: string;
    firstName: string;
    lastName: string;
    phone?: string;
    gender?: string;
    profileCompleted?: boolean;
}
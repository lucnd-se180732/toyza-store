/**
 * Auth Types
 * Type definitions for authentication-related data
 */

// ─── Enums ────────────────────────────────────────────────────────────────────

export type UserRole = 'ADMIN' | 'STAFF' | 'CUSTOMER';

export type Gender = 'MALE' | 'FEMALE' | 'OTHER';

// ─── Request Types ────────────────────────────────────────────────────────────

export interface LoginRequest {
    identifier: string;
    password: string;
}

export interface RegisterRequest {
    firstName:       string;
    lastName:        string;
    gender:          string;
    email:           string;
    phone:           string;
    password:        string;
    confirmPassword: string;
}

export interface UpdateProfileRequest {
    firstName?: string;
    lastName?:  string;
    phone?:     string;
    gender?:    string;
}

// ─── Response Types ───────────────────────────────────────────────────────────

export interface LoginResponse {
    accessToken:       string;
    expiresAt:         number;
    expiresIn:         number;
    profileCompleted?: boolean;
}

export interface RegisterResponse {
    message: string;
    userId?: string;
}

// ─── User Types ───────────────────────────────────────────────────────────────

export interface User {
    id:               string;
    email:            string;
    firstName:        string;
    lastName:         string;
    phone?:           string;
    gender?:          string;
    role?:            UserRole;       // ← thêm mới: ADMIN | STAFF | CUSTOMER
    profileCompleted?: boolean;
    avatarUrl?:       string;         // ← thêm mới: avatar (dùng trong UserMenu)
    createdAt?:       string;         // ← thêm mới: ngày tạo tài khoản
}

// ─── Auth State Type ──────────────────────────────────────────────────────────

export interface AuthState {
    user:            User | null;
    isAuthenticated: boolean;
    isLoading:       boolean;
}
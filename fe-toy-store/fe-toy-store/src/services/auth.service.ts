import api from './api.service';
import type {LoginRequest, LoginResponse} from '../types/auth.type';

const AUTH_BASE_PATH = '/auth';

export const authService = {
    login(payload: LoginRequest): Promise<LoginResponse> {
        return api
            .post<LoginResponse>(`${AUTH_BASE_PATH}/login`, payload)
            .then((res) => res.data);
    },
};
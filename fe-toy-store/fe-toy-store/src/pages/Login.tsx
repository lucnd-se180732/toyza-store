import { useState, type FormEvent } from 'react';
import { useAuth } from '../context/AuthContext';
import type { LoginRequest } from '../types/auth.type';

const Login = () => {
    const { login } = useAuth();

    const [identifier, setIdentifier] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState<string | null>(null);
    const [loading, setLoading] = useState(false);

    const handleSubmit = async (e: FormEvent) => {
        e.preventDefault();
        setError(null);
        setLoading(true);

        const payload: LoginRequest = {
            identifier,
            password,
        };

        try {
            await login(payload);
            // Điều hướng sẽ do routes/guard xử lý
        } catch (err: unknown) {
            // AxiosError được throw từ service/interceptor
            const message =
                (err as any)?.response?.data?.message ||
                'Đăng nhập thất bại';
            setError(message);
        } finally {
            setLoading(false);
        }
    };

    return (
        <div>
            <h1>Đăng nhập</h1>

            <form onSubmit={handleSubmit}>
                <div>
                    <label>Identifier</label>
                    <input
                        type="text"
                        value={identifier}
                        onChange={(e) => setIdentifier(e.target.value)}
                        placeholder="Email hoặc số điện thoại"
                        required
                    />
                </div>

                <div>
                    <label>Mật khẩu</label>
                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                </div>

                {error && <p style={{ color: 'red' }}>{error}</p>}

                <button type="submit" disabled={loading}>
                    {loading ? 'Đang đăng nhập...' : 'Đăng nhập'}
                </button>
            </form>
        </div>
    );
};

export default Login;

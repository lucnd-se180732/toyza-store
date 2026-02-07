import { io, Socket } from 'socket.io-client';
import { SOCKET_URL, STORAGE_KEYS } from '@/utils/constants';

class SocketService {
    private socket: Socket | null = null;

    connect(): Socket {
        if (!this.socket) {
            this.socket = io(SOCKET_URL, {
                transports: ['websocket'],
                autoConnect: false,
                auth: {
                    token: localStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN),
                },
            });
        }

        if (!this.socket.connected) {
            this.socket.connect();
        }

        return this.socket;
    }

    disconnect(): void {
        this.socket?.disconnect();
        this.socket = null;
    }

    emit(event: string, payload?: any): void {
        this.connect().emit(event, payload);
    }

    on(event: string, callback: (data: any) => void): void {
        this.connect().on(event, callback);
    }

    off(event: string, callback?: (data: any) => void): void {
        this.socket?.off(event, callback);
    }
}

export default new SocketService();

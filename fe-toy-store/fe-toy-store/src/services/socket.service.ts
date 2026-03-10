import type { Message } from '../types/chat.types';

type MessageHandler = (message: Message) => void;

class SocketService {
  private socket: WebSocket | null = null;
  private messageHandlers: Map<string, MessageHandler[]> = new Map();
  private reconnectAttempts = 0;
  private maxReconnectAttempts = 5;
  private reconnectDelay = 2000;

  connect(roomId: string, token: string): void {
    const WS_URL = import.meta.env.VITE_WS_URL || 'ws://localhost:8080/ws';
    const url = `${WS_URL}?roomId=${roomId}&token=${token}`;
    this.socket = new WebSocket(url);

    this.socket.onopen = () => {
      console.log('WebSocket connected');
      this.reconnectAttempts = 0;
    };

    this.socket.onmessage = (event) => {
      try {
        const message: Message = JSON.parse(event.data);
        const handlers = this.messageHandlers.get(roomId) || [];
        handlers.forEach((handler) => handler(message));
      } catch (e) {
        console.error('Error parsing message:', e);
      }
    };

    this.socket.onclose = () => {
      console.log('WebSocket disconnected');
      this.tryReconnect(roomId, token);
    };

    this.socket.onerror = (error) => {
      console.error('WebSocket error:', error);
    };
  }

  private tryReconnect(roomId: string, token: string): void {
    if (this.reconnectAttempts < this.maxReconnectAttempts) {
      this.reconnectAttempts++;
      setTimeout(() => {
        this.connect(roomId, token);
      }, this.reconnectDelay * this.reconnectAttempts);
    }
  }

  disconnect(): void {
    if (this.socket) {
      this.socket.close();
      this.socket = null;
    }
  }

  subscribe(roomId: string, handler: MessageHandler): () => void {
    const handlers = this.messageHandlers.get(roomId) || [];
    handlers.push(handler);
    this.messageHandlers.set(roomId, handlers);

    return () => {
      const current = this.messageHandlers.get(roomId) || [];
      this.messageHandlers.set(
        roomId,
        current.filter((h) => h !== handler)
      );
    };
  }

  sendMessage(content: string, type: 'TEXT' | 'IMAGE' = 'TEXT'): void {
    if (this.socket && this.socket.readyState === WebSocket.OPEN) {
      this.socket.send(JSON.stringify({ content, type }));
    }
  }

  isConnected(): boolean {
    return this.socket?.readyState === WebSocket.OPEN;
  }
}

export const socketService = new SocketService();

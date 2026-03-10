import apiClient from './api.client';
import type { Message, ChatRoom } from '../types/chat.types';

export const messageService = {
  getChatRooms: () =>
    apiClient.get<ChatRoom[]>('/chat/rooms'),

  getChatRoom: (roomId: string) =>
    apiClient.get<ChatRoom>(`/chat/rooms/${roomId}`),

  getMessages: (roomId: string) =>
    apiClient.get<Message[]>(`/chat/rooms/${roomId}/messages`),

  sendMessage: (roomId: string, content: string, type: 'TEXT' | 'IMAGE' = 'TEXT') =>
    apiClient.post<Message>(`/chat/rooms/${roomId}/messages`, { content, type }),

  markAsRead: (roomId: string) =>
    apiClient.put<void>(`/chat/rooms/${roomId}/read`),

  createRoom: () =>
    apiClient.post<ChatRoom>('/chat/rooms'),
};

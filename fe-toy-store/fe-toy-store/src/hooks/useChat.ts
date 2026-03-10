import { useState, useEffect, useCallback, useRef } from 'react';
import type { Message, ChatRoom } from '../types/chat.types';
import { messageService } from '../services/message.service';
import { socketService } from '../services/socket.service';
import { useAuth } from './useAuth';

export function useChat() {
  const [rooms, setRooms] = useState<ChatRoom[]>([]);
  const [currentRoom, setCurrentRoom] = useState<ChatRoom | null>(null);
  const [messages, setMessages] = useState<Message[]>([]);
  const [isConnected, setIsConnected] = useState(false);
  const [isLoading, setIsLoading] = useState(false);
  const { token, isAuthenticated } = useAuth();
  const unsubscribeRef = useRef<(() => void) | null>(null);

  const fetchRooms = useCallback(async () => {
    if (!isAuthenticated) return;
    try {
      const res = await messageService.getChatRooms();
      setRooms(res.data);
    } catch {
      console.error('Failed to fetch chat rooms');
    }
  }, [isAuthenticated]);

  const joinRoom = useCallback(
    async (roomId: string) => {
      try {
        setIsLoading(true);
        const [roomRes, msgRes] = await Promise.all([
          messageService.getChatRoom(roomId),
          messageService.getMessages(roomId),
        ]);
        setCurrentRoom(roomRes.data);
        setMessages(msgRes.data);

        // Connect WebSocket
        if (token) {
          socketService.connect(roomId, token);
          setIsConnected(true);

          if (unsubscribeRef.current) unsubscribeRef.current();
          unsubscribeRef.current = socketService.subscribe(roomId, (msg) => {
            setMessages((prev) => [...prev, msg]);
          });
        }
      } catch {
        console.error('Failed to join room');
      } finally {
        setIsLoading(false);
      }
    },
    [token]
  );

  const sendMessage = useCallback(
    async (content: string) => {
      if (!currentRoom || !content.trim()) return;
      try {
        const res = await messageService.sendMessage(currentRoom.id, content);
        setMessages((prev) => [...prev, res.data]);
      } catch {
        console.error('Failed to send message');
      }
    },
    [currentRoom]
  );

  const createRoom = useCallback(async () => {
    try {
      const res = await messageService.createRoom();
      setCurrentRoom(res.data);
      return res.data;
    } catch {
      console.error('Failed to create room');
      return null;
    }
  }, []);

  const leaveRoom = useCallback(() => {
    if (unsubscribeRef.current) {
      unsubscribeRef.current();
      unsubscribeRef.current = null;
    }
    socketService.disconnect();
    setCurrentRoom(null);
    setMessages([]);
    setIsConnected(false);
  }, []);

  useEffect(() => {
    return () => {
      if (unsubscribeRef.current) unsubscribeRef.current();
      socketService.disconnect();
    };
  }, []);

  return {
    rooms,
    currentRoom,
    messages,
    isConnected,
    isLoading,
    fetchRooms,
    joinRoom,
    sendMessage,
    createRoom,
    leaveRoom,
  };
}

import { createContext, useEffect, useRef, useState } from 'react';
import type { MessageResponse } from '../types/chat.types';
import socketService from '@services/socket.service';

interface SendPayload {
    content: string;
    attachmentUrls?: string[];
}

interface ChatContextValue {
    messages: MessageResponse[];
    sendMessage: (payload: SendPayload) => void;
}

export const ChatContext =
    createContext<ChatContextValue | undefined>(undefined);

export const ChatProvider = ({ children }: { children: React.ReactNode }) => {
    // TODO: sau này lấy từ backend / auth
    const conversationId = '11111111-1111-1111-1111-111111111111';
    const customerId = '22222222-2222-2222-2222-222222222222';

    const [messages, setMessages] = useState<MessageResponse[]>([]);

    // 👉 Chống double connect do React StrictMode
    const connectedRef = useRef(false);

    useEffect(() => {
        if (connectedRef.current) return;
        connectedRef.current = true;

        // 🔌 connect socket
        socketService.connect();

        // ✅ khi socket connect xong
        socketService.on('connect', () => {
            console.log('✅ socket connected');

            socketService.emit('conversation:join', {
                conversationId,
            });
        });

        // 📥 nhận message realtime
        socketService.on('message:receive', (msg: MessageResponse) => {
            setMessages(prev => [...prev, msg]);
        });

        return () => {
            socketService.emit('conversation:leave', { conversationId });
            socketService.off('message:receive');
            socketService.disconnect();
            connectedRef.current = false;
        };
    }, [conversationId]);

    // 📤 gửi message
    const sendMessage = ({ content, attachmentUrls }: SendPayload) => {
        socketService.emit('message:send', {
            conversationId,
            senderId: customerId,
            senderType: 'CUSTOMER',
            content,
            attachmentUrls,
        });
    };

    return (
        <ChatContext.Provider value={{ messages, sendMessage }}>
            {children}
        </ChatContext.Provider>
    );
};

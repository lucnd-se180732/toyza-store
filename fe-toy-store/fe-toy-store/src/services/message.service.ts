import apiService from './api.service';
import { API_ENDPOINTS } from '@/utils/constants';

export type SenderType = 'CUSTOMER' | 'STAFF';

export interface SendMessageRequest {
    conversationId: string;
    senderId: string;
    senderType: SenderType;
    content?: string;
    attachmentUrls?: string[];
}

export interface MessageResponse {
    id: string;
    conversationId: string;
    senderType: SenderType;
    senderId: string;
    content?: string;
    attachmentUrls?: string[];
    createdAt: string;
}

class MessageService {
    /**
     * Send message (REST fallback / admin / test)
     */
    async sendMessage(
        payload: SendMessageRequest
    ): Promise<MessageResponse> {
        return apiService.post<MessageResponse>(
            API_ENDPOINTS.MESSAGE.SEND,
            payload
        );
    }

    /**
     * Get message history (REST)
     */
    async getMessages(
        conversationId: string
    ): Promise<MessageResponse[]> {
        return apiService.get<MessageResponse[]>(
            API_ENDPOINTS.MESSAGE.GET_BY_CONVERSATION(conversationId)
        );
    }
}

export default new MessageService();

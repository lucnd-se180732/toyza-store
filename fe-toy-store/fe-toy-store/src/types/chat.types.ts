export type SenderType = 'CUSTOMER' | 'STAFF';

export interface MessageRequest {
    conversationId: string; // UUID
    senderId: string;       // UUID
    senderType: SenderType;
    content: string;
    attachmentUrls?: string[];
}

export interface MessageResponse {
    id: string;             // UUID
    conversationId: string;
    senderType: SenderType;
    senderId: string;
    content: string;
    attachmentUrls?: string[];
    createdAt: string;      // ISO string
}

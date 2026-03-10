export interface Message {
  id: number;
  roomId: string;
  senderId: number;
  senderName: string;
  senderAvatar?: string;
  content: string;
  type: 'TEXT' | 'IMAGE' | 'SYSTEM';
  createdAt: string;
  isRead: boolean;
}

export interface ChatRoom {
  id: string;
  userId: number;
  adminId?: number;
  messages: Message[];
  lastMessage?: Message;
  unreadCount: number;
  createdAt: string;
  updatedAt: string;
}

export interface SendMessageRequest {
  roomId: string;
  content: string;
  type: 'TEXT' | 'IMAGE';
}

export interface ChatState {
  rooms: ChatRoom[];
  currentRoom: ChatRoom | null;
  isConnected: boolean;
  isLoading: boolean;
}

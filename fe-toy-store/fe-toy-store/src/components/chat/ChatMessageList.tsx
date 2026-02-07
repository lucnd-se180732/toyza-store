import ChatMessageItem from './ChatMessageItem';
import type { MessageResponse } from '../../types/chat.types';

const ChatMessageList = ({ messages }: { messages: MessageResponse[] }) => {
    return (
        <div style={{ flex: 1, padding: 12, overflowY: 'auto' }}>
            {messages.map(m => (
                <ChatMessageItem key={m.id} message={m} />
            ))}
        </div>
    );
};

export default ChatMessageList;

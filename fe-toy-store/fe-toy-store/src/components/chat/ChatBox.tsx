import ChatHeader from './ChatHeader';
import ChatMessageList from './ChatMessageList';
import ChatInput from './ChatInput';
import type { MessageResponse } from '../../types/chat.types';

interface Props {
    messages: MessageResponse[];
    onSend: (payload: {
        content: string;
        attachmentUrls?: string[];
    }) => void;
}

const ChatBox = ({ messages, onSend }: Props) => {
    return (
        <div
            style={{
                maxWidth: 400,
                height: '100%',
                border: '1px solid #ddd',
                display: 'flex',
                flexDirection: 'column',
                margin: 16
            }}
        >
            <ChatHeader />
            <ChatMessageList messages={messages} />
            <ChatInput onSend={onSend} />
        </div>
    );
};

export default ChatBox;

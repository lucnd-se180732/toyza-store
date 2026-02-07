import ChatBox from '../components/chat/ChatBox';
import { ChatProvider } from '../context/ChatContext';
import { useChat } from '../hooks/useChat';

const ChatContent = () => {
    const { messages, sendMessage } = useChat();

    return <ChatBox messages={messages} onSend={sendMessage} />;
};

const Chat = () => {
    return (
        <ChatProvider>
            <div style={{ height: '100vh' }}>
                <ChatContent />
            </div>
        </ChatProvider>
    );
};

export default Chat;

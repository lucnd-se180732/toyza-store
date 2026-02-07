import type { MessageResponse } from '@/types/chat.types.ts';

const ChatMessageItem = ({ message }: { message: MessageResponse }) => {
    const isCustomer = message.senderType === 'CUSTOMER';

    return (
        <div
            style={{
                display: 'flex',
                justifyContent: isCustomer ? 'flex-end' : 'flex-start',
                marginBottom: 8
            }}
        >
            <div
                style={{
                    padding: '8px 12px',
                    borderRadius: 12,
                    background: isCustomer ? '#DCF8C6' : '#F1F1F1',
                    maxWidth: '70%'
                }}
            >
                {message.content}
            </div>
        </div>
    );
};

export default ChatMessageItem;

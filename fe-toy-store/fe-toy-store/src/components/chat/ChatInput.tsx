import { useState } from 'react';

interface Props {
    onSend: (payload: {
        content: string;
        attachmentUrls?: string[];
    }) => void;
}

const ChatInput = ({ onSend }: Props) => {
    const [text, setText] = useState('');

    const submit = () => {
        if (!text.trim()) return;

        onSend({
            content: text,
            attachmentUrls: [] // sau này gắn upload
        });

        setText('');
    };

    return (
        <div style={{ display: 'flex', padding: 8, borderTop: '1px solid #eee' }}>
            <input
                value={text}
                onChange={e => setText(e.target.value)}
                placeholder="Nhập tin nhắn..."
                style={{ flex: 1, padding: 8 }}
                onKeyDown={e => e.key === 'Enter' && submit()}
            />
            <button onClick={submit}>Gửi</button>
        </div>
    );
};

export default ChatInput;

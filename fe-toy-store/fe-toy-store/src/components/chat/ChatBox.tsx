import React, { useState, useRef, useEffect } from 'react';
import { MessageCircle, X, Send, Minimize2 } from 'lucide-react';
import { useChat } from '../../hooks/useChat';
import { useAuth } from '../../hooks/useAuth';
import type { Message } from '../../types/chat.types';

export const ChatBox: React.FC = () => {
  const [isOpen, setIsOpen] = useState(false);
  const [isMinimized, setIsMinimized] = useState(false);
  const [input, setInput] = useState('');
  const messagesEndRef = useRef<HTMLDivElement>(null);
  const { isAuthenticated, user } = useAuth();
  const { messages, currentRoom, isLoading, sendMessage, createRoom, joinRoom } = useChat();

  useEffect(() => {
    if (isOpen && !currentRoom && isAuthenticated) {
      initChat();
    }
  }, [isOpen, isAuthenticated]);

  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [messages]);

  const initChat = async () => {
    const room = await createRoom();
    if (room) {
      await joinRoom(room.id);
    }
  };

  const handleSend = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!input.trim()) return;
    await sendMessage(input.trim());
    setInput('');
  };

  const formatTime = (dateString: string) => {
    return new Date(dateString).toLocaleTimeString('vi-VN', {
      hour: '2-digit',
      minute: '2-digit',
    });
  };

  return (
    <div className="fixed bottom-24 right-6 z-50">
      {/* Chat window */}
      {isOpen && (
        <div
          className={`mb-4 w-80 bg-white rounded-2xl shadow-2xl border border-gray-100 flex flex-col transition-all duration-300 ${
            isMinimized ? 'h-14' : 'h-[450px]'
          }`}
        >
          {/* Header */}
          <div className="flex items-center gap-3 p-4 bg-rose-500 text-white rounded-t-2xl">
            <div className="w-8 h-8 bg-white/20 rounded-full flex items-center justify-center">
              <MessageCircle size={16} />
            </div>
            <div className="flex-1 min-w-0">
              <p className="font-semibold text-sm">ToyZa Support</p>
              <p className="text-xs text-rose-100">We typically reply in minutes</p>
            </div>
            <button
              onClick={() => setIsMinimized((v) => !v)}
              className="hover:bg-white/20 rounded-lg p-1 transition-colors"
            >
              <Minimize2 size={14} />
            </button>
            <button
              onClick={() => setIsOpen(false)}
              className="hover:bg-white/20 rounded-lg p-1 transition-colors"
            >
              <X size={14} />
            </button>
          </div>

          {!isMinimized && (
            <>
              {/* Messages */}
              <div className="flex-1 overflow-y-auto p-4 space-y-3">
                {!isAuthenticated ? (
                  <div className="text-center py-8">
                    <p className="text-sm text-gray-500">Please log in to chat with us</p>
                  </div>
                ) : messages.length === 0 ? (
                  <div className="text-center py-4">
                    <p className="text-sm text-gray-500 mb-2">Welcome! 👋</p>
                    <p className="text-xs text-gray-400">How can we help you today?</p>
                  </div>
                ) : (
                  messages.map((msg) => (
                    <MessageBubble
                      key={msg.id}
                      message={msg}
                      isOwn={msg.senderId === user?.id}
                      formatTime={formatTime}
                    />
                  ))
                )}
                <div ref={messagesEndRef} />
              </div>

              {/* Input */}
              <form
                onSubmit={handleSend}
                className="p-3 border-t border-gray-100 flex gap-2"
              >
                <input
                  value={input}
                  onChange={(e) => setInput(e.target.value)}
                  placeholder={isAuthenticated ? 'Type a message...' : 'Login to chat...'}
                  disabled={!isAuthenticated || isLoading}
                  className="flex-1 text-sm px-3 py-2 border border-gray-200 rounded-xl focus:outline-none focus:ring-2 focus:ring-rose-300 disabled:bg-gray-50"
                />
                <button
                  type="submit"
                  disabled={!isAuthenticated || !input.trim()}
                  className="w-9 h-9 bg-rose-500 hover:bg-rose-600 disabled:opacity-50 text-white rounded-xl flex items-center justify-center transition-colors flex-shrink-0"
                >
                  <Send size={14} />
                </button>
              </form>
            </>
          )}
        </div>
      )}

      {/* Toggle button */}
      <button
        onClick={() => {
          setIsOpen((v) => !v);
          setIsMinimized(false);
        }}
        className="w-14 h-14 bg-rose-500 hover:bg-rose-600 text-white rounded-full shadow-lg flex items-center justify-center transition-all duration-300 hover:scale-110"
      >
        {isOpen ? <X size={22} /> : <MessageCircle size={22} />}
      </button>
    </div>
  );
};

interface MessageBubbleProps {
  message: Message;
  isOwn: boolean;
  formatTime: (date: string) => string;
}

const MessageBubble: React.FC<MessageBubbleProps> = ({ message, isOwn, formatTime }) => (
  <div className={`flex ${isOwn ? 'justify-end' : 'justify-start'} gap-2`}>
    {!isOwn && (
      <div className="w-7 h-7 rounded-full bg-rose-100 flex items-center justify-center flex-shrink-0">
        <span className="text-rose-600 text-xs font-bold">S</span>
      </div>
    )}
    <div className={`max-w-[70%] ${isOwn ? 'items-end' : 'items-start'} flex flex-col gap-1`}>
      <div
        className={`px-3 py-2 rounded-2xl text-sm ${
          isOwn
            ? 'bg-rose-500 text-white rounded-br-sm'
            : 'bg-gray-100 text-gray-800 rounded-bl-sm'
        }`}
      >
        {message.content}
      </div>
      <span className="text-xs text-gray-400">{formatTime(message.createdAt)}</span>
    </div>
  </div>
);

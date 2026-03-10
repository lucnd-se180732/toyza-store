import React, { useEffect } from 'react';
import { MessageCircle, Users, Clock } from 'lucide-react';
import { useChat } from '../hooks/useChat';
import { useAuth } from '../hooks/useAuth';
import { Link } from 'react-router-dom';
import { Button } from '../components/common/Button';

const ChatPage: React.FC = () => {
  const { isAuthenticated, user } = useAuth();
  const { rooms, messages, currentRoom, sendMessage, fetchRooms, createRoom, joinRoom } = useChat();
  const [input, setInput] = React.useState('');
  const messagesEndRef = React.useRef<HTMLDivElement>(null);

  useEffect(() => {
    if (isAuthenticated) {
      fetchRooms();
    }
  }, [isAuthenticated, fetchRooms]);

  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [messages]);

  if (!isAuthenticated) {
    return (
      <div className="max-w-7xl mx-auto px-4 py-20 text-center">
        <MessageCircle size={64} className="mx-auto text-gray-200 mb-6" />
        <h2 className="text-2xl font-bold text-gray-900 mb-3">Sign in to Chat</h2>
        <p className="text-gray-500 mb-6">Please log in to chat with our support team.</p>
        <Link to="/login"><Button size="lg">Sign In</Button></Link>
      </div>
    );
  }

  const handleSend = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!input.trim()) return;
    await sendMessage(input.trim());
    setInput('');
  };

  const handleStartChat = async () => {
    if (rooms.length > 0) {
      await joinRoom(rooms[0].id);
    } else {
      const room = await createRoom();
      if (room) await joinRoom(room.id);
    }
  };

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold text-gray-900 mb-6">Live Support Chat</h1>
      <div className="grid grid-cols-1 lg:grid-cols-4 gap-6 h-[600px]">
        {/* Rooms list */}
        <div className="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden">
          <div className="p-4 border-b border-gray-100">
            <h2 className="font-semibold text-gray-900 text-sm">Conversations</h2>
          </div>
          <div className="overflow-y-auto h-[calc(100%-57px)]">
            {rooms.length === 0 ? (
              <div className="p-4 text-center">
                <p className="text-sm text-gray-500 mb-3">No conversations yet</p>
                <Button size="sm" onClick={handleStartChat}>Start Chat</Button>
              </div>
            ) : (
              rooms.map((room) => (
                <button
                  key={room.id}
                  onClick={() => joinRoom(room.id)}
                  className={`w-full p-4 text-left hover:bg-gray-50 transition-colors border-b border-gray-50 ${
                    currentRoom?.id === room.id ? 'bg-rose-50' : ''
                  }`}
                >
                  <div className="flex items-center gap-3">
                    <div className="w-9 h-9 rounded-full bg-rose-100 flex items-center justify-center flex-shrink-0">
                      <Users size={14} className="text-rose-600" />
                    </div>
                    <div className="min-w-0">
                      <p className="text-sm font-medium text-gray-900">Support #{room.id.slice(-6)}</p>
                      <p className="text-xs text-gray-400 line-clamp-1">
                        {room.lastMessage?.content || 'No messages yet'}
                      </p>
                    </div>
                  </div>
                </button>
              ))
            )}
          </div>
        </div>

        {/* Chat window */}
        <div className="lg:col-span-3 bg-white rounded-2xl shadow-sm border border-gray-100 flex flex-col overflow-hidden">
          {currentRoom ? (
            <>
              {/* Chat header */}
              <div className="flex items-center gap-3 p-4 border-b border-gray-100 bg-gray-50">
                <div className="w-9 h-9 rounded-full bg-rose-100 flex items-center justify-center">
                  <Users size={16} className="text-rose-600" />
                </div>
                <div>
                  <p className="font-semibold text-gray-900 text-sm">ToyZa Support Team</p>
                  <p className="text-xs text-green-500 flex items-center gap-1">
                    <span className="w-1.5 h-1.5 bg-green-500 rounded-full inline-block" />
                    Online
                  </p>
                </div>
              </div>

              {/* Messages */}
              <div className="flex-1 overflow-y-auto p-4 space-y-4">
                {messages.length === 0 ? (
                  <div className="text-center py-12">
                    <MessageCircle size={40} className="mx-auto text-gray-200 mb-3" />
                    <p className="text-gray-500 text-sm">Send a message to get started</p>
                  </div>
                ) : (
                  messages.map((msg) => {
                    const isOwn = msg.senderId === user?.id;
                    return (
                      <div key={msg.id} className={`flex ${isOwn ? 'justify-end' : 'justify-start'} gap-3`}>
                        {!isOwn && (
                          <div className="w-8 h-8 rounded-full bg-rose-100 flex items-center justify-center flex-shrink-0 mt-auto">
                            <span className="text-rose-600 font-bold text-xs">S</span>
                          </div>
                        )}
                        <div className={`max-w-[70%] ${isOwn ? 'items-end' : 'items-start'} flex flex-col gap-1`}>
                          <div className={`px-4 py-2.5 rounded-2xl text-sm ${
                            isOwn
                              ? 'bg-rose-500 text-white rounded-br-sm'
                              : 'bg-gray-100 text-gray-800 rounded-bl-sm'
                          }`}>
                            {msg.content}
                          </div>
                          <span className="text-xs text-gray-400 flex items-center gap-1">
                            <Clock size={10} />
                            {new Date(msg.createdAt).toLocaleTimeString('en-US', { hour: '2-digit', minute: '2-digit' })}
                          </span>
                        </div>
                      </div>
                    );
                  })
                )}
                <div ref={messagesEndRef} />
              </div>

              {/* Input */}
              <form onSubmit={handleSend} className="p-4 border-t border-gray-100 flex gap-3">
                <input
                  value={input}
                  onChange={(e) => setInput(e.target.value)}
                  placeholder="Type your message..."
                  className="flex-1 text-sm px-4 py-2.5 border border-gray-200 rounded-xl focus:outline-none focus:ring-2 focus:ring-rose-300"
                />
                <Button type="submit" disabled={!input.trim()}>Send</Button>
              </form>
            </>
          ) : (
            <div className="flex-1 flex flex-col items-center justify-center p-8 text-center">
              <MessageCircle size={64} className="text-gray-200 mb-6" />
              <h3 className="text-lg font-semibold text-gray-900 mb-2">Start a Conversation</h3>
              <p className="text-gray-500 text-sm mb-6 max-w-md">
                Our support team is here to help you with any questions about our products or your orders.
              </p>
              <Button onClick={handleStartChat}>
                Start New Chat
              </Button>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default ChatPage;

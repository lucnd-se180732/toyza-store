import React, { useState } from 'react';
import { X } from 'lucide-react';

interface AnnouncementBarProps {
  message?: string;
}

export const AnnouncementBar: React.FC<AnnouncementBarProps> = ({
  message = '🎉 Free shipping on orders over $50! Use code: TOYZA10 for 10% off your first order',
}) => {
  const [visible, setVisible] = useState(true);

  if (!visible) return null;

  return (
    <div className="bg-rose-500 text-white text-sm py-2 px-4 relative">
      <div className="max-w-7xl mx-auto text-center pr-8">{message}</div>
      <button
        onClick={() => setVisible(false)}
        className="absolute right-4 top-1/2 -translate-y-1/2 hover:opacity-80 transition-opacity"
        aria-label="Close announcement"
      >
        <X size={16} />
      </button>
    </div>
  );
};

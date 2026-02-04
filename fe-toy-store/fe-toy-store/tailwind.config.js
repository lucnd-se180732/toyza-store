/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        'toy-red': '#FF6B6B',
        'toy-red-dark': '#E55555',
        'toy-red-light': '#FFE5E5',
        'toy-yellow': '#FFD93D',
        'toy-yellow-light': '#FFF9E5',
        'toy-blue': '#6BCF7F',
        'toy-blue-light': '#E5F9FF',
        'toy-purple': '#9D84B7',
        'toy-gray-50': '#F9FAFB',
        'toy-gray-100': '#F3F4F6',
        'toy-gray-200': '#E5E7EB',
        'toy-gray-300': '#D1D5DB',
        'toy-gray-500': '#6B7280',
        'toy-gray-600': '#4B5563',
        'toy-gray-700': '#374151',
        'toy-gray-900': '#111827',
      },
    },
  },
  plugins: [],
}
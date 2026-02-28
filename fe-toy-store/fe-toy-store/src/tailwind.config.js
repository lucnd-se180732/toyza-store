/** @type {import('tailwindcss').Config} */
export default {
    content: [
        "./index.html",
        "./src/**/*.{js,ts,jsx,tsx}",
    ],

    theme: {
        container: {
            center: true,
            padding: "1rem",
            screens: {
                sm: "640px",
                md: "768px",
                lg: "1024px",
                xl: "1280px",
                "2xl": "1400px",
            },
        },

        extend: {
            fontFamily: {
                sans: ["Inter", "sans-serif"],
            },

            colors: {
                /* Primary Brand */
                "toy-red": "#FF4C4C",

                /* Gradient Background */
                "toy-red-light": "#FFE5E5",
                "toy-yellow-light": "#FFF6D6",
                "toy-blue-light": "#E6F3FF",

                /* Optional brand palette (production scale) */
                "toy-dark": "#1F2937",
                "toy-gray": "#6B7280",
            },

            borderRadius: {
                "2xl": "1rem",
            },

            boxShadow: {
                card: "0 10px 25px rgba(0, 0, 0, 0.05)",
                soft: "0 4px 20px rgba(0, 0, 0, 0.04)",
            },

            transitionProperty: {
                height: "height",
                spacing: "margin, padding",
            },
        },
    },

    plugins: [],
};

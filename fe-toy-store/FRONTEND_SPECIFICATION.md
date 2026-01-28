# ToyZa Store - Đặc Tả Frontend

## 1. TỔNG QUAN DỰ ÁN

### 1.1. Thông Tin Dự Án
- **Tên dự án**: ToyZa Store Frontend
- **Phiên bản**: 0.0.0
- **Mô tả**: Ứng dụng web frontend cho hệ thống quản lý cửa hàng đồ chơi
- **Ngôn ngữ**: TypeScript
- **Framework**: React 19.2.0

### 1.2. Mục Đích
Xây dựng giao diện người dùng hiện đại, responsive và thân thiện cho hệ thống ToyZa Store, bao gồm:
- Trang web bán hàng cho khách hàng
- Trang quản trị cho admin
- Tích hợp thanh toán đa cổng (MoMo, PayPal, VNPay)
- Quản lý giỏ hàng, đơn hàng, và tài khoản người dùng

---

## 2. KIẾN TRÚC KỸ THUẬT

### 2.1. Tech Stack

#### Core Technologies
- **React**: 19.2.0 - Thư viện UI component
- **TypeScript**: 5.9.3 - Ngôn ngữ lập trình với type safety
- **Vite**: 7.2.4 - Build tool và dev server

#### Development Tools
- **ESLint**: 9.39.1 - Linting và code quality
- **TypeScript ESLint**: 8.46.4 - TypeScript linting rules
- **Vite Plugin React**: 5.1.1 - React Fast Refresh và JSX support

### 2.2. Cấu Trúc Thư Mục

```
fe-toy-store/
├── public/                      # Static assets
├── src/
│   ├── assets/                  # Images, fonts, icons
│   ├── components/              # Reusable components
│   │   ├── common/              # Common UI components
│   │   ├── layout/              # Layout components
│   │   ├── product/             # Product related components
│   │   ├── cart/                # Shopping cart components
│   │   └── admin/               # Admin panel components
│   ├── pages/                   # Page components
│   │   ├── Home/
│   │   ├── Products/
│   │   ├── Cart/
│   │   ├── Checkout/
│   │   ├── Admin/
│   │   └── Auth/
│   ├── services/                # API services
│   │   ├── api.ts              # Axios instance & interceptors
│   │   ├── auth.service.ts
│   │   ├── product.service.ts
│   │   ├── cart.service.ts
│   │   ├── order.service.ts
│   │   └── payment.service.ts
│   ├── hooks/                   # Custom React hooks
│   │   ├── useAuth.ts
│   │   ├── useCart.ts
│   │   └── useDebounce.ts
│   ├── contexts/                # React contexts
│   │   ├── AuthContext.tsx
│   │   └── CartContext.tsx
│   ├── types/                   # TypeScript type definitions
│   │   ├── user.types.ts
│   │   ├── product.types.ts
│   │   ├── cart.types.ts
│   │   └── order.types.ts
│   ├── utils/                   # Utility functions
│   │   ├── formatters.ts
│   │   ├── validators.ts
│   │   └── constants.ts
│   ├── styles/                  # Global styles
│   │   ├── variables.css
│   │   └── globals.css
│   ├── App.tsx                  # Root component
│   ├── main.tsx                 # Entry point
│   └── index.css                # Global CSS
├── index.html                   # HTML template
├── vite.config.ts              # Vite configuration
├── tsconfig.json               # TypeScript configuration
├── tsconfig.app.json           # App-specific TS config
├── tsconfig.node.json          # Node-specific TS config
├── eslint.config.js            # ESLint configuration
└── package.json                # Dependencies
```

### 2.3. Kiến Trúc Component

```
App
├── Router
│   ├── PublicLayout
│   │   ├── Header
│   │   ├── Navigation
│   │   ├── Footer
│   │   └── [Page Content]
│   └── AdminLayout
│       ├── AdminSidebar
│       ├── AdminHeader
│       └── [Admin Content]
```

---

## 3. TÍNH NĂNG CHÍNH

### 3.1. Tính Năng Khách Hàng

#### 3.1.1. Xác Thực & Phân Quyền
- **Đăng nhập/Đăng ký**
  - Email/Password authentication
  - OAuth2 (Google, Facebook)
  - JWT token management
  - Remember me functionality

- **Quản lý tài khoản**
  - Xem và cập nhật thông tin cá nhân
  - Đổi mật khẩu
  - Xem lịch sử đơn hàng

#### 3.1.2. Sản Phẩm
- **Danh sách sản phẩm**
  - Grid/List view
  - Phân trang
  - Lọc theo danh mục, giá, độ tuổi
  - Sắp xếp (giá, tên, mới nhất)
  - Tìm kiếm full-text

- **Chi tiết sản phẩm**
  - Hình ảnh carousel
  - Thông tin chi tiết
  - Đánh giá và nhận xét
  - Sản phẩm liên quan
  - Chọn chi nhánh để xem tồn kho

#### 3.1.3. Giỏ Hàng
- Thêm/xóa/cập nhật số lượng sản phẩm
- Hiển thị tổng giá
- Áp dụng mã khuyến mãi
- Lưu giỏ hàng (cho user đã đăng nhập)
- Mini cart trong header

#### 3.1.4. Đặt Hàng & Thanh Toán
- **Checkout flow**
  - Nhập thông tin giao hàng
  - Chọn chi nhánh
  - Chọn phương thức thanh toán
  - Xem lại đơn hàng

- **Phương thức thanh toán**
  - COD (Cash on Delivery)
  - MoMo
  - PayPal
  - VNPay
  - Credit/Debit Card

- **Theo dõi đơn hàng**
  - Xem trạng thái đơn hàng
  - Lịch sử giao dịch
  - In hóa đơn

#### 3.1.5. Khuyến Mãi & Banner
- Hiển thị banner quảng cáo
- Áp dụng mã giảm giá
- Hiển thị sản phẩm khuyến mãi

### 3.2. Tính Năng Admin

#### 3.2.1. Dashboard
- Thống kê doanh thu
- Đơn hàng mới
- Sản phẩm bán chạy
- Biểu đồ phân tích

#### 3.2.2. Quản Lý Sản Phẩm
- CRUD sản phẩm
- Upload hình ảnh
- Quản lý danh mục
- Quản lý tồn kho theo chi nhánh

#### 3.2.3. Quản Lý Đơn Hàng
- Danh sách đơn hàng
- Cập nhật trạng thái
- Chi tiết đơn hàng
- Export báo cáo

#### 3.2.4. Quản Lý Người Dùng
- Danh sách người dùng
- Phân quyền
- Khóa/mở khóa tài khoản

#### 3.2.5. Quản Lý Khuyến Mãi
- Tạo/sửa/xóa khuyến mãi
- Quản lý mã giảm giá
- Quản lý banner

#### 3.2.6. Quản Lý Chi Nhánh
- CRUD chi nhánh
- Quản lý tồn kho

---

## 4. API INTEGRATION

### 4.1. Base Configuration

```typescript
// services/api.ts
const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Request interceptor
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('accessToken')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

// Response interceptor
apiClient.interceptors.response.use(
  (response) => response,
  async (error) => {
    if (error.response?.status === 401) {
      // Handle token refresh
    }
    return Promise.reject(error)
  }
)
```

### 4.2. API Endpoints

#### Authentication
- `POST /auth/login` - Đăng nhập
- `POST /auth/register` - Đăng ký
- `POST /auth/logout` - Đăng xuất
- `POST /auth/refresh` - Refresh token
- `GET /auth/me` - Lấy thông tin user hiện tại

#### Products
- `GET /products` - Danh sách sản phẩm
- `GET /products/{id}` - Chi tiết sản phẩm
- `GET /categories` - Danh sách danh mục

#### Cart
- `GET /cart` - Lấy giỏ hàng
- `POST /cart/items` - Thêm sản phẩm vào giỏ
- `PUT /cart/items/{id}` - Cập nhật số lượng
- `DELETE /cart/items/{id}` - Xóa sản phẩm

#### Orders
- `POST /orders` - Tạo đơn hàng
- `GET /orders` - Danh sách đơn hàng
- `GET /orders/{id}` - Chi tiết đơn hàng

#### Payment
- `POST /payment/momo/create` - Tạo payment MoMo
- `POST /payment/paypal/create` - Tạo payment PayPal
- `POST /payment/vnpay/create` - Tạo payment VNPay
- `GET /payment/callback` - Payment callback

#### Admin
- `GET /admin/users` - Quản lý users
- `GET /admin/products` - Quản lý products
- `GET /admin/orders` - Quản lý orders
- `GET /admin/promotions` - Quản lý promotions
- `GET /admin/banners` - Quản lý banners

---

## 5. STATE MANAGEMENT

### 5.1. React Context API

```typescript
// contexts/AuthContext.tsx
interface AuthContextType {
  user: User | null
  login: (credentials: LoginCredentials) => Promise<void>
  logout: () => void
  isAuthenticated: boolean
  isLoading: boolean
}

// contexts/CartContext.tsx
interface CartContextType {
  cart: Cart | null
  addItem: (item: CartItem) => Promise<void>
  removeItem: (itemId: string) => Promise<void>
  updateQuantity: (itemId: string, quantity: number) => Promise<void>
  clearCart: () => void
  total: number
}
```

### 5.2. Custom Hooks

```typescript
// hooks/useAuth.ts
export const useAuth = () => {
  const context = useContext(AuthContext)
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider')
  }
  return context
}

// hooks/useCart.ts
export const useCart = () => {
  const context = useContext(CartContext)
  if (!context) {
    throw new Error('useCart must be used within CartProvider')
  }
  return context
}
```

---

## 6. ROUTING

### 6.1. Route Structure

```typescript
import { createBrowserRouter, RouterProvider } from 'react-router-dom'

// App.tsx
const router = createBrowserRouter([
  {
    path: '/',
    element: <PublicLayout />,
    children: [
      { index: true, element: <HomePage /> },
      { path: 'products', element: <ProductsPage /> },
      { path: 'products/:id', element: <ProductDetailPage /> },
      { path: 'cart', element: <CartPage /> },
      { path: 'checkout', element: <CheckoutPage /> },
      { path: 'orders', element: <OrdersPage /> },
      { path: 'orders/:id', element: <OrderDetailPage /> },
      { path: 'profile', element: <ProfilePage /> },
    ],
  },
  {
    path: '/auth',
    element: <AuthLayout />,
    children: [
      { path: 'login', element: <LoginPage /> },
      { path: 'register', element: <RegisterPage /> },
    ],
  },
  {
    path: '/admin',
    element: <AdminLayout />,
    children: [
      { index: true, element: <DashboardPage /> },
      { path: 'products', element: <AdminProductsPage /> },
      { path: 'orders', element: <AdminOrdersPage /> },
      { path: 'users', element: <AdminUsersPage /> },
      { path: 'promotions', element: <AdminPromotionsPage /> },
      { path: 'banners', element: <AdminBannersPage /> },
    ],
  },
])
```

### 6.2. Protected Routes

```typescript
import React from 'react'
import { Navigate } from 'react-router-dom'
import { useAuth } from '@/hooks/useAuth'

// components/ProtectedRoute.tsx
const ProtectedRoute: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const { isAuthenticated, isLoading } = useAuth()
  
  if (isLoading) return <LoadingSpinner />
  if (!isAuthenticated) return <Navigate to="/auth/login" />
  
  return <>{children}</>
}

// Admin route protection
const AdminRoute: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const { user } = useAuth()
  
  if (user?.role !== 'ADMIN') {
    return <Navigate to="/" />
  }
  
  return <>{children}</>
}
```

---

## 7. STYLING & UI/UX

### 7.1. Design System

#### Colors
```css
:root {
  /* Primary Colors */
  --primary: #FF6B35;
  --primary-dark: #E85A2A;
  --primary-light: #FF8A5C;
  
  /* Secondary Colors */
  --secondary: #4ECDC4;
  --secondary-dark: #3DB0A8;
  --secondary-light: #6FD9D1;
  
  /* Neutral Colors */
  --white: #FFFFFF;
  --gray-50: #F9FAFB;
  --gray-100: #F3F4F6;
  --gray-200: #E5E7EB;
  --gray-300: #D1D5DB;
  --gray-500: #6B7280;
  --gray-700: #374151;
  --gray-900: #111827;
  --black: #000000;
  
  /* Status Colors */
  --success: #10B981;
  --warning: #F59E0B;
  --error: #EF4444;
  --info: #3B82F6;
}
```

#### Typography
```css
:root {
  /* Font Families */
  --font-primary: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
  --font-display: 'Poppins', sans-serif;
  
  /* Font Sizes */
  --text-xs: 0.75rem;    /* 12px */
  --text-sm: 0.875rem;   /* 14px */
  --text-base: 1rem;     /* 16px */
  --text-lg: 1.125rem;   /* 18px */
  --text-xl: 1.25rem;    /* 20px */
  --text-2xl: 1.5rem;    /* 24px */
  --text-3xl: 1.875rem;  /* 30px */
  --text-4xl: 2.25rem;   /* 36px */
  
  /* Font Weights */
  --weight-normal: 400;
  --weight-medium: 500;
  --weight-semibold: 600;
  --weight-bold: 700;
}
```

#### Spacing
```css
:root {
  --spacing-1: 0.25rem;   /* 4px */
  --spacing-2: 0.5rem;    /* 8px */
  --spacing-3: 0.75rem;   /* 12px */
  --spacing-4: 1rem;      /* 16px */
  --spacing-5: 1.25rem;   /* 20px */
  --spacing-6: 1.5rem;    /* 24px */
  --spacing-8: 2rem;      /* 32px */
  --spacing-10: 2.5rem;   /* 40px */
  --spacing-12: 3rem;     /* 48px */
  --spacing-16: 4rem;     /* 64px */
}
```

### 7.2. Responsive Design

#### Breakpoints
```css
/* Mobile First Approach */
--screen-sm: 640px;   /* Small devices */
--screen-md: 768px;   /* Medium devices */
--screen-lg: 1024px;  /* Large devices */
--screen-xl: 1280px;  /* Extra large devices */
--screen-2xl: 1536px; /* 2X large devices */
```

#### Container
```css
.container {
  width: 100%;
  margin: 0 auto;
  padding: 0 var(--spacing-4);
}

@media (min-width: 640px) {
  .container { max-width: 640px; }
}
@media (min-width: 768px) {
  .container { max-width: 768px; }
}
@media (min-width: 1024px) {
  .container { max-width: 1024px; }
}
@media (min-width: 1280px) {
  .container { max-width: 1280px; }
}
```

### 7.3. Component Library

Khuyến nghị sử dụng một trong các thư viện sau:
- **Material-UI (MUI)** - Comprehensive, enterprise-ready
- **Ant Design** - Rich set of components, good for admin panels
- **Chakra UI** - Simple, modular, accessible
- **Tailwind CSS + Headless UI** - Utility-first, highly customizable

---

## 8. PERFORMANCE OPTIMIZATION

### 8.1. Code Splitting
```typescript
import { lazy, Suspense } from 'react'

// Lazy load routes
const HomePage = lazy(() => import('./pages/Home'))
const ProductsPage = lazy(() => import('./pages/Products'))
const AdminDashboard = lazy(() => import('./pages/Admin/Dashboard'))

// Suspense wrapper
<Suspense fallback={<LoadingSpinner />}>
  <Routes />
</Suspense>
```

### 8.2. Image Optimization
- Sử dụng WebP format
- Lazy loading images
- Responsive images với srcset
- CDN cho static assets

### 8.3. Caching Strategy
```typescript
// Service Worker for offline support
// Cache API responses
// LocalStorage for cart data (guest users)
```

### 8.4. Bundle Optimization
```typescript
// vite.config.ts
export default defineConfig({
  build: {
    rollupOptions: {
      output: {
        manualChunks: {
          'react-vendor': ['react', 'react-dom'],
          'router': ['react-router-dom'],
          'ui': ['@mui/material', '@mui/icons-material'],
        },
      },
    },
  },
})
```

---

## 9. SECURITY

### 9.1. Authentication Security
- JWT tokens stored in httpOnly cookies (preferred) or localStorage
- Access token + Refresh token strategy
- Auto logout on token expiration
- CSRF protection

### 9.2. Input Validation
```typescript
// Client-side validation
import { z } from 'zod'

const loginSchema = z.object({
  email: z.string().email('Email không hợp lệ'),
  password: z.string().min(8, 'Mật khẩu phải có ít nhất 8 ký tự'),
})
```

### 9.3. XSS Prevention
- Sanitize user inputs
- Use React's built-in XSS protection
- Avoid dangerouslySetInnerHTML

### 9.4. HTTPS
- Enforce HTTPS in production
- Secure cookie flags

---

## 10. TESTING

### 10.1. Unit Testing
```typescript
// Vitest + React Testing Library
import { render, screen, fireEvent } from '@testing-library/react'
import { describe, it, expect } from 'vitest'
import { Button } from './Button'

describe('Button', () => {
  it('renders button with text', () => {
    render(<Button>Click me</Button>)
    expect(screen.getByText('Click me')).toBeInTheDocument()
  })
})
```

### 10.2. Integration Testing
- Test user flows
- API integration tests
- Context providers testing

### 10.3. E2E Testing
- Playwright or Cypress
- Critical user journeys
- Payment flows

---

## 11. DEPLOYMENT

### 11.1. Build Process
```bash
# Development
npm run dev

# Production build
npm run build

# Preview production build
npm run preview
```

### 11.2. Environment Variables
```env
# .env.development
VITE_API_BASE_URL=http://localhost:8080/api
VITE_PAYPAL_CLIENT_ID=xxx
VITE_MOMO_PARTNER_CODE=xxx

# .env.production
VITE_API_BASE_URL=https://api.toyza.com/api
VITE_PAYPAL_CLIENT_ID=xxx
VITE_MOMO_PARTNER_CODE=xxx
```

### 11.3. Hosting Options
- **Vercel** - Recommended for React/Vite
- **Netlify** - Easy deployment with CI/CD
- **AWS S3 + CloudFront** - Scalable, CDN support
- **Azure Static Web Apps** - Integration with Azure services

### 11.4. CI/CD Pipeline
```yaml
# .github/workflows/deploy.yml
name: Deploy Frontend

on:
  push:
    branches: [main]

jobs:
  deploy:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - uses: actions/setup-node@v3
        with:
          node-version: '20'
      - run: npm ci
      - run: npm run build
      - run: npm run test
      - name: Deploy to Vercel
        run: vercel --prod
```

---

## 12. CODING STANDARDS

### 12.1. TypeScript Guidelines
```typescript
// ✅ Good
interface User {
  id: string
  name: string
  email: string
  role: 'ADMIN' | 'USER'
}

// ❌ Bad - using any
const user: any = { ... }
```

### 12.2. Component Guidelines
```typescript
// ✅ Good - Functional component with TypeScript
interface ButtonProps {
  children: React.ReactNode
  onClick: () => void
  variant?: 'primary' | 'secondary'
  disabled?: boolean
}

export const Button: React.FC<ButtonProps> = ({ 
  children, 
  onClick, 
  variant = 'primary',
  disabled = false 
}) => {
  return (
    <button 
      className={`btn btn-${variant}`}
      onClick={onClick}
      disabled={disabled}
    >
      {children}
    </button>
  )
}
```

### 12.3. Naming Conventions
- **Components**: PascalCase (e.g., `ProductCard`, `UserProfile`)
- **Files**: PascalCase for components, camelCase for utilities
- **Variables/Functions**: camelCase (e.g., `getUserData`, `isLoading`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `API_BASE_URL`, `MAX_ITEMS`)
- **Types/Interfaces**: PascalCase (e.g., `User`, `ProductResponse`)

### 12.4. File Organization
```typescript
// Each component should have its own folder
components/
  ProductCard/
    ProductCard.tsx       // Component
    ProductCard.test.tsx  // Tests
    ProductCard.css       // Styles
    index.ts              // Export
```

### 12.5. Import Order
```typescript
// 1. External libraries
import React, { useState, useEffect } from 'react'
import { useNavigate } from 'react-router-dom'

// 2. Internal modules
import { Button } from '@/components/common'
import { useAuth } from '@/hooks/useAuth'

// 3. Types
import type { User } from '@/types/user.types'

// 4. Styles
import './ProductCard.css'
```

---

## 13. ACCESSIBILITY (A11Y)

### 13.1. Requirements
- WCAG 2.1 Level AA compliance
- Keyboard navigation support
- Screen reader compatibility
- ARIA labels and roles

### 13.2. Best Practices
```tsx
// ✅ Good - Accessible button
<button
  aria-label="Add to cart"
  onClick={handleAddToCart}
>
  <ShoppingCartIcon aria-hidden="true" />
  Add to Cart
</button>

// ✅ Good - Accessible form
<form>
  <label htmlFor="email">Email</label>
  <input
    id="email"
    type="email"
    aria-required="true"
    aria-describedby="email-error"
  />
  <span id="email-error" role="alert">
    {errors.email}
  </span>
</form>
```

---

## 14. INTERNATIONALIZATION (i18n)

### 14.1. Setup
```typescript
// i18n.ts
import i18n from 'i18next'
import { initReactI18next } from 'react-i18next'

i18n
  .use(initReactI18next)
  .init({
    resources: {
      vi: { translation: viTranslations },
      en: { translation: enTranslations },
    },
    lng: 'vi',
    fallbackLng: 'vi',
  })
```

### 14.2. Usage
```typescript
import { useTranslation } from 'react-i18next'

const ProductCard = () => {
  const { t } = useTranslation()
  
  return (
    <button>{t('product.addToCart')}</button>
  )
}
```

---

## 15. ERROR HANDLING

### 15.1. Error Boundaries
```typescript
class ErrorBoundary extends React.Component {
  state = { hasError: false }
  
  static getDerivedStateFromError(error) {
    return { hasError: true }
  }
  
  componentDidCatch(error, errorInfo) {
    console.error('Error:', error, errorInfo)
  }
  
  render() {
    if (this.state.hasError) {
      return <ErrorFallback />
    }
    return this.props.children
  }
}
```

### 15.2. API Error Handling
```typescript
try {
  const response = await api.getProducts()
  setProducts(response.data)
} catch (error) {
  if (axios.isAxiosError(error)) {
    if (error.response?.status === 404) {
      toast.error('Không tìm thấy sản phẩm')
    } else {
      toast.error('Đã có lỗi xảy ra')
    }
  }
}
```

---

## 16. MONITORING & ANALYTICS

### 16.1. Error Tracking
- Sentry for error monitoring
- LogRocket for session replay

### 16.2. Analytics
- Google Analytics 4
- Custom event tracking
- Conversion tracking

### 16.3. Performance Monitoring
- Web Vitals
- Lighthouse CI
- Bundle size monitoring

---

## 17. DOCUMENTATION

### 17.1. Code Documentation
```typescript
/**
 * Thêm sản phẩm vào giỏ hàng
 * @param productId - ID của sản phẩm
 * @param quantity - Số lượng sản phẩm
 * @returns Promise<CartItem>
 * @throws {Error} Khi sản phẩm không tồn tại hoặc hết hàng
 */
async function addToCart(productId: string, quantity: number): Promise<CartItem> {
  // Implementation
}
```

### 17.2. Component Documentation
- Storybook for component documentation
- README.md cho mỗi major component

---

## 18. VERSION CONTROL

### 18.1. Git Workflow
- **main**: Production-ready code
- **develop**: Development branch
- **feature/**: Feature branches
- **bugfix/**: Bug fix branches
- **hotfix/**: Production hotfixes

### 18.2. Commit Convention
```
feat: Thêm tính năng thanh toán MoMo
fix: Sửa lỗi hiển thị giỏ hàng
docs: Cập nhật README
style: Format code
refactor: Tái cấu trúc service layer
test: Thêm unit tests cho ProductCard
chore: Cập nhật dependencies
```

---

## 19. DEPENDENCIES MANAGEMENT

### 19.1. Recommended Packages

#### UI & Styling
```json
{
  "dependencies": {
    "@mui/material": "^5.15.0",
    "@mui/icons-material": "^5.15.0",
    "@emotion/react": "^11.11.0",
    "@emotion/styled": "^11.11.0"
  }
}
```

#### Routing
```json
{
  "dependencies": {
    "react-router-dom": "^6.21.0"
  }
}
```

#### State Management (Optional)
```json
{
  "dependencies": {
    "@tanstack/react-query": "^5.17.0",
    "zustand": "^4.4.0"
  }
}
```

#### Form Handling
```json
{
  "dependencies": {
    "react-hook-form": "^7.49.0",
    "zod": "^3.22.0",
    "@hookform/resolvers": "^3.3.0"
  }
}
```

#### HTTP Client
```json
{
  "dependencies": {
    "axios": "^1.6.0"
  }
}
```

#### Utilities
```json
{
  "dependencies": {
    "date-fns": "^3.0.0",
    "lodash": "^4.17.21",
    "clsx": "^2.1.0"
  }
}
```

#### Notifications
```json
{
  "dependencies": {
    "react-toastify": "^10.0.0"
  }
}
```

### 19.2. DevDependencies
```json
{
  "devDependencies": {
    "@testing-library/react": "^14.1.0",
    "@testing-library/jest-dom": "^6.1.0",
    "@testing-library/user-event": "^14.5.0",
    "vitest": "^1.0.0",
    "jsdom": "^23.0.0",
    "prettier": "^3.1.0",
    "@types/lodash": "^4.14.0"
  }
}
```

---

## 20. ROADMAP & FUTURE ENHANCEMENTS

### Phase 1 - Core Features (Current)
- ✅ Project setup
- ⏳ Authentication system
- ⏳ Product catalog
- ⏳ Shopping cart
- ⏳ Checkout & payment

### Phase 2 - Enhanced Features
- Wishlist functionality
- Product reviews and ratings
- Advanced search & filters
- Product recommendations
- Email notifications

### Phase 3 - Advanced Features
- Real-time chat support
- Loyalty program
- Multi-language support
- Mobile app (React Native)
- PWA (Progressive Web App)

### Phase 4 - Optimization
- Performance optimization
- SEO improvements
- Advanced analytics
- A/B testing
- Personalization engine

---

## 21. CONTACT & SUPPORT

### Development Team
- **Project Manager**: [Tên]
- **Lead Developer**: [Tên]
- **Backend Team**: [Tên]
- **Frontend Team**: [Tên]

### Resources
- **Documentation**: `/docs`
- **API Docs**: `http://localhost:8080/swagger-ui.html`
- **Design System**: `/storybook`
- **Issues**: GitHub Issues

---

## APPENDIX

### A. Useful Commands
```bash
# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build

# Run linter
npm run lint

# Run tests
npm run test

# Format code
npm run format
```

### B. Environment Setup
1. Install Node.js 20+
2. Install pnpm/npm
3. Clone repository
4. Install dependencies
5. Copy `.env.example` to `.env`
6. Start development server

### C. Troubleshooting
**Port already in use**
```bash
# Kill process on port 5173
npx kill-port 5173
```

**Module not found**
```bash
# Clear cache and reinstall
rm -rf node_modules package-lock.json
npm install
```

---

**Document Version**: 1.0.0  
**Last Updated**: January 28, 2026  
**Status**: Draft

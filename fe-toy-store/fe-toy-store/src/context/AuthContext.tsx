import React, { createContext, useContext, useEffect, useState } from 'react'
import { apiClient } from '../services/api.client'

interface User {
  id: number
  email: string
  phone: string
  name: string
  role: string
  provider: string
}

interface AuthContextType {
  user: User | null
  token: string | null
  isAuthenticated: boolean
  isLoading: boolean
  login: (username: string, password: string) => Promise<void>
  register: (name: string, email: string, phone: string, password: string) => Promise<void>
  logout: () => void
  setTokenFromOAuth: (token: string) => Promise<void>
}

const AuthContext = createContext<AuthContextType | undefined>(undefined)

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [user, setUser] = useState<User | null>(null)
  const [token, setToken] = useState<string | null>(null)
  const [isLoading, setIsLoading] = useState(true)

  useEffect(() => {
    const storedToken = localStorage.getItem('auth_token')
    if (!storedToken) {
      setIsLoading(false)
      return
    }

    setToken(storedToken)
    apiClient
      .get<User>('/api/auth/profile', {
        headers: { Authorization: `Bearer ${storedToken}` },
      })
      .then((res) => {
        setUser(res.data)
      })
      .catch(() => {
        localStorage.removeItem('auth_token')
        setToken(null)
        setUser(null)
      })
      .finally(() => {
        setIsLoading(false)
      })
  }, [])

  const login = async (username: string, password: string) => {
    const res = await apiClient.post<{ token: string; user: User }>('/api/auth/login', {
      username,
      password,
    })
    const { token: newToken, user: newUser } = res.data
    localStorage.setItem('auth_token', newToken)
    setToken(newToken)
    setUser(newUser)
  }

  const register = async (name: string, email: string, phone: string, password: string) => {
    const res = await apiClient.post<{ token: string; user: User }>('/api/auth/register', {
      name,
      email,
      phone,
      password,
    })
    const { token: newToken, user: newUser } = res.data
    localStorage.setItem('auth_token', newToken)
    setToken(newToken)
    setUser(newUser)
  }

  const logout = () => {
    localStorage.removeItem('auth_token')
    setToken(null)
    setUser(null)
  }

  const setTokenFromOAuth = async (newToken: string) => {
    localStorage.setItem('auth_token', newToken)
    setToken(newToken)
    try {
      const res = await apiClient.get<User>('/api/auth/profile', {
        headers: { Authorization: `Bearer ${newToken}` },
      })
      setUser(res.data)
    } catch {
      localStorage.removeItem('auth_token')
      setToken(null)
      setUser(null)
    }
  }

  return (
    <AuthContext.Provider
      value={{
        user,
        token,
        isAuthenticated: !!user,
        isLoading,
        login,
        register,
        logout,
        setTokenFromOAuth,
      }}
    >
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth(): AuthContextType {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth must be used within AuthProvider')
  return ctx
}

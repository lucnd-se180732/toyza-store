import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function HomePage() {
  const { isAuthenticated, user, logout, isLoading } = useAuth()

  if (isLoading) {
    return <div style={{ textAlign: 'center', marginTop: 80 }}>Loading…</div>
  }

  return (
    <div style={{ maxWidth: 600, margin: '80px auto', padding: 24, textAlign: 'center' }}>
      <h1>Welcome to Toyza Store 🧸</h1>
      {isAuthenticated && user ? (
        <>
          <p>Hello, <strong>{user.name || user.email}</strong>!</p>
          <div style={{ display: 'flex', gap: 12, justifyContent: 'center', marginTop: 16 }}>
            <Link to="/profile">
              <button>My Profile</button>
            </Link>
            <button onClick={logout}>Logout</button>
          </div>
        </>
      ) : (
        <>
          <p>Discover amazing toys for kids of all ages.</p>
          <Link to="/login">
            <button style={{ padding: '10px 24px', fontSize: 16 }}>Login</button>
          </Link>
        </>
      )}
    </div>
  )
}

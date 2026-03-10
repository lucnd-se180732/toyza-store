import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function ProfilePage() {
  const { user, logout } = useAuth()

  if (!user) return null

  return (
    <div style={{ maxWidth: 500, margin: '80px auto', padding: 24 }}>
      <h2>My Profile</h2>
      <table style={{ width: '100%', borderCollapse: 'collapse' }}>
        <tbody>
          {[
            ['Name', user.name],
            ['Email', user.email],
            ['Phone', user.phone],
            ['Role', user.role],
            ['Login method', user.provider],
          ].map(([label, value]) => (
            <tr key={label}>
              <td style={{ padding: '8px 0', fontWeight: 'bold', width: 130 }}>{label}</td>
              <td style={{ padding: '8px 0' }}>{value || '—'}</td>
            </tr>
          ))}
        </tbody>
      </table>
      <div style={{ display: 'flex', gap: 12, marginTop: 24 }}>
        <Link to="/">
          <button>Home</button>
        </Link>
        <button onClick={logout}>Logout</button>
      </div>
    </div>
  )
}

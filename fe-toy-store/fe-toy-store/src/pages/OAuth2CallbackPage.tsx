import { useEffect } from 'react'
import { useNavigate, useSearchParams } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function OAuth2CallbackPage() {
  const { setTokenFromOAuth } = useAuth()
  const navigate = useNavigate()
  const [searchParams] = useSearchParams()

  useEffect(() => {
    const token = searchParams.get('token')
    if (!token) {
      navigate('/login?error=oauth_failed', { replace: true })
      return
    }

    setTokenFromOAuth(token).then(() => {
      navigate('/', { replace: true })
    }).catch(() => {
      navigate('/login?error=oauth_failed', { replace: true })
    })
  // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [])

  return (
    <div style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', height: '100vh' }}>
      <p>Completing sign-in…</p>
    </div>
  )
}

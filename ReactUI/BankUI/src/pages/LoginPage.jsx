import { useState } from 'react'

const API = 'http://localhost:8080/api/v1'

function LoginPage() {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [message, setMessage] = useState(null)
  const [success, setSuccess] = useState(false)
  const [loading, setLoading] = useState(false)

  const handleSubmit = async (e) => {
    e.preventDefault()
    setLoading(true)
    setMessage(null)

    try {
      const res = await fetch(`${API}/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password }),
      })
      const text = await res.text()
      setSuccess(res.ok)
      setMessage(text)
    } catch {
      setSuccess(false)
      setMessage('Could not connect to the server. Make sure the backend is running.')
    } finally {
      setLoading(false)
    }
  }

  return (
    <section className="container page-section">
      <h1>Welcome <span className="highlight">back.</span></h1>
      <p className="lede">Sign in to access your account.</p>

      <form className="contact-form" onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="username">Username</label>
          <input
            id="username"
            type="text"
            placeholder="Enter your username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />
        </div>
        <div className="form-group">
          <label htmlFor="password">Password</label>
          <input
            id="password"
            type="password"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
        </div>

        <button type="submit" className="btn btn-solid" disabled={loading}>
          {loading ? 'Signing in...' : 'Sign in'}
        </button>
      </form>

      {message && (
        <div className={success ? 'services-message' : 'services-error'} style={{ marginTop: '24px', maxWidth: '480px' }}>
          {message}
        </div>
      )}

      <p style={{ marginTop: '24px', fontSize: '14px', color: 'var(--text)' }}>
        Test credentials: <code>user1 / pass1</code> &nbsp;|&nbsp; <code>user2 / pass2</code> &nbsp;|&nbsp; <code>admin / admin123</code>
      </p>
    </section>
  )
}

export default LoginPage

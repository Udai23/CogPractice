import { useState, useEffect } from 'react'
import { useNavigate } from 'react-router-dom'

const API = 'http://localhost:8080/bank'

const authHeaders = () => ({
  'Content-Type': 'application/json',
  'Authorization': `Bearer ${localStorage.getItem('jwt_token') || ''}`,
})

function ServicesPage() {
  const [accounts, setAccounts] = useState([])
  const [error, setError] = useState(null)
  const [action, setAction] = useState(null)
  const [inputValue, setInputValue] = useState('')
  const [message, setMessage] = useState(null)
  const [showAddForm, setShowAddForm] = useState(false)
  const [newAccount, setNewAccount] = useState({ username: '', password: '', initialBalance: '' })
  const navigate = useNavigate()

  const fetchAccounts = async () => {
    try {
      const res = await fetch(`${API}/all`, { headers: authHeaders() })
      if (res.status === 401 || res.status === 403) {
        setError('Access denied. Please log in first.')
        navigate('/login')
        return
      }
      if (!res.ok) throw new Error('Server error')
      const data = await res.json()
      setAccounts(Object.values(data))
      setError(null)
    } catch {
      setError('Could not connect to the backend. Make sure the Spring Boot server is running on port 8080.')
    }
  }

  useEffect(() => { fetchAccounts() }, [])

  const showMessage = (msg) => {
    setMessage(msg)
    setTimeout(() => setMessage(null), 3000)
  }

  const handleDeposit = async (username) => {
    const res = await fetch(`${API}/${username}/deposit`, {
      method: 'POST',
      headers: authHeaders(),
      body: JSON.stringify({ amount: parseFloat(inputValue) }),
    })
    const text = await res.text()
    showMessage(text)
    setAction(null)
    setInputValue('')
    fetchAccounts()
  }

  const handleWithdraw = async (username) => {
    const res = await fetch(`${API}/${username}/withdraw`, {
      method: 'POST',
      headers: authHeaders(),
      body: JSON.stringify({ amount: parseFloat(inputValue) }),
    })
    const text = await res.text()
    showMessage(text)
    setAction(null)
    setInputValue('')
    fetchAccounts()
  }

  const handleUpdate = async (username) => {
    const res = await fetch(`${API}/${username}`, {
      method: 'PUT',
      headers: authHeaders(),
      body: JSON.stringify({ owner: inputValue }),
    })
    const text = await res.text()
    showMessage(text)
    setAction(null)
    setInputValue('')
    fetchAccounts()
  }

  const handleDelete = async (username) => {
    if (!window.confirm(`Delete account for '${username}'?`)) return
    const res = await fetch(`${API}/${username}`, { method: 'DELETE', headers: authHeaders() })
    const text = await res.text()
    showMessage(text)
    fetchAccounts()
  }

  const isActive = (type, username) =>
    action && action.type === type && action.username === username

  const openAction = (type, username) => {
    setAction({ type, username })
    setInputValue('')
  }

  const handleAddAccount = async (e) => {
    e.preventDefault()
    const res = await fetch(`${API}/add`, {
      method: 'POST',
      headers: authHeaders(),
      body: JSON.stringify({
        username: newAccount.username,
        password: newAccount.password,
        initialBalance: newAccount.initialBalance || '0',
      }),
    })
    const text = await res.text()
    showMessage(text)
    setShowAddForm(false)
    setNewAccount({ username: '', password: '', initialBalance: '' })
    fetchAccounts()
  }

  return (
    <section className="container page-section">
      <h1>Services — <span className="highlight">Accounts</span></h1>
      <p className="lede">View and manage all bank accounts.</p>

      {message && (
        <div className="services-message">{message}</div>
      )}

      <div style={{ marginTop: '24px' }}>
        <button className="btn btn-solid" onClick={() => setShowAddForm(!showAddForm)}>
          {showAddForm ? '✕ Cancel' : '+ Add Account'}
        </button>
      </div>

      {showAddForm && (
        <form className="contact-form" onSubmit={handleAddAccount} style={{ marginTop: '24px' }}>
          <div className="form-group">
            <label>Username</label>
            <input
              type="text"
              placeholder="e.g. user3"
              value={newAccount.username}
              onChange={(e) => setNewAccount({ ...newAccount, username: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Password</label>
            <input
              type="password"
              placeholder="Password"
              value={newAccount.password}
              onChange={(e) => setNewAccount({ ...newAccount, password: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Initial Balance ($)</label>
            <input
              type="number"
              placeholder="0.00"
              value={newAccount.initialBalance}
              onChange={(e) => setNewAccount({ ...newAccount, initialBalance: e.target.value })}
            />
          </div>
          <button type="submit" className="btn btn-solid">Create Account</button>
        </form>
      )}

      {error ? (
        <div className="services-error">{error}</div>
      ) : accounts.length === 0 ? (
        <p>No accounts found.</p>
      ) : (
        <div className="table-wrapper">
          <table className="accounts-table">
            <thead>
              <tr>
                <th>Username</th>
                <th>Owner</th>
                <th>Type</th>
                <th>Balance</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {accounts.map((account) => (
                <tr key={account.id}>
                  <td>{account.id}</td>
                  <td>{account.owner}</td>
                  <td>{account.accountType}</td>
                  <td>${account.balance.toFixed(2)}</td>
                  <td className="action-cell">
                    {isActive('deposit', account.id) ? (
                      <span className="inline-action">
                        <input
                          type="number"
                          placeholder="Amount"
                          value={inputValue}
                          onChange={(e) => setInputValue(e.target.value)}
                          className="action-input"
                        />
                        <button className="btn btn-solid btn-sm" onClick={() => handleDeposit(account.id)}>OK</button>
                        <button className="btn btn-ghost btn-sm" onClick={() => setAction(null)}>✕</button>
                      </span>
                    ) : isActive('withdraw', account.id) ? (
                      <span className="inline-action">
                        <input
                          type="number"
                          placeholder="Amount"
                          value={inputValue}
                          onChange={(e) => setInputValue(e.target.value)}
                          className="action-input"
                        />
                        <button className="btn btn-solid btn-sm" onClick={() => handleWithdraw(account.id)}>OK</button>
                        <button className="btn btn-ghost btn-sm" onClick={() => setAction(null)}>✕</button>
                      </span>
                    ) : isActive('update', account.id) ? (
                      <span className="inline-action">
                        <input
                          type="text"
                          placeholder="New owner name"
                          value={inputValue}
                          onChange={(e) => setInputValue(e.target.value)}
                          className="action-input"
                        />
                        <button className="btn btn-solid btn-sm" onClick={() => handleUpdate(account.id)}>OK</button>
                        <button className="btn btn-ghost btn-sm" onClick={() => setAction(null)}>✕</button>
                      </span>
                    ) : (
                      <span className="action-buttons">
                        <button className="btn btn-solid btn-sm" onClick={() => openAction('deposit', account.id)}>Deposit</button>
                        <button className="btn btn-ghost btn-sm" onClick={() => openAction('withdraw', account.id)}>Withdraw</button>
                        <button className="btn btn-ghost btn-sm" onClick={() => openAction('update', account.id)}>Rename</button>
                        <button className="btn btn-danger btn-sm" onClick={() => handleDelete(account.id)}>Delete</button>
                      </span>
                    )}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </section>
  )
}

export default ServicesPage

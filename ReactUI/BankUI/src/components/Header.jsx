import { Link } from 'react-router-dom'
import './Header.css'

function Header() {
  return (
    <header className="site-header">
      <div className="container header-inner">
        <Link className="brand" to="/">
          <span className="brand-blob" aria-hidden="true"></span>
          BankUI
        </Link>

        <nav className="site-nav" aria-label="Primary">
          <Link to="/">Home</Link>
          <Link to="/about">About</Link>
          <Link to="/contact">Contact</Link>
          <Link to="/services">Services</Link>
          <Link to="/login">Login</Link>
        </nav>

        <div className="header-actions">
          <Link className="btn btn-ghost" to="/login">
            Log in
          </Link>
          <Link className="btn btn-solid" to="/services">
            Get started
          </Link>
        </div>
      </div>
    </header>
  )
}

export default Header

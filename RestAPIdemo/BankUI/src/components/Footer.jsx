import './Footer.css'

function Footer() {
  const year = new Date().getFullYear()

  return (
    <footer className="site-footer" id="site-footer">
      <div className="footer-ticks" aria-hidden="true"></div>

      <div className="container footer-inner">
        <div className="footer-brand">
          <a className="brand" href="#hero">
            <span className="brand-blob" aria-hidden="true"></span>
            BankUI
          </a>
          <p>Soft banking for a softer Tuesday.</p>
        </div>

        <div className="footer-col">
          <h3>Product</h3>
          <ul>
            <li>
              <a href="#hero">Accounts</a>
            </li>
            <li>
              <a href="#features">Cards</a>
            </li>
            <li>
              <a href="#features">Savings</a>
            </li>
          </ul>
        </div>

        <div className="footer-col">
          <h3>Company</h3>
          <ul>
            <li>
              <a href="#hero">About</a>
            </li>
            <li>
              <a href="#hero">Careers</a>
            </li>
            <li>
              <a href="#hero">Support</a>
            </li>
          </ul>
        </div>

        <div className="footer-col">
          <h3>Connect</h3>
          <ul className="social-list">
            <li>
              <a href="https://github.com/vitejs/vite" target="_blank" aria-label="GitHub">
                <svg className="button-icon" role="presentation" aria-hidden="true">
                  <use href="/icons.svg#github-icon"></use>
                </svg>
              </a>
            </li>
            <li>
              <a href="https://chat.vite.dev/" target="_blank" aria-label="Discord">
                <svg className="button-icon" role="presentation" aria-hidden="true">
                  <use href="/icons.svg#discord-icon"></use>
                </svg>
              </a>
            </li>
            <li>
              <a href="https://x.com/vite_js" target="_blank" aria-label="X">
                <svg className="button-icon" role="presentation" aria-hidden="true">
                  <use href="/icons.svg#x-icon"></use>
                </svg>
              </a>
            </li>
            <li>
              <a href="https://bsky.app/profile/vite.dev" target="_blank" aria-label="Bluesky">
                <svg className="button-icon" role="presentation" aria-hidden="true">
                  <use href="/icons.svg#bluesky-icon"></use>
                </svg>
              </a>
            </li>
          </ul>
        </div>
      </div>

      <div className="footer-bottom">
        <div className="container footer-bottom-inner">
          <p>&copy; {year} BankUI. All feelings insured.</p>
          <div className="footer-legal">
            <a href="#hero">Privacy</a>
            <a href="#hero">Terms</a>
          </div>
        </div>
      </div>
    </footer>
  )
}

export default Footer

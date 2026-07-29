function AboutPage() {
  return (
    <section className="container page-section">
      <h1>About <span className="highlight">BankUI</span></h1>
      <p className="lede">
        BankUI is a learning project built on top of a Java Spring Boot REST API
        backed by MongoDB Atlas. It demonstrates full-stack development using
        OOP principles on the backend and React on the frontend.
      </p>

      <div className="features" style={{ marginTop: '40px' }}>
        <div className="feature-card">
          <span className="feature-icon">☕</span>
          <h2>Java Backend</h2>
          <p>
            Built with Spring Boot, the backend exposes REST endpoints wrapping
            an OOP bank model — abstract classes, interfaces, and inheritance.
          </p>
        </div>
        <div className="feature-card">
          <span className="feature-icon">🍃</span>
          <h2>MongoDB Atlas</h2>
          <p>
            Account data is persisted in a cloud MongoDB Atlas cluster, replacing
            the original in-memory HashMap with a real database.
          </p>
        </div>
        <div className="feature-card">
          <span className="feature-icon">⚛️</span>
          <h2>React Frontend</h2>
          <p>
            This UI is built with React and React Router, consuming the REST API
            to display and manage bank accounts in real time.
          </p>
        </div>
      </div>
    </section>
  )
}

export default AboutPage

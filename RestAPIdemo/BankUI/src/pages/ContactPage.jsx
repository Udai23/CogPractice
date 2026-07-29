import { useState } from 'react'

function ContactPage() {
  const [submitted, setSubmitted] = useState(false)

  const handleSubmit = (e) => {
    e.preventDefault()
    setSubmitted(true)
  }

  return (
    <section className="container page-section">
      <h1>Contact <span className="highlight">Us</span></h1>
      <p className="lede">Have a question? Send us a message and we'll get back to you.</p>

      {submitted ? (
        <div className="feature-card" style={{ maxWidth: '480px', margin: '40px auto', textAlign: 'center' }}>
          <span className="feature-icon">✅</span>
          <h2>Message sent!</h2>
          <p>Thanks for reaching out. We'll be in touch soon.</p>
        </div>
      ) : (
        <form className="contact-form" onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="name">Name</label>
            <input id="name" type="text" placeholder="Your name" required />
          </div>
          <div className="form-group">
            <label htmlFor="email">Email</label>
            <input id="email" type="email" placeholder="you@example.com" required />
          </div>
          <div className="form-group">
            <label htmlFor="message">Message</label>
            <textarea id="message" rows="5" placeholder="How can we help?" required />
          </div>
          <button type="submit" className="btn btn-solid">Send message</button>
        </form>
      )}
    </section>
  )
}

export default ContactPage

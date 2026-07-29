import heroImg from '../assets/hero.png'

const features = [
  {
    icon: '🌙',
    title: 'Calm by design',
    text: 'No red alerts, no shouty banners — just a soft, quiet way to see where your money stands.',
  },
  {
    icon: '⚡',
    title: 'Instant transfers',
    text: 'Send and receive money in seconds, without the spinning wheel or the surprise fees.',
  },
  {
    icon: '🌱',
    title: 'Save on autopilot',
    text: 'Round up, set goals, and watch soft little savings jars fill up in the background.',
  },
]

function HomePage() {
  return (
    <>
      <section id="hero" className="hero container">
        <span className="blob blob-1" aria-hidden="true"></span>
        <span className="blob blob-2" aria-hidden="true"></span>
        <span className="blob blob-3" aria-hidden="true"></span>

        <span className="eyebrow">✧ soft banking, softer fees</span>
        <h1>
          Banking that feels
          <br />
          like <span className="highlight">a soft landing.</span>
        </h1>
        <p className="lede">
          Move money, save smarter, and breathe easy — all wrapped in an
          interface built for calm, not chaos.
        </p>
        <div className="hero-actions">
          <button type="button" className="btn btn-solid">
            Open an account
          </button>
          <button type="button" className="btn btn-ghost">
            See how it works
          </button>
        </div>

        <img className="hero-card" src={heroImg} width="220" alt="" />
      </section>

      <section id="features" className="features container">
        {features.map((feature) => (
          <div className="feature-card" key={feature.title}>
            <span className="feature-icon">{feature.icon}</span>
            <h2>{feature.title}</h2>
            <p>{feature.text}</p>
          </div>
        ))}
      </section>
    </>
  )
}

export default HomePage

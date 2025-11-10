import Link from 'next/link';

export default function Navbar() {
  return (
    <nav className="navbar navbar-expand-lg navbar-light bg-white border-bottom" role="navigation" aria-label="Main navigation">
      <div className="container">
        <Link className="navbar-brand fw-bold gradient-text" href="/" aria-label="Creator Platform Home">
          Creator Platform
        </Link>
        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#navbarNav"
          aria-controls="navbarNav"
          aria-expanded="false"
          aria-label="Toggle navigation menu"
        >
          <span className="navbar-toggler-icon" aria-hidden="true"></span>
        </button>
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav ms-auto">
            <li className="nav-item">
              <Link className="nav-link" href="/" aria-current="page">
                Home
              </Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link" href="/creators">
                Creators
              </Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link" href="/analytics">
                Analytics
              </Link>
            </li>
          </ul>
        </div>
      </div>
    </nav>
  );
}



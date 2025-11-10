import Link from 'next/link';

export default function Home() {
  return (
    <main>
      {/* Hero Section */}
      <section className="hero-section text-center">
        <div className="container">
          <h1 className="display-3 fw-bold mb-4">
            Content Creator Platform
          </h1>
          <p className="lead mb-5">
            Showcase your portfolio and track your analytics with powerful insights
          </p>
          <div className="d-flex gap-3 justify-content-center">
            <Link href="/creators" className="btn btn-light btn-lg" aria-label="Explore content creators">
              Explore Creators
            </Link>
            <Link href="/analytics" className="btn btn-outline-light btn-lg" aria-label="View analytics dashboard">
              View Analytics
            </Link>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-5">
        <div className="container">
          <div className="row g-4">
            <div className="col-md-4">
              <div className="card card-hover h-100 border-0 shadow-sm">
                <div className="card-body text-center p-4">
                  <div className="mb-3">
                    <svg width="48" height="48" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
                    </svg>
                  </div>
                  <h4 className="gradient-text">Portfolio Showcase</h4>
                  <p className="text-muted">
                    Display your best work with beautiful, optimized galleries
                  </p>
                </div>
              </div>
            </div>
            <div className="col-md-4">
              <div className="card card-hover h-100 border-0 shadow-sm">
                <div className="card-body text-center p-4">
                  <div className="mb-3">
                    <svg width="48" height="48" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-0m0 0V9a2 2 0 012-2h2a2 2 0 012 2v10a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
                    </svg>
                  </div>
                  <h4 className="gradient-text">Real-time Analytics</h4>
                  <p className="text-muted">
                    Track views, likes, and engagement with detailed insights
                  </p>
                </div>
              </div>
            </div>
            <div className="col-md-4">
              <div className="card card-hover h-100 border-0 shadow-sm">
                <div className="card-body text-center p-4">
                  <div className="mb-3">
                    <svg width="48" height="48" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M13 10V3L4 14h7v7l9-11h-7z" />
                    </svg>
                  </div>
                  <h4 className="gradient-text">Fast & Modern</h4>
                  <p className="text-muted">
                    Built with Next.js for optimal performance and SEO
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-5 bg-light">
        <div className="container text-center">
          <h2 className="mb-4">Ready to showcase your work?</h2>
          <p className="lead text-muted mb-4">
            Join thousands of creators sharing their portfolios
          </p>
          <Link href="/creators" className="btn btn-primary btn-lg">
            Get Started
          </Link>
        </div>
      </section>
    </main>
  );
}


import Link from 'next/link';

// Next.js Not Found page
export default function NotFound() {
  return (
    <main className="container py-5 text-center">
      <h1 className="display-1 gradient-text">404</h1>
      <h2 className="mb-4">Page Not Found</h2>
      <p className="text-muted mb-4">
        The page you&#39;re looking for doesn&#39;t exist.
      </p>
      <Link href="/" className="btn btn-primary">
        Go Back Home
      </Link>
    </main>
  );
}



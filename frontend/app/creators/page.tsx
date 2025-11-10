import Link from 'next/link';
import { Creator } from '@/types';
import ErrorAlert from '@/components/ErrorAlert';
import { ApiError } from '@/lib/error-handler';

export const dynamic = 'force-dynamic';

// This page uses Server-Side Rendering (SSR) - Next.js feature
export default async function CreatorsPage() {
  let creators: Creator[] = [];
  let error: ApiError | null = null;

  try {
    const backendUrl = process.env.NEXT_PUBLIC_API_URL || 'http://127.0.0.1:8080';
    const url = `${backendUrl}/api/public/creators`;

    const response = await fetch(url, {
      cache: 'no-store',
      headers: {
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) {
      const fallbackError: ApiError = {
        status: response.status,
        message: `Backend returned ${response.status}`,
      };
      throw fallbackError;
    }

    creators = await response.json();
  } catch (err) {
    const plainError: ApiError = {
      status: 500,
      message: 'Unable to load creators at this time.',
    };

    if (err && typeof err === 'object') {
      const maybeStatus = 'status' in err ? Number((err as ApiError).status) : NaN;
      const maybeMessage = 'message' in err ? String((err as ApiError).message) : undefined;

      plainError.status = Number.isFinite(maybeStatus) ? maybeStatus : plainError.status;
      plainError.message = maybeMessage && maybeMessage.length > 0 ? maybeMessage : plainError.message;
      plainError.errors = (err as ApiError).errors;
    }

    error = plainError;

    if (process.env.NODE_ENV === 'development') {
      console.error('[CreatorsPage] Error:', plainError.message);
    }
  }

  return (
    <main className="container py-5">
      <div className="d-flex justify-content-between align-items-center mb-4">
        <h1 className="gradient-text">Content Creators</h1>
        <Link href="/" className="btn btn-outline-primary">
          ← Back to Home
        </Link>
      </div>

      {error && <ErrorAlert error={error} />}

      {!error && creators.length === 0 ? (
        <div className="text-center py-5">
          <p className="text-muted">No creators found. Be the first to join!</p>
        </div>
      ) : (
        <div className="row g-4">
          {creators.map((creator) => (
            <div key={creator.id} className="col-md-6 col-lg-4">
              <Link href={`/creators/${creator.username}`}>
                <div className="card card-hover h-100 border-0 shadow-sm">
                  <div className="card-body">
                    <div className="d-flex align-items-center mb-3">
                      <div
                        className="rounded-circle bg-primary d-flex align-items-center justify-content-center text-white me-3"
                        style={{ width: '60px', height: '60px' }}
                      >
                        {creator.displayName && creator.displayName.length > 0
                          ? creator.displayName.charAt(0).toUpperCase()
                          : creator.username.charAt(0).toUpperCase()}
                      </div>
                      <div>
                        <h5 className="mb-0">{creator.displayName}</h5>
                        <small className="text-muted">@{creator.username}</small>
                      </div>
                    </div>
                    {creator.bio && (
                      <p className="text-muted small mb-0">{creator.bio}</p>
                    )}
                    {creator.websiteUrl && (
                      <div className="mt-3">
                        <small className="text-primary">
                          {creator.websiteUrl.replace(/^https?:\/\//, '')}
                        </small>
                      </div>
                    )}
                  </div>
                </div>
              </Link>
            </div>
          ))}
        </div>
      )}
    </main>
  );
}



import Link from 'next/link';
import { notFound } from 'next/navigation';
import { fetchCreatorByUsername, fetchPortfolioItems } from '@/lib/api';
import PortfolioGrid from '@/components/PortfolioGrid';
import ErrorAlert from '@/components/ErrorAlert';
import { ApiError } from '@/lib/error-handler';
import { Creator, PortfolioItem } from '@/types';

// Dynamic Route with Server-Side Rendering - Next.js feature
export default async function CreatorProfilePage({
  params,
}: {
  params: { username: string };
}) {
  let creator: Creator | undefined;
  let portfolioItems: PortfolioItem[] = [];
  let error: ApiError | null = null;

  try {
    creator = await fetchCreatorByUsername(params.username);
    if (creator?.id) {
      portfolioItems = await fetchPortfolioItems(creator.id);
    }
  } catch (err) {
    const apiError = err as ApiError;
    if (apiError.status === 404) {
      notFound();
    }
    error = apiError;
  }

  if (!creator && !error) {
    notFound();
  }

  if (error) {
    return (
      <main className="container py-5">
        <ErrorAlert error={error} />
        <Link href="/creators" className="btn btn-outline-secondary mt-3">
          ← Back to Creators
        </Link>
      </main>
    );
  }

  if (!creator) {
    notFound();
  }

  return (
    <main>
      {/* Profile Header */}
      <section className="bg-white border-bottom">
        <div className="container py-5">
          <div className="row align-items-center">
            <div className="col-md-3 text-center mb-4 mb-md-0">
                      <div
                        className="rounded-circle bg-primary d-flex align-items-center justify-content-center text-white mx-auto"
                        style={{ width: '120px', height: '120px', fontSize: '48px' }}
                      >
                        {creator.displayName && creator.displayName.length > 0 
                          ? creator.displayName.charAt(0).toUpperCase() 
                          : creator.username.charAt(0).toUpperCase()}
                      </div>
            </div>
            <div className="col-md-9">
              <div className="d-flex justify-content-between align-items-start mb-3">
                <div>
                  <h1 className="mb-2">{creator.displayName}</h1>
                  <p className="text-muted mb-0">@{creator.username}</p>
                </div>
                <Link href="/creators" className="btn btn-outline-secondary">
                  ← Back
                </Link>
              </div>
              {creator.bio && (
                <p className="lead mb-3">{creator.bio}</p>
              )}
              <div className="d-flex flex-wrap gap-3">
                {creator.websiteUrl && (
                  <a
                    href={creator.websiteUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="btn btn-sm btn-outline-primary"
                  >
                    Website
                  </a>
                )}
                {creator.socialLinks?.map((link, idx) => (
                  <a
                    key={idx}
                    href={link}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="btn btn-sm btn-outline-secondary"
                  >
                    Social {idx + 1}
                  </a>
                ))}
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Portfolio Section */}
      <section className="container py-5">
        <h2 className="mb-4">Portfolio</h2>
        {portfolioItems && portfolioItems.length > 0 ? (
          <PortfolioGrid items={portfolioItems} />
        ) : (
          <div className="text-center py-5">
            <p className="text-muted">No portfolio items yet.</p>
          </div>
        )}
      </section>
    </main>
  );
}


import Image from 'next/image';
import { PortfolioItem } from '@/types';

interface PortfolioGridProps {
  items: PortfolioItem[];
}

// Component showcasing Next.js Image Optimization
export default function PortfolioGrid({ items }: PortfolioGridProps) {
  return (
    <div className="row g-4">
      {items.map((item) => (
        <div key={item.id} className="col-md-6 col-lg-4">
          <a
            href={item.contentUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="text-decoration-none"
          >
            <div className="card card-hover h-100 border-0 shadow-sm overflow-hidden">
              {item.thumbnailUrl ? (
                <div style={{ position: 'relative', width: '100%', height: '200px' }}>
                  <Image
                    src={item.thumbnailUrl}
                    alt={item.title}
                    fill
                    style={{ objectFit: 'cover' }}
                    sizes="(max-width: 768px) 100vw, (max-width: 1200px) 50vw, 33vw"
                  />
                </div>
              ) : (
                <div
                  className="bg-light d-flex align-items-center justify-content-center"
                  style={{ height: '200px' }}
                >
                  <span className="text-muted">{item.contentType}</span>
                </div>
              )}
              <div className="card-body">
                <h5 className="card-title">{item.title}</h5>
                {item.description && (
                  <p className="card-text text-muted small">
                    {item.description.substring(0, 100)}
                    {item.description.length > 100 ? '...' : ''}
                  </p>
                )}
                <div className="d-flex justify-content-between align-items-center mt-3">
                  <div>
                    <small className="text-muted">
                      <span className="badge bg-primary me-2">{item.contentType}</span>
                      {item.viewCount} views
                    </small>
                  </div>
                  {item.likeCount > 0 && (
                    <small className="text-muted">
                      ❤️ {item.likeCount}
                    </small>
                  )}
                </div>
                {item.tags && item.tags.length > 0 && (
                  <div className="mt-2">
                    {item.tags.slice(0, 3).map((tag, idx) => (
                      <span key={idx} className="badge bg-secondary me-1">
                        #{tag}
                      </span>
                    ))}
                  </div>
                )}
              </div>
            </div>
          </a>
        </div>
      ))}
    </div>
  );
}



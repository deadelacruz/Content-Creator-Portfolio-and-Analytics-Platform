'use client';

import { useState, useEffect, useCallback } from 'react';
import { Line, Doughnut } from 'react-chartjs-2';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  ArcElement,
  Title,
  Tooltip,
  Legend,
} from 'chart.js';
import { fetchAnalytics, fetchCreators } from '@/lib/api';
import { AnalyticsDto, Creator } from '@/types';
import ErrorAlert from '@/components/ErrorAlert';
import { ApiError } from '@/lib/error-handler';

// Register Chart.js components
ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  ArcElement,
  Title,
  Tooltip,
  Legend
);

// Client Component showcasing Next.js client-side features
export default function AnalyticsPage() {
  const [analytics, setAnalytics] = useState<AnalyticsDto[]>([]);
  const [creators, setCreators] = useState<Creator[]>([]);
  const [loading, setLoading] = useState(false);
  const [loadingCreators, setLoadingCreators] = useState(true);
  const [error, setError] = useState<ApiError | null>(null);
  const [creatorId, setCreatorId] = useState<number | ''>('');
  const [startDate, setStartDate] = useState<string>(
    new Date(Date.now() - 30 * 24 * 60 * 60 * 1000).toISOString().split('T')[0]
  );
  const [endDate, setEndDate] = useState<string>(
    new Date().toISOString().split('T')[0]
  );

  const loadCreators = useCallback(async () => {
    setLoadingCreators(true);
    try {
      const data = await fetchCreators();
      setCreators(data);
      if (data.length > 0 && !creatorId) {
        setCreatorId(data[0].id);
      } else if (data.length === 0) {
        // No creators available, stop loading
        setLoading(false);
      }
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError);
      // Stop loading if creators fail to load
      setLoading(false);
    } finally {
      setLoadingCreators(false);
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const loadAnalytics = useCallback(async () => {
    if (!creatorId || typeof creatorId !== 'number') {
      setAnalytics([]);
      setLoading(false);
      return;
    }

    setLoading(true);
    setError(null);
    try {
      const data = await fetchAnalytics(creatorId, startDate, endDate);
      setAnalytics(data);
    } catch (err) {
      const apiError = err as ApiError;
      setError(apiError);
      setAnalytics([]);
    } finally {
      setLoading(false);
    }
  }, [creatorId, startDate, endDate]);

  useEffect(() => {
    loadCreators();
  }, [loadCreators]);

  useEffect(() => {
    if (creatorId) {
      loadAnalytics();
    }
  }, [loadAnalytics, creatorId]);

  const viewsData = {
    labels: analytics.map((a) => a.date.toString()),
    datasets: [
      {
        label: 'Total Views',
        data: analytics.map((a) => a.totalViews),
        borderColor: 'rgb(99, 102, 241)',
        backgroundColor: 'rgba(99, 102, 241, 0.1)',
        tension: 0.4,
      },
    ],
  };

  const likesData = {
    labels: analytics.map((a) => a.date.toString()),
    datasets: [
      {
        label: 'Total Likes',
        data: analytics.map((a) => a.totalLikes),
        borderColor: 'rgb(236, 72, 153)',
        backgroundColor: 'rgba(236, 72, 153, 0.1)',
        tension: 0.4,
      },
    ],
  };

  const contentTypeData = analytics.length > 0 ? {
    labels: Object.keys(analytics[analytics.length - 1]?.viewsByContentType || {}),
    datasets: [
      {
        data: Object.values(analytics[analytics.length - 1]?.viewsByContentType || {}),
        backgroundColor: [
          'rgba(99, 102, 241, 0.8)',
          'rgba(139, 92, 246, 0.8)',
          'rgba(236, 72, 153, 0.8)',
          'rgba(251, 146, 60, 0.8)',
        ],
      },
    ],
  } : null;

  const totalViews = analytics.reduce((sum, a) => sum + a.totalViews, 0);
  const totalLikes = analytics.reduce((sum, a) => sum + a.totalLikes, 0);
  const totalFollowers = analytics.length > 0 
    ? analytics[analytics.length - 1]?.totalFollowers || 0 
    : 0;

  return (
    <main className="container py-5">
      <h1 className="gradient-text mb-4">Analytics Dashboard</h1>

      {/* Filters */}
      <div className="card mb-4">
        <div className="card-body">
          <div className="row g-3">
            <div className="col-md-3">
              <label className="form-label">Creator</label>
              {loadingCreators ? (
                <div className="form-control d-flex align-items-center">
                  <div className="spinner-border spinner-border-sm text-primary me-2" role="status">
                    <span className="visually-hidden">Loading...</span>
                  </div>
                  <span>Loading creators...</span>
                </div>
              ) : creators.length === 0 ? (
                <div className="form-control text-muted">
                  No creators available
                </div>
              ) : (
                <select
                  className="form-select"
                  value={creatorId}
                  onChange={(e) => setCreatorId(e.target.value ? Number(e.target.value) : '')}
                  aria-label="Select creator"
                >
                  <option value="">Select a creator</option>
                  {creators.map((creator) => (
                    <option key={creator.id} value={creator.id}>
                      {creator.displayName} (@{creator.username})
                    </option>
                  ))}
                </select>
              )}
            </div>
            <div className="col-md-4">
              <label htmlFor="startDate" className="form-label">Start Date</label>
              <input
                id="startDate"
                type="date"
                className="form-control"
                value={startDate}
                onChange={(e) => setStartDate(e.target.value)}
                aria-label="Start date for analytics"
                disabled={loadingCreators || creators.length === 0}
              />
            </div>
            <div className="col-md-4">
              <label htmlFor="endDate" className="form-label">End Date</label>
              <input
                id="endDate"
                type="date"
                className="form-control"
                value={endDate}
                onChange={(e) => setEndDate(e.target.value)}
                aria-label="End date for analytics"
                disabled={loadingCreators || creators.length === 0}
              />
            </div>
          </div>
        </div>
      </div>

      {error && <ErrorAlert error={error} onDismiss={() => setError(null)} />}

      {loading && creatorId ? (
        <div className="text-center py-5">
          <div className="spinner-border text-primary" role="status">
            <span className="visually-hidden">Loading analytics...</span>
          </div>
          <p className="text-muted mt-3">Loading analytics data...</p>
        </div>
      ) : !creatorId && !loadingCreators && creators.length === 0 && !error ? (
        <div className="text-center py-5">
          <div className="card">
            <div className="card-body">
              <p className="text-muted mb-0">No creators found. Please create a creator first to view analytics.</p>
            </div>
          </div>
        </div>
      ) : !creatorId ? (
        <div className="text-center py-5">
          <div className="card">
            <div className="card-body">
              <p className="text-muted mb-0">Please select a creator from the dropdown above to view analytics.</p>
            </div>
          </div>
        </div>
      ) : (
        <>
          {/* Summary Cards */}
          <div className="row g-4 mb-4">
            <div className="col-md-4">
              <div className="analytics-card">
                <h6 className="text-muted mb-2">Total Views</h6>
                <h2 className="gradient-text mb-0">{totalViews.toLocaleString()}</h2>
              </div>
            </div>
            <div className="col-md-4">
              <div className="analytics-card">
                <h6 className="text-muted mb-2">Total Likes</h6>
                <h2 className="gradient-text mb-0">{totalLikes.toLocaleString()}</h2>
              </div>
            </div>
            <div className="col-md-4">
              <div className="analytics-card">
                <h6 className="text-muted mb-2">Total Followers</h6>
                <h2 className="gradient-text mb-0">{totalFollowers.toLocaleString()}</h2>
              </div>
            </div>
          </div>

          {/* Charts */}
          <div className="row g-4">
            <div className="col-md-6">
              <div className="analytics-card">
                <h5 className="mb-3">Views Over Time</h5>
                {analytics.length > 0 ? (
                  <Line data={viewsData} options={{ responsive: true }} />
                ) : (
                  <p className="text-muted">No data available</p>
                )}
              </div>
            </div>
            <div className="col-md-6">
              <div className="analytics-card">
                <h5 className="mb-3">Likes Over Time</h5>
                {analytics.length > 0 ? (
                  <Line data={likesData} options={{ responsive: true }} />
                ) : (
                  <p className="text-muted">No data available</p>
                )}
              </div>
            </div>
            <div className="col-md-6">
              <div className="analytics-card">
                <h5 className="mb-3">Views by Content Type</h5>
                {contentTypeData ? (
                  <Doughnut data={contentTypeData} options={{ responsive: true }} />
                ) : (
                  <p className="text-muted">No data available</p>
                )}
              </div>
            </div>
          </div>
        </>
      )}
    </main>
  );
}



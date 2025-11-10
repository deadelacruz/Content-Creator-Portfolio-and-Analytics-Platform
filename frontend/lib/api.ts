import axios, { AxiosInstance } from 'axios';
import { Creator, PortfolioItem, AnalyticsDto, CreateCreatorRequest, CreatePortfolioItemRequest } from '@/types';
import { handleApiError, ApiError } from './error-handler';

// For server-side rendering, use 127.0.0.1 instead of localhost
// For client-side, use empty string to leverage Next.js rewrite
function getApiBaseUrl(): string {
  let baseUrl: string;
  
  if (process.env.NEXT_PUBLIC_API_URL) {
    baseUrl = process.env.NEXT_PUBLIC_API_URL;
  } else if (typeof window === 'undefined') {
    // Server-side: use 127.0.0.1 to force IPv4 (avoids IPv6 issues on Windows)
    baseUrl = 'http://127.0.0.1:8080';
  } else {
    // Client-side: use localhost:8080 directly (CORS is enabled on backend)
    baseUrl = 'http://localhost:8080';
  }
  
  // Ensure no trailing slash to avoid double slashes in URLs
  return baseUrl.replace(/\/+$/, '');
}

// Create axios instance dynamically to ensure correct base URL
function getApiClient(): AxiosInstance {
  const baseURL = getApiBaseUrl();
  const client = axios.create({
    baseURL,
    headers: {
      'Content-Type': 'application/json',
    },
    timeout: 10000, // 10 second timeout
  });
  
  // Request/Response interceptors removed for production
  // Enable only in development if needed for debugging
  if (process.env.NODE_ENV === 'development') {
    client.interceptors.request.use(
      (config) => {
        // Only log in development
        return config;
      },
      (error) => {
        console.error('[API Client] Request error:', error);
        return Promise.reject(error);
      }
    );
    
    client.interceptors.response.use(
      (response) => {
        return response;
      },
      (error) => {
        console.error('[API Client] Response error:', error.message);
        return Promise.reject(error);
      }
    );
  }
  
  return client;
}

// Creator APIs
export async function fetchCreators(): Promise<Creator[]> {
  try {
    // For client-side, use Next.js API route as proxy
    // For server-side, call backend directly
    if (typeof window !== 'undefined') {
      // Client-side: use Next.js API route
      const response = await fetch('/api/creators', {
        headers: {
          'Content-Type': 'application/json',
        },
      });
      
      if (!response.ok) {
        throw {
          status: response.status,
          message: `API route returned ${response.status}`,
        } as ApiError;
      }
      
      const data = await response.json();
      return data;
    } else {
      // Server-side: call backend directly
      const api = getApiClient();
      const response = await api.get('/api/public/creators');
      return response.data;
    }
  } catch (error) {
    const apiError = handleApiError(error);
    // Only log errors in development
    if (process.env.NODE_ENV === 'development') {
      console.error('[fetchCreators] Error:', apiError.message);
    }
    throw apiError;
  }
}

export async function fetchCreator(id: number): Promise<Creator> {
  try {
    const api = getApiClient();
    const response = await api.get(`/api/public/creators/${id}`);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error fetching creator:', apiError);
    throw apiError;
  }
}

export async function fetchCreatorByUsername(username: string): Promise<Creator> {
  try {
    const api = getApiClient();
    const response = await api.get(`/api/public/creators/username/${username}`);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error fetching creator by username:', apiError);
    throw apiError;
  }
}

export async function createCreator(data: CreateCreatorRequest): Promise<Creator> {
  try {
    const api = getApiClient();
    const response = await api.post('/api/public/creators', data);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error creating creator:', apiError);
    throw apiError;
  }
}

// Portfolio APIs
export async function fetchPortfolioItems(creatorId?: number): Promise<PortfolioItem[]> {
  try {
    if (!creatorId) {
      return [];
    }
    const api = getApiClient();
    const response = await api.get(`/api/public/portfolio/creator/${creatorId}`);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error fetching portfolio items:', apiError);
    throw apiError;
  }
}

export async function fetchPortfolioItem(id: number): Promise<PortfolioItem> {
  try {
    const api = getApiClient();
    const response = await api.get(`/api/public/portfolio/${id}`);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error fetching portfolio item:', apiError);
    throw apiError;
  }
}

export async function createPortfolioItem(data: CreatePortfolioItemRequest): Promise<PortfolioItem> {
  try {
    const api = getApiClient();
    const response = await api.post('/api/public/portfolio', data);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error creating portfolio item:', apiError);
    throw apiError;
  }
}

// Analytics APIs
export async function fetchAnalytics(
  creatorId: number,
  startDate: string,
  endDate: string
): Promise<AnalyticsDto[]> {
  try {
    // For client-side, call backend directly (analytics API route can be added later if needed)
    if (typeof window !== 'undefined') {
      // Client-side: call backend directly with proper URL construction
      const baseUrl = getApiBaseUrl();
      const url = new URL(`/api/public/analytics/creator/${creatorId}`, baseUrl);
      url.searchParams.set('startDate', startDate);
      url.searchParams.set('endDate', endDate);
      
      const response = await fetch(url.toString(), {
        headers: {
          'Content-Type': 'application/json',
        },
      });
      
      if (!response.ok) {
        throw {
          status: response.status,
          message: `Backend returned ${response.status}`,
        } as ApiError;
      }
      
      return await response.json();
    } else {
      // Server-side: use axios
      const api = getApiClient();
      const response = await api.get(`/api/public/analytics/creator/${creatorId}`, {
        params: { startDate, endDate },
      });
      return response.data;
    }
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error fetching analytics:', apiError);
    throw apiError;
  }
}

export async function fetchAnalyticsForDate(
  creatorId: number,
  date: string
): Promise<AnalyticsDto> {
  try {
    const api = getApiClient();
    const response = await api.get(`/api/public/analytics/creator/${creatorId}/date/${date}`);
    return response.data;
  } catch (error) {
    const apiError = handleApiError(error);
    console.error('Error fetching analytics for date:', apiError);
    throw apiError;
  }
}



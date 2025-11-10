import { NextResponse } from 'next/server';

export const dynamic = 'force-dynamic';
export const revalidate = 0;

// Next.js API Route - Server-side API endpoint
// This acts as a proxy to avoid connection issues from Next.js server context
export async function GET() {
  try {
    const backendUrl = process.env.NEXT_PUBLIC_API_URL || 'http://127.0.0.1:8080';
    const url = `${backendUrl}/api/public/creators`;
    
    // Create abort controller for timeout
    const controller = new AbortController();
    const timeoutId = setTimeout(() => controller.abort(), 10000);
    
    try {
      const response = await fetch(url, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
        },
        // Disable cache for development
        cache: 'no-store',
        signal: controller.signal,
      });
      
      if (!response.ok) {
        console.error(`[API Route] Backend returned status: ${response.status}`);
        throw new Error(`Backend returned ${response.status}`);
      }
      
      const creators = await response.json();
      return NextResponse.json(creators);
    } finally {
      clearTimeout(timeoutId);
    }
  } catch (error) {
    console.error('[API Route] Error fetching creators:', error);
    const isTimeout = error instanceof Error && error.name === 'AbortError';
    return NextResponse.json(
      { 
        error: 'Failed to fetch creators',
        message: isTimeout 
          ? 'Connection timeout - backend server may not be running'
          : error instanceof Error ? error.message : 'Unknown error',
        details: process.env.NODE_ENV === 'development' ? String(error) : undefined
      },
      { status: 500 }
    );
  }
}



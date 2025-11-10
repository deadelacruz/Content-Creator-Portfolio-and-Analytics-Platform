# Creator Platform Frontend

A modern Next.js frontend for the Content Creator Portfolio & Analytics Platform.

## Features

- **Server-Side Rendering (SSR)**: Pages are pre-rendered on the server for optimal SEO and performance
- **Dynamic Routing**: Dynamic routes for creator profiles (`/creators/[username]`)
- **API Routes**: Next.js API routes for server-side data fetching
- **Image Optimization**: Automatic image optimization using Next.js Image component
- **Client Components**: Interactive components with React hooks
- **Bootstrap 5**: Modern, responsive UI components

## Getting Started

1. Install dependencies:
```bash
npm install
```

2. Run the development server:
```bash
npm run dev
```

3. Open [http://localhost:3000](http://localhost:3000) in your browser

## Project Structure

```
frontend/
├── app/                    # Next.js App Router
│   ├── page.tsx           # Home page
│   ├── creators/          # Creators pages
│   │   ├── page.tsx       # Creators list (SSR)
│   │   └── [username]/   # Dynamic creator profile
│   ├── analytics/         # Analytics dashboard (Client Component)
│   └── api/               # API routes
├── components/            # React components
├── lib/                  # Utilities and API client
└── types/                # TypeScript type definitions
```

## Next.js Features Showcased

1. **App Router**: Using the new App Router for file-based routing
2. **Server Components**: Default server-side rendering
3. **Client Components**: Interactive components with `'use client'`
4. **Dynamic Routes**: `[username]` dynamic segments
5. **API Routes**: Server-side API endpoints
6. **Image Optimization**: Automatic image optimization and lazy loading
7. **TypeScript**: Full TypeScript support

## Environment Variables

Create a `.env.local` file:

```
NEXT_PUBLIC_API_URL=http://localhost:8080
```



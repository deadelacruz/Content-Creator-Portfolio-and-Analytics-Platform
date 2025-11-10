# Quick Start Guide

## 🚀 Getting Started in 5 Minutes

### Backend Setup

1. **Build the project:**
   ```bash
   ./gradlew build
   ```

2. **Run the Spring Boot application:**
   ```bash
   ./gradlew bootRun
   ```
   
   The backend API will be available at `http://localhost:8080`

3. **Access H2 Console (optional):**
   - Navigate to `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:creatordb`
   - Username: `sa`
   - Password: (leave empty)

### Frontend Setup

1. **Navigate to frontend directory:**
   ```bash
   cd frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Run the Next.js development server:**
   ```bash
   npm run dev
   ```
   
   The frontend will be available at `http://localhost:3000`

## 🧪 Testing the Application

### Create a Creator

```bash
curl -X POST http://localhost:8080/api/public/creators \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "displayName": "John Doe",
    "password": "password123"
  }'
```

### Create a Portfolio Item

```bash
curl -X POST http://localhost:8080/api/public/portfolio \
  -H "Content-Type: application/json" \
  -d '{
    "creatorId": 1,
    "title": "My First Video",
    "contentType": "VIDEO",
    "contentUrl": "https://example.com/video.mp4",
    "thumbnailUrl": "https://via.placeholder.com/300",
    "tags": ["tutorial", "tech"]
  }'
```

### View Creators

Visit `http://localhost:3000/creators` in your browser to see the list of creators.

## 📚 Next.js Features Demonstrated

1. **Server-Side Rendering (SSR)**: `/creators` page
2. **Dynamic Routes**: `/creators/[username]` pages
3. **API Routes**: `/api/creators` endpoint
4. **Client Components**: `/analytics` dashboard
5. **Image Optimization**: Portfolio grid component
6. **TypeScript**: Full type safety

## 🏗️ Architecture Highlights

- **Clean Architecture**: Clear separation between Domain, Application, Infrastructure, and Presentation layers
- **SOLID Principles**: Single Responsibility, Dependency Inversion, etc.
- **Repository Pattern**: Domain repositories with infrastructure adapters
- **Use Cases**: Business logic encapsulated in use case classes

## 🎨 Frontend Features

- Modern UI with Bootstrap 5
- Responsive design
- Interactive analytics charts
- Image optimization
- Type-safe API client

Enjoy exploring the platform! 🎉



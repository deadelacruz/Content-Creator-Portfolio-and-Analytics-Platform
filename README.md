# Content Creator Portfolio & Analytics Platform

A full-stack web application built with ❤️ using Clean Architecture, SOLID principles, and modern web technologies.

## 🏗️ Architecture

This project follows **Clean Architecture** principles with clear separation of concerns:

- **Domain Layer**: Core business logic, entities, and repository interfaces
- **Application Layer**: Use cases, DTOs, and application services
- **Infrastructure Layer**: Data persistence, external services, security configuration
- **Presentation Layer**: REST controllers and API endpoints

## 🛠️ Technology Stack

### Backend
- **Java 21**
- **Spring Boot 3.4**
- **Spring Data JPA**
- **Spring Security**
- **Spring Cloud**
- **Gradle 9.1.0**
- **H2 Database** (development)

### Frontend
- **Next.js 14** (App Router)
- **React 18**
- **TypeScript**
- **Bootstrap 5**
- **Chart.js** (for analytics)

## 🚀 Getting Started

### Prerequisites
- Java 25
- Node.js 18+
- Gradle 9.1.0

### Backend Setup

1. Navigate to the project root
2. Build the project:
```bash
./gradlew build
```

3. Run the application:
```bash
./gradlew bootRun
```

The backend will start on `http://localhost:8080`

4. (Optional) Seed dummy data
   - On first run, the app will automatically seed dummy data (8 creators, portfolio items, and 30 days of analytics per creator) using a development-only initializer.
   - Seeding is handled by `DataInitializer` and runs automatically when the database is empty.
   - Uses an in-memory H2 database by default, so data is re-seeded on each restart.

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Run the development server:
```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

#### Frontend environment (optional)
- You can set `NEXT_PUBLIC_API_URL` to point to a different backend base URL. By default, the frontend proxies to `http://127.0.0.1:8080` when running locally.

## 📁 Project Structure

```
.
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── demo/
│                       ├── domain/           # Domain Layer
│                       │   ├── model/        # Domain entities
│                       │   └── repository/  # Repository interfaces
│                       ├── application/      # Application Layer
│                       │   ├── dto/         # Data Transfer Objects
│                       │   └── usecase/      # Use cases
│                       ├── infrastructure/   # Infrastructure Layer
│                       │   ├── config/      # App configuration (incl. DataInitializer)
│                       │   ├── persistence/ # JPA entities & repositories
│                       │   └── security/    # Security configuration
│                       └── presentation/     # Presentation Layer
│                           └── controller/  # REST controllers
├── frontend/            # Next.js frontend application
└── build.gradle.kts    # Gradle build configuration
```

## 🎯 Features

### Backend Features
- ✅ Clean Architecture implementation
- ✅ SOLID principles adherence
- ✅ RESTful API endpoints
- ✅ JPA/Hibernate for data persistence
- ✅ Spring Security configuration
- ✅ CORS configuration
- ✅ Input validation
- ✅ Development data seeding (creators, portfolio, analytics)

### Frontend Features
- ✅ Server-Side Rendering (SSR)
- ✅ Dynamic Routing
- ✅ API Routes
- ✅ Image Optimization
- ✅ Interactive Analytics Dashboard
- ✅ Responsive Design with Bootstrap
- ✅ TypeScript for type safety

## 📡 API Endpoints

### Creators
- `GET /api/public/creators` - Get all creators
- `GET /api/public/creators/{id}` - Get creator by ID
- `GET /api/public/creators/username/{username}` - Get creator by username
- `POST /api/public/creators` - Create a new creator

### Portfolio
- `GET /api/public/portfolio/creator/{creatorId}` - Get portfolio items by creator
- `GET /api/public/portfolio/{id}` - Get portfolio item by ID
- `POST /api/public/portfolio` - Create a new portfolio item

### Analytics
- `GET /api/public/analytics/creator/{creatorId}?startDate={date}&endDate={date}` - Get analytics data
- `GET /api/public/analytics/creator/{creatorId}/date/{date}` - Get analytics for specific date

## 🎨 Next.js Features Highlighted

1. **App Router**: Modern file-based routing system
2. **Server Components**: Default server-side rendering for better performance
3. **Client Components**: Interactive components with React hooks
4. **Dynamic Routes**: `[username]` for dynamic creator profiles
5. **API Routes**: Server-side API endpoints
6. **Image Optimization**: Automatic image optimization and lazy loading
7. **TypeScript**: Full type safety throughout the application

## 🧪 Testing

Run backend tests:
```bash
./gradlew test
```

## 🧰 Quick Demo

After starting both backend and frontend:

- Visit `http://localhost:3000/creators` to see dummy creators.
- Visit `http://localhost:3000/analytics` to view 30 days of dummy analytics per creator (views, likes, followers, charts).

## 📝 License

This project is built with ❤️ for educational purposes.

## 🤝 Contributing

This is a demo project showcasing modern web development practices with Clean Architecture and Next.js.



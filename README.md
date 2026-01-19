# Amazon Like E-Commerce Application

A full-stack e-commerce application similar to Amazon, built with Spring Boot backend and React frontend.

## Project Structure

```
Overall_Project/
├── backend/          # Spring Boot REST API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/amazonlike/
│   │   │   │   ├── entity/        # JPA Entities
│   │   │   │   ├── repository/    # JPA Repositories
│   │   │   │   ├── dto/           # Data Transfer Objects
│   │   │   │   ├── service/       # Service Interfaces
│   │   │   │   │   └── impl/      # Service Implementations
│   │   │   │   ├── controller/    # REST Controllers
│   │   │   │   ├── security/      # JWT Security
│   │   │   │   ├── exception/    # Exception Handling
│   │   │   │   └── config/        # Configuration
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── log4j2.xml
│   │   └── test/
│   └── pom.xml
├── frontend/         # React Application
│   ├── src/
│   │   ├── components/    # Reusable Components
│   │   ├── pages/        # Page Components
│   │   ├── store/        # Redux Store
│   │   │   └── slices/   # Redux Slices
│   │   └── App.js
│   └── package.json
└── README.md
```

## Features

### Backend
- ✅ 4 Main Entities: User, Product, Cart, Order
- ✅ Repository, Model, and DTO files for each entity
- ✅ JWT Authentication (Login/Signup)
- ✅ Swagger/OpenAPI Documentation
- ✅ Global and Local Exception Handling
- ✅ Service Layer with Interfaces and Implementations
- ✅ Log4j2 Configuration
- ✅ Database Entity Diagram Documentation

### Frontend
- ✅ Redux for State Management
- ✅ React Router for Navigation
- ✅ Lazy Loading for Performance
- ✅ Stripe Payment Gateway Integration
- ✅ Responsive Design

## Quick Start

### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Build and run:
```bash
mvn clean install
mvn spring-boot:run
```

3. Access:
   - API: http://localhost:8080
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - H2 Console: http://localhost:8080/h2-console

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Create `.env` file:
```
REACT_APP_API_URL=http://localhost:8080/api
REACT_APP_STRIPE_PUBLISHABLE_KEY=your_stripe_key
```

4. Start development server:
```bash
npm start
```

5. Access: http://localhost:3000

## Database Schema

See `backend/DATABASE_ENTITY_DIAGRAM.md` for detailed entity relationship diagram.

### Main Entities:
1. **User** - Customer accounts with authentication
2. **Product** - Product catalog
3. **Cart** - Shopping cart (one per user)
4. **Order** - Customer orders

## API Endpoints

### Authentication
- `POST /api/auth/signup` - User registration
- `POST /api/auth/login` - User login

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{category}` - Get products by category
- `GET /api/products/search?keyword={keyword}` - Search products
- `POST /api/products` - Create product (Admin)
- `PUT /api/products/{id}` - Update product (Admin)
- `DELETE /api/products/{id}` - Delete product (Admin)

### Cart
- `GET /api/cart` - Get user cart
- `POST /api/cart/items` - Add item to cart
- `PUT /api/cart/items/{itemId}` - Update cart item
- `DELETE /api/cart/items/{itemId}` - Remove item from cart
- `DELETE /api/cart` - Clear cart

### Orders
- `POST /api/orders` - Create order
- `GET /api/orders` - Get user orders
- `GET /api/orders/{id}` - Get order by ID
- `PUT /api/orders/{id}/status` - Update order status
- `PUT /api/orders/{id}/cancel` - Cancel order

## Technology Stack

### Backend
- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA
- H2 Database (development)
- Swagger/OpenAPI 3
- Log4j2
- Maven

### Frontend
- React 18
- Redux Toolkit
- React Router v6
- Stripe.js
- Axios
- CSS3

## Security

- JWT token-based authentication
- Password encryption with BCrypt
- Role-based access control (USER, ADMIN)
- CORS configuration for frontend

## Logging

Logs are configured with Log4j2:
- Console output
- File output: `logs/application.log`
- Log rotation configured

## Payment Integration

Stripe is integrated for payment processing. To use:
1. Sign up at https://stripe.com
2. Get your publishable key
3. Add to frontend `.env` file
4. Implement payment intent creation on backend (for production)

## Development Notes

- Backend uses H2 in-memory database for development
- For production, update `application.yml` to use PostgreSQL or MySQL
- JWT secret should be changed for production
- Stripe integration requires backend payment intent creation for full functionality

## License

This project is for educational purposes.

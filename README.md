# 🛍️ Full-Stack E-Commerce Application

A complete **E-commerce web application** built with **Spring Boot (Java)** for the backend and **Angular (TypeScript)** for the frontend.  
The project includes user authentication, product and category management, shopping cart, checkout flow, and a responsive Bootstrap 5 UI.

---

## 📖 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Backend Setup (Spring Boot)](#backend-setup-spring-boot)
- [Frontend Setup (Angular)](#frontend-setup-angular)
- [Database Schema](#database-schema)
- [API Endpoints](#api-endpoints)
- [Authentication Flow](#authentication-flow)
- [Screenshots](#screenshots)
- [Future Improvements](#future-improvements)
- [License](#license)

---

## 💡 Overview

This project demonstrates a modern **e-commerce architecture** using:

- **Spring Boot 3+** for backend REST APIs  
- **Angular 17+** for the frontend  
- **JWT authentication** for secure sessions  
- **MySQL 8+** as the database

Users can browse products, add to cart, and place orders.  
Admins can manage products, categories, and view all orders.

---

## 🚀 Features

### 👤 Authentication
- Register & login with JWT
- Role-based access (User / Admin)
- Token interceptor for API calls

### 🛒 User Features
- Product catalog browsing
- Category filtering
- Add / remove from cart
- Checkout and order placement
- View order history

### ⚙️ Admin Features
- Add, edit, delete products
- Manage categories
- Track orders and stock

### 💻 Frontend
- Built with **Angular + Bootstrap 5**
- Responsive design
- REST API integration with `HttpClient`
- State management for cart and user session

---

## 🧰 Tech Stack

| Layer | Technology |
|-------|-------------|
| **Frontend** | Angular 17+, TypeScript, Bootstrap 5 |
| **Backend** | Spring Boot 3+, Spring Security, JPA |
| **Database** | MySQL 8+ |
| **Build Tools** | Maven, Angular CLI |
| **Authentication** | JWT |
| **Version Control** | Git / GitHub |

---

## 🗂️ Project Structure
ecommerce-app/
│
├── backend/
│ ├── src/main/java/com/example/ecommerce/
│ │ ├── controller/ # REST Controllers
│ │ ├── entity/ # JPA Entities
│ │ ├── repository/ # Spring Data JPA Repositories
│ │ ├── service/ # Business Logic Services
│ │ ├── security/ # JWT Config and Filters
│ │ └── EcommerceApplication.java
│ └── src/main/resources/
│ ├── application.properties
│ └── data.sql (optional demo data)
│
└── frontend/
├── src/app/
│ ├── components/ # UI Components (Navbar, ProductCard, etc.)
│ ├── pages/ # Home, Cart, Checkout, Login, Register
│ ├── services/ # API and Auth Services
│ ├── guards/ # Route Guards
│ ├── models/ # TypeScript Interfaces
│ └── app.module.ts
└── angular.json

## ⚙️ Backend Setup (Spring Boot)

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/ld4an/E-commerce-Web-Application.git
   E-commerce-Web-Application/backend

2. **Configure the database connection**
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT Configuration
Create a .env file
3. **Run the backend**

## 💻 Frontend Setup (Angular)

### Prerequisites
- Node.js 18+
- Angular CLI 17+

1. **Clone the repository**
   ```bash
   cd ecommerce-app/frontend
2. **Configure the database connection**
   ```bash
   npm install
3. **Run the Angular development server**
   ```bash
   ng serve
4. Open your browser at:
   http://localhost:4200/
   
---

## 🧮 Database Schema

The application uses a **MySQL** database with the following main tables:

| Table | Description |
|--------|-------------|
| **users** | Stores user account information and roles (USER / ADMIN). |
| **categories** | Contains product categories such as Electronics, Fashion, etc. |
| **products** | Holds product details including name, price, stock, and category reference. |
| **orders** | Stores order headers including user reference, total price, and date. |
| **order_items** | Contains each item in an order with product references and quantities. |

---

### 🧑‍💻 **Table Details**

#### 🧍‍♂️ users
| Column | Type | Description |
|---------|------|-------------|
| `id` | BIGINT (PK) | Unique user ID |
| `username` | VARCHAR(100) | Username for login |
| `email` | VARCHAR(150) | User email address |
| `password` | VARCHAR(255) | Encrypted password |
| `role` | VARCHAR(20) | User role (`USER` or `ADMIN`) |

---

#### 🗂️ categories
| Column | Type | Description |
|---------|------|-------------|
| `id` | BIGINT (PK) | Unique category ID |
| `name` | VARCHAR(100) | Category name |
| `description` | TEXT | Description of category |

---

#### 📦 products
| Column | Type | Description |
|---------|------|-------------|
| `id` | BIGINT (PK) | Unique product ID |
| `name` | VARCHAR(150) | Product name |
| `description` | TEXT | Product details |
| `price` | DECIMAL(10,2) | Product price |
| `stock` | INT | Units available |
| `category_id` | BIGINT (FK) | References `categories(id)` |

---

#### 🧾 orders
| Column | Type | Description |
|---------|------|-------------|
| `id` | BIGINT (PK) | Unique order ID |
| `user_id` | BIGINT (FK) | References `users(id)` |
| `total_price` | DECIMAL(10,2) | Total amount for the order |
| `created_at` | TIMESTAMP | Order creation date |

---

#### 🛍️ order_items
| Column | Type | Description |
|---------|------|-------------|
| `id` | BIGINT (PK) | Unique order item ID |
| `order_id` | BIGINT (FK) | References `orders(id)` |
| `product_id` | BIGINT (FK) | References `products(id)` |
| `quantity` | INT | Number of items ordered |

---

### 🧩 **Relationships**

- **One-to-Many**:  
  - `Category → Products`  
  - `User → Orders`  
  - `Order → OrderItems`  

- **Many-to-One**:  
  - `Product → Category`  
  - `OrderItem → Product`  
  - `OrderItem → Order`

---

## 🔗 API Endpoints

The backend exposes a RESTful API under the base URL:

👉 **http://localhost:8080/api**

Below is a list of the main endpoints grouped by functionality.

---

### 🧍‍♂️ Authentication Endpoints

| Method | Endpoint | Description | Access |
|--------|-----------|-------------|--------|
| `POST` | `/auth/register` | Register a new user | Public |
| `POST` | `/auth/login` | Authenticate a user and return JWT token | Public |

---

### 🛍️ Product Endpoints

| Method | Endpoint | Description | Access |
|--------|-----------|-------------|--------|
| `GET` | `/products` | Retrieve all products | Public |
| `GET` | `/products/{id}` | Get a specific product by ID | Public |
| `POST` | `/products` | Add a new product | Admin |
| `PUT` | `/products/{id}` | Update a product | Admin |
| `DELETE` | `/products/{id}` | Delete a product | Admin |

---

### 🗂️ Category Endpoints

| Method | Endpoint | Description | Access |
|--------|-----------|-------------|--------|
| `GET` | `/categories` | Retrieve all categories | Public |
| `GET` | `/categories/{id}` | Get category by ID | Public |
| `POST` | `/categories` | Create a new category | Admin |
| `PUT` | `/categories/{id}` | Update an existing category | Admin |
| `DELETE` | `/categories/{id}` | Delete a category | Admin |

---

### 🧾 Order Endpoints

| Method | Endpoint | Description | Access |
|--------|-----------|-------------|--------|
| `POST` | `/orders` | Place a new order | User |
| `GET` | `/orders/user` | Get all orders of the logged-in user | User |
| `GET` | `/orders/all` | Retrieve all orders (for management) | Admin |

---

### 🧰 Example Usage

#### ✅ Register a User
**POST** `/api/auth/register`
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "mypassword"
}
```

---

## 🔐 Authentication Flow

1.**User registers or logs in**

2.**Backend returns a JWT token.**

3.**Frontend stores token in localStorage.**

4.**Backend validates the JWT and grants access.**

---

## 🌱 Future Improvements

- Payment gateway integration (Stripe / PayPal)
- Product image upload support
- Product search and filters
- Review & rating system
- Order tracking
- Admin dashboard analytics




   

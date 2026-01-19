# Database Entity Relationship Diagram

## Entity Overview

This document describes the database schema for the Amazon-like e-commerce application.

## Entities

### 1. User
- **Primary Key**: id (Long)
- **Attributes**:
  - email (String, unique, not null)
  - password (String, not null)
  - firstName (String, not null)
  - lastName (String, not null)
  - phoneNumber (String, not null)
  - role (Enum: USER, ADMIN, not null)
  - createdAt (LocalDateTime, not null)
  - updatedAt (LocalDateTime, not null)
- **Relationships**:
  - One-to-One with Cart
  - One-to-Many with Order

### 2. Product
- **Primary Key**: id (Long)
- **Attributes**:
  - name (String, not null)
  - description (String)
  - price (BigDecimal, not null)
  - stockQuantity (Integer, not null)
  - category (String, not null)
  - imageUrl (String)
  - rating (BigDecimal, default 0)
  - reviewCount (Integer, default 0)
  - createdAt (LocalDateTime, not null)
  - updatedAt (LocalDateTime, not null)
- **Relationships**:
  - One-to-Many with CartItem
  - One-to-Many with OrderItem

### 3. Cart
- **Primary Key**: id (Long)
- **Attributes**:
  - totalAmount (BigDecimal, default 0, not null)
  - createdAt (LocalDateTime, not null)
  - updatedAt (LocalDateTime, not null)
- **Relationships**:
  - One-to-One with User (user_id foreign key)
  - One-to-Many with CartItem

### 4. CartItem
- **Primary Key**: id (Long)
- **Attributes**:
  - quantity (Integer, not null)
- **Relationships**:
  - Many-to-One with Cart (cart_id foreign key)
  - Many-to-One with Product (product_id foreign key)

### 5. Order
- **Primary Key**: id (Long)
- **Attributes**:
  - totalAmount (BigDecimal, not null)
  - status (Enum: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED, not null)
  - shippingAddress (String, not null)
  - paymentMethod (String, not null)
  - createdAt (LocalDateTime, not null)
  - updatedAt (LocalDateTime, not null)
- **Relationships**:
  - Many-to-One with User (user_id foreign key)
  - One-to-Many with OrderItem

### 6. OrderItem
- **Primary Key**: id (Long)
- **Attributes**:
  - quantity (Integer, not null)
  - price (BigDecimal, not null)
- **Relationships**:
  - Many-to-One with Order (order_id foreign key)
  - Many-to-One with Product (product_id foreign key)

## Entity Relationship Diagram (Text Representation)

```
┌─────────────┐
│    User     │
├─────────────┤
│ id (PK)     │
│ email       │◄──────────┐
│ password    │           │
│ firstName   │           │
│ lastName    │           │
│ phoneNumber │           │
│ role        │           │
│ createdAt   │           │
│ updatedAt   │           │
└─────────────┘           │
      │                   │
      │ 1:1               │
      │                   │
      ▼                   │
┌─────────────┐           │
│    Cart     │           │
├─────────────┤           │
│ id (PK)     │           │
│ user_id(FK) │───────────┘
│ totalAmount │
│ createdAt   │
│ updatedAt   │
└─────────────┘
      │
      │ 1:N
      │
      ▼
┌─────────────┐
│  CartItem   │
├─────────────┤
│ id (PK)     │
│ cart_id(FK) │
│ product_id  │──────────┐
│ quantity    │          │
└─────────────┘          │
                         │
                         │ N:1
                         │
┌─────────────┐          │
│   Product   │          │
├─────────────┤          │
│ id (PK)     │◄─────────┘
│ name        │
│ description │
│ price       │
│ stockQty    │
│ category    │
│ imageUrl    │
│ rating      │
│ reviewCount │
│ createdAt   │
│ updatedAt   │
└─────────────┘
      │
      │ 1:N
      │
      ▼
┌─────────────┐
│ OrderItem   │
├─────────────┤
│ id (PK)     │
│ order_id(FK)│──────────┐
│ product_id  │          │
│ quantity    │          │
│ price       │          │
└─────────────┘          │
                         │
                         │ N:1
                         │
┌─────────────┐          │
│   Order     │          │
├─────────────┤          │
│ id (PK)     │◄─────────┘
│ user_id(FK) │──────────┐
│ totalAmount │          │
│ status      │          │
│ shippingAddr│          │
│ paymentMethod│         │
│ createdAt   │          │
│ updatedAt   │          │
└─────────────┘          │
                         │
                         │ N:1
                         │
                         │
                  ┌─────────────┐
                  │    User     │
                  └─────────────┘
```

## Database Tables

1. **users** - Stores user information
2. **products** - Stores product catalog
3. **carts** - Stores shopping carts (one per user)
4. **cart_items** - Stores items in shopping carts
5. **orders** - Stores order information
6. **order_items** - Stores items in orders

## Notes

- All timestamps are automatically managed by JPA @PrePersist and @PreUpdate
- Cart total is automatically calculated when cart items are updated
- Stock quantity is decremented when orders are created
- Stock is restored when orders are cancelled
- User passwords are encrypted using BCrypt

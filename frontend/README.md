# Amazon Like Frontend

React-based frontend for the Amazon-like e-commerce application.

## Features

- Redux for state management
- React Router for navigation
- Lazy loading for optimized performance
- Stripe payment integration
- Responsive design

## Setup

1. Install dependencies:
```bash
npm install
```

2. Create a `.env` file with:
```
REACT_APP_API_URL=http://localhost:8080/api
REACT_APP_STRIPE_PUBLISHABLE_KEY=your_stripe_key
```

3. Start the development server:
```bash
npm start
```

The app will run on http://localhost:3000

## Stripe Setup

1. Sign up for a Stripe account at https://stripe.com
2. Get your publishable key from the Stripe dashboard
3. Add it to your `.env` file

Note: For production, you'll need to implement payment intent creation on the backend.

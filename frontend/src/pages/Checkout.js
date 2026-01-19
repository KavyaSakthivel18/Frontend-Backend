import React, { useState, useEffect } from 'react';
import { loadStripe } from '@stripe/stripe-js';
import { Elements, CardElement, useStripe, useElements } from '@stripe/react-stripe-js';
import { useDispatch, useSelector } from 'react-redux';
import { useNavigate } from 'react-router-dom';
import { fetchCart } from '../store/slices/cartSlice';
import { createOrder } from '../store/slices/orderSlice';
import LoadingSpinner from '../components/LoadingSpinner';
import './Checkout.css';

const stripePromise = loadStripe(process.env.REACT_APP_STRIPE_PUBLISHABLE_KEY || 'pk_test_51...');

const CheckoutForm = ({ cart, onOrderCreated }) => {
  const stripe = useStripe();
  const elements = useElements();
  const dispatch = useDispatch();
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [shippingAddress, setShippingAddress] = useState('');
  const [paymentMethod, setPaymentMethod] = useState('card');

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (!stripe || !elements) {
      return;
    }

    setLoading(true);
    setError(null);

    try {
      // Create payment intent (in a real app, this would be done on the backend)
      // For now, we'll just create the order
      const orderData = {
        shippingAddress,
        paymentMethod: paymentMethod === 'card' ? 'Credit Card' : paymentMethod,
      };

      await dispatch(createOrder(orderData)).unwrap();
      onOrderCreated();
    } catch (err) {
      setError(err || 'Payment failed. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <form onSubmit={handleSubmit} className="checkout-form">
      <div className="form-group">
        <label>Shipping Address</label>
        <textarea
          value={shippingAddress}
          onChange={(e) => setShippingAddress(e.target.value)}
          required
          rows="4"
        />
      </div>
      
      <div className="form-group">
        <label>Payment Method</label>
        <select
          value={paymentMethod}
          onChange={(e) => setPaymentMethod(e.target.value)}
        >
          <option value="card">Credit Card</option>
          <option value="paypal">PayPal</option>
          <option value="cod">Cash on Delivery</option>
        </select>
      </div>

      {paymentMethod === 'card' && (
        <div className="form-group">
          <label>Card Details</label>
          <CardElement
            options={{
              style: {
                base: {
                  fontSize: '16px',
                  color: '#424770',
                  '::placeholder': {
                    color: '#aab7c4',
                  },
                },
                invalid: {
                  color: '#9e2146',
                },
              },
            }}
          />
        </div>
      )}

      {error && <div className="error-message">{error}</div>}

      <button
        type="submit"
        disabled={!stripe || loading}
        className="btn btn-primary btn-submit"
      >
        {loading ? 'Processing...' : `Pay ₹${cart?.totalAmount?.toFixed(2) || '0.00'}`}
      </button>
    </form>
  );
};

const Checkout = () => {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { cart, loading } = useSelector((state) => state.cart);

  useEffect(() => {
    dispatch(fetchCart());
  }, [dispatch]);

  const handleOrderCreated = () => {
    navigate('/orders');
  };

  if (loading || !cart || !cart.items || cart.items.length === 0) {
    return <LoadingSpinner />;
  }

  return (
    <div className="container">
      <h1>Checkout</h1>
      <div className="checkout">
        <div className="checkout-form-container">
          <Elements stripe={stripePromise}>
            <CheckoutForm cart={cart} onOrderCreated={handleOrderCreated} />
          </Elements>
        </div>
        <div className="checkout-summary">
          <h2>Order Summary</h2>
          <div className="checkout-items">
            {cart.items.map((item) => (
              <div key={item.id} className="checkout-item">
                <span>{item.product?.name} x {item.quantity}</span>
                <span>₹{(item.product?.price * item.quantity).toFixed(2)}</span>
              </div>
            ))}
          </div>
          <div className="summary-row">
            <span>Subtotal:</span>
            <span>₹{cart.totalAmount?.toFixed(2) || '0.00'}</span>
          </div>
          <div className="summary-row">
            <span>Shipping:</span>
            <span>Free</span>
          </div>
          <div className="summary-row total">
            <span>Total:</span>
            <span>₹{cart.totalAmount?.toFixed(2) || '0.00'}</span>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Checkout;

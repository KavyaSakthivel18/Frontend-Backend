import React, { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchOrders } from '../store/slices/orderSlice';
import LoadingSpinner from '../components/LoadingSpinner';
import LazyImage from '../components/LazyImage';
import './Orders.css';

const Orders = () => {
  const dispatch = useDispatch();
  const { orders, loading } = useSelector((state) => state.orders);

  useEffect(() => {
    dispatch(fetchOrders());
  }, [dispatch]);

  if (loading) {
    return <LoadingSpinner />;
  }

  return (
    <div className="container">
      <h1>My Orders</h1>
      {orders.length === 0 ? (
        <div className="orders-empty">
          <p>You have no orders yet.</p>
        </div>
      ) : (
        <div className="orders-list">
          {orders.map((order) => (
            <div key={order.id} className="order-card">
              <div className="order-header">
                <div>
                  <h3>Order #{order.id}</h3>
                  <p className="order-date">
                    {new Date(order.createdAt).toLocaleDateString()}
                  </p>
                </div>
                <div className="order-status">
                  <span className={`status-badge status-${order.status?.toLowerCase()}`}>
                    {order.status}
                  </span>
                </div>
              </div>
              <div className="order-items">
                {order.items?.map((item) => (
                  <div key={item.id} className="order-item">
                    <LazyImage
                      src={item.product?.imageUrl || 'https://via.placeholder.com/60'}
                      alt={item.product?.name}
                      className="order-item-image"
                    />
                    <div className="order-item-details">
                      <h4>{item.product?.name}</h4>
                      <p>Quantity: {item.quantity}</p>
                    </div>
                    <div className="order-item-price">
                      ₹{item.price?.toFixed(2)}
                    </div>
                  </div>
                ))}
              </div>
              <div className="order-footer">
                <div className="order-total">
                  <span>Total:</span>
                  <span>₹{order.totalAmount?.toFixed(2)}</span>
                </div>
                <div className="order-shipping">
                  <p><strong>Shipping Address:</strong> {order.shippingAddress}</p>
                  <p><strong>Payment Method:</strong> {order.paymentMethod}</p>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default Orders;

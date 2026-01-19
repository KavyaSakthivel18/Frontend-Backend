import React, { useEffect } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { Link } from 'react-router-dom';
import { fetchProducts } from '../store/slices/productSlice';
import LoadingSpinner from '../components/LoadingSpinner';
import LazyImage from '../components/LazyImage';
import './Home.css';

const Home = () => {
  const dispatch = useDispatch();
  const { products, loading } = useSelector((state) => state.products);

  useEffect(() => {
    dispatch(fetchProducts());
  }, [dispatch]);

  if (loading) {
    return <LoadingSpinner />;
  }

  const featuredProducts = products.slice(0, 8);

  return (
    <div className="home">
      <div className="hero-section">
        <h1>Welcome to Amazon </h1>
        <p>Your one-stop shop for everything you need</p>
        <Link to="/products" className="btn btn-primary">
          Shop Now
        </Link>
      </div>
      <div className="container">
        <h2>Featured Products</h2>
        {products.length === 0 ? (
          <div className="no-products">
            <p>No products available. Please check back later.</p>
            <p>Note: If you just started the backend, products should load automatically.</p>
          </div>
        ) : (
          <div className="products-grid">
            {featuredProducts.map((product) => (
              <div key={product.id} className="product-card">
                <LazyImage
                  src={product.imageUrl || 'https://via.placeholder.com/200'}
                  alt={product.name}
                  className="product-image"
                />
                <h3>{product.name}</h3>
                <p className="product-price">₹{product.price}</p>
                <Link to={`/products/${product.id}`} className="btn btn-primary">
                  View Details
                </Link>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default Home;

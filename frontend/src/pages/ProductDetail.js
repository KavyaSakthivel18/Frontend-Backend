import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { fetchProductById } from '../store/slices/productSlice';
import { addToCart, fetchCart } from '../store/slices/cartSlice';
import LoadingSpinner from '../components/LoadingSpinner';
import LazyImage from '../components/LazyImage';
import './ProductDetail.css';

const ProductDetail = () => {
  const { id } = useParams();
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { currentProduct, loading } = useSelector((state) => state.products);
  const { loading: cartLoading, error: cartError } = useSelector((state) => state.cart);
  const isAuthenticated = useSelector((state) => state.auth.isAuthenticated);
  const [quantity, setQuantity] = useState(1);
  const [addToCartMessage, setAddToCartMessage] = useState('');

  useEffect(() => {
    dispatch(fetchProductById(id));
  }, [dispatch, id]);

  const handleAddToCart = async () => {
    if (!isAuthenticated) {
      navigate('/login');
      return;
    }
    if (!currentProduct || currentProduct.stockQuantity === 0) {
      setAddToCartMessage('Product is out of stock');
      setTimeout(() => setAddToCartMessage(''), 3000);
      return;
    }
    setAddToCartMessage('');
    try {
      const result = await dispatch(addToCart({
        productId: currentProduct.id,
        quantity: quantity,
      })).unwrap();
      if (result) {
        setAddToCartMessage('Product added to cart successfully!');
        setTimeout(() => setAddToCartMessage(''), 3000);
        // Refresh cart to update count in navbar
        dispatch(fetchCart());
      }
    } catch (error) {
      const errorMsg = error || 'Failed to add product to cart';
      setAddToCartMessage(errorMsg);
      setTimeout(() => setAddToCartMessage(''), 5000);
    }
  };

  if (loading || !currentProduct) {
    return <LoadingSpinner />;
  }

  return (
    <div className="container">
      <div className="product-detail">
        <div className="product-detail-image">
          <LazyImage
            src={currentProduct.imageUrl || 'https://via.placeholder.com/400'}
            alt={currentProduct.name}
            className="product-detail-img"
          />
        </div>
        <div className="product-detail-info">
          <h1>{currentProduct.name}</h1>
          <p className="product-price">₹{currentProduct.price}</p>
          <p className="product-description">{currentProduct.description}</p>
          <p className="product-category">Category: {currentProduct.category}</p>
          <p className="product-stock">
            {currentProduct.stockQuantity > 0
              ? `In Stock (${currentProduct.stockQuantity} available)`
              : 'Out of Stock'}
          </p>
          <div className="quantity-selector">
            <label>Quantity:</label>
            <input
              type="number"
              min="1"
              max={currentProduct.stockQuantity}
              value={quantity}
              onChange={(e) => setQuantity(parseInt(e.target.value) || 1)}
            />
          </div>
          <button
            onClick={handleAddToCart}
            disabled={currentProduct.stockQuantity === 0 || cartLoading}
            className="btn btn-primary"
          >
            {cartLoading ? 'Adding...' : 'Add to Cart'}
          </button>
          {addToCartMessage && (
            <div className={addToCartMessage.includes('Failed') || addToCartMessage.includes('out of stock') ? 'error-message' : 'success-message'}>
              {addToCartMessage}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default ProductDetail;

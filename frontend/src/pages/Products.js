import React, { useEffect, useState, useRef, useCallback } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { Link } from 'react-router-dom';
import { fetchProducts, searchProducts, fetchProductsByCategory } from '../store/slices/productSlice';
import LoadingSpinner from '../components/LoadingSpinner';
import LazyImage from '../components/LazyImage';
import './Products.css';

const Products = () => {
  const dispatch = useDispatch();
  const { products, loading } = useSelector((state) => state.products);
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedCategory, setSelectedCategory] = useState('');
  const [displayedProducts, setDisplayedProducts] = useState([]);
  const [page, setPage] = useState(1);
  const [hasMore, setHasMore] = useState(true);
  const observerRef = useRef();
  const loadingRef = useRef();

  const productsPerPage = 4; // 4 products per row

  useEffect(() => {
    if (selectedCategory) {
      dispatch(fetchProductsByCategory(selectedCategory));
    } else if (!searchTerm) {
      dispatch(fetchProducts());
    }
    setPage(1);
    setDisplayedProducts([]);
  }, [dispatch, selectedCategory]);
  
  useEffect(() => {
    if (searchTerm) {
      setPage(1);
      setDisplayedProducts([]);
    }
  }, [searchTerm]);

  useEffect(() => {
    if (products.length > 0) {
      const endIndex = page * productsPerPage;
      const newProducts = products.slice(0, endIndex);
      setDisplayedProducts(newProducts);
      setHasMore(endIndex < products.length);
    } else {
      setDisplayedProducts([]);
      setHasMore(false);
    }
    // Reset observer when products change
    if (observerRef.current) {
      observerRef.current.disconnect();
    }
  }, [products, page, productsPerPage]);

  const lastProductElementRef = useCallback((node) => {
    if (loading) return;
    if (observerRef.current) observerRef.current.disconnect();
    observerRef.current = new IntersectionObserver((entries) => {
      if (entries[0].isIntersecting && hasMore && !loading) {
        setPage((prevPage) => prevPage + 1);
      }
    }, {
      rootMargin: '100px', // Start loading 100px before reaching the bottom
    });
    if (node) observerRef.current.observe(node);
  }, [loading, hasMore]);

  const handleSearch = (e) => {
    e.preventDefault();
    if (searchTerm.trim()) {
      dispatch(searchProducts(searchTerm));
      setPage(1);
      setDisplayedProducts([]);
      setSelectedCategory(''); // Reset category when searching
    } else {
      // If search is cleared, fetch all products
      dispatch(fetchProducts());
      setPage(1);
      setDisplayedProducts([]);
    }
  };

  const categories = ['Electronics', 'Clothing', 'Books', 'Home', 'Sports', 'Toys'];

  return (
    <div className="container">
      <h1>Products</h1>
      <div className="products-filters">
        <form onSubmit={handleSearch} className="search-form">
          <input
            type="text"
            placeholder="Search products..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            className="search-input"
          />
          <button type="submit" className="btn btn-primary">
            Search
          </button>
        </form>
        <div className="category-filters">
          <button
            onClick={() => setSelectedCategory('')}
            className={selectedCategory === '' ? 'btn btn-primary' : 'btn btn-secondary'}
          >
            All
          </button>
          {categories.map((category) => (
            <button
              key={category}
              onClick={() => setSelectedCategory(category)}
              className={selectedCategory === category ? 'btn btn-primary' : 'btn btn-secondary'}
            >
              {category}
            </button>
          ))}
        </div>
      </div>
      {loading && displayedProducts.length === 0 ? (
        <LoadingSpinner />
      ) : (
        <>
          <div className="products-grid">
            {displayedProducts.length > 0 ? (
              displayedProducts.map((product, index) => (
                <div
                  key={product.id}
                  ref={index === displayedProducts.length - 1 ? lastProductElementRef : null}
                  className="product-card"
                >
                  <LazyImage
                    src={product.imageUrl || 'https://via.placeholder.com/200'}
                    alt={product.name}
                    className="product-image"
                  />
                  <h3>{product.name}</h3>
                  <p className="product-price">₹{product.price}</p>
                  <p className="product-category">{product.category}</p>
                  <Link to={`/products/${product.id}`} className="btn btn-primary">
                    View Details
                  </Link>
                </div>
              ))
            ) : (
              <p>No products found.</p>
            )}
          </div>
          {loading && displayedProducts.length > 0 && (
            <div ref={loadingRef} className="loading-more">
              <LoadingSpinner />
            </div>
          )}
        </>
      )}
    </div>
  );
};

export default Products;

import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate, Link } from 'react-router-dom';
import LoginPage from './pages/LoginPage';
import ProductList from './components/ProductList';
import OrderList from './components/OrderList';
import OrderDetails from './components/OrderDetails';
import ProductForm from './components/ProductForm';
import ProductListPage from './pages/ProductListPage';
import ProductFormPage from './pages/ProductFormPage';
import OrderListPage from './pages/OrderListPage';
import OrderDetailsPage from './pages/OrderDetailsPage';
import './App.css';
function App() {
    const [view, setView] = useState('products');
    const [selectedOrderId, setSelectedOrderId] = useState(null);
    const [creatingProduct, setCreatingProduct] = useState(false);
    const [isLoggedIn, setIsLoggedIn] = useState(false); // <-- NEW
    const handleViewOrder = (id) => {
        setSelectedOrderId(id);
        setView('orderDetails');
    };
    const handleBackToOrders = () => {
        setSelectedOrderId(null);
        setView('orders');
    };
    const handleCreateProduct = () => {
        setCreatingProduct(true);
    };
    const handleProductSaved = () => {
        setCreatingProduct(false);
        setView('products');
    };
    return (
        <Router>
            {!isLoggedIn ? (
                <Routes>
                    <Route path="*" element={<LoginPage onLogin={() => setIsLoggedIn(true)} />} />
                </Routes>
            ) : (
                <>
                    <div>
                        <nav className="navbar">
                            <h1 className="logo">E-Commerce Admin</h1>
                            <div className="nav-links">
                                <Link to="/products" className="btn">Products</Link>
                                <Link to="/orders" className="btn">Orders</Link>
                                <button
                                    className="btn"
                                    onClick={() => setIsLoggedIn(false)}
                                >
                                    Logout
                                </button>
                            </div>
                        </nav>
                        <div className="container">
                            {view === 'products' && creatingProduct && (
                                <ProductForm
                                    onSave={handleProductSaved}
                                    onCancel={() => setCreatingProduct(false)}
                                />
                            )}
                            {view === 'orders' && !selectedOrderId && (
                                <>
                                    <OrderList onViewOrder={handleViewOrder} />
                                    <OrderListPage />
                                </>
                            )}
                            {view === 'orderDetails' && selectedOrderId && (
                                <OrderDetails
                                    orderId={selectedOrderId}
                                    onBack={handleBackToOrders}
                                />
                            )}
                        </div>
                    </div>
                    <div className="container">
                        <Routes>
                            <Route path="/" element={<Navigate to="/products" />} />
                            <Route path="/products" element={<ProductListPage />} />
                            <Route path="/products/new" element={<ProductFormPage />} />
                            <Route path="/products/edit/:id" element={<ProductFormPage />} />
                            <Route path="/orders" element={<OrderListPage />} />
                            <Route path="/orders/:id" element={<OrderDetailsPage />} />
                        </Routes>
                    </div>
                </>
            )}
        </Router>
    );
}
export default App;


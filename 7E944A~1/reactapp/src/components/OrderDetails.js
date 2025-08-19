import React, { useState, useEffect } from 'react';
import * as api from '../utils/api';
export default function OrderDetails({ orderId, onBack }) {
    const [order, setOrder] = useState(null);
    const [status, setStatus] = useState('');
    const [message, setMessage] = useState('');
    const [error, setError] = useState('');
    useEffect(() => {
        async function fetchOrder() {
            try {
                const data = await api.getOrderById(orderId);
                setOrder(data);
                setStatus(data.status);
            } catch (err) {
                setError(err.message || 'Error loading order');
            }
        }
        fetchOrder();
    }, [orderId]);
    async function handleSave() {
        try {
            await api.updateOrderStatus(orderId, status);
            setMessage('Status updated');
        } catch (err) {
            setError(err.message || 'Error updating status');
        }
    }
    if (error) {
        return <div>{error}</div>;
    }
    if (!order) {
        return <div>Loading...</div>;
    }
    return (
        <div>
            <h2>Order Details</h2>
            {message && <div>{message}</div>}
            <p>{order.customerName}</p>
            <p>{order.customerEmail}</p>
            <label htmlFor="status-select">Order Status:</label>
            <select
                id="status-select"
                aria-label="Order Status:"
                value={status}
                onChange={(e) => setStatus(e.target.value)}
            >
                <option value="PENDING">PENDING</option>
                <option value="SHIPPED">SHIPPED</option>
                <option value="DELIVERED">DELIVERED</option>
            </select>
            <button onClick={handleSave}>Save</button>
            <table>
                <thead>
                    <tr>
                        <th>Product</th>
                        <th>Qty</th>
                        <th>Price</th>
                    </tr>
                </thead>
                <tbody>
                    {order.orderItems.map((item) => (
                        <tr key={item.id}>
                            <td>{item.product.name}</td>
                            <td>{item.quantity}</td>
                            <td>${item.priceAtPurchase.toFixed(2)}</td>
                        </tr>
                    ))}
                </tbody>
            </table>      
            <p>Total Amount : </p>
            <p>${order.totalAmount.toFixed(2)}</p>
            <button onClick={onBack}>Back to Orders</button>
        </div>
    );
}

import React, { useEffect, useState } from 'react';
import * as api from '../utils/api';
export default function OrderList({ onViewOrder }) {
    const [orders, setOrders] = useState([]);
    const [page, setPage] = useState(1);
    const [error, setError] = useState('');
    const pageSize = 10; // Updated from 5 to 10
    useEffect(() => {
        let isMounted = true;
        api.fetchOrders()
            .then(data => {
                if (isMounted) {
                    setOrders(data);
                }
            })
            .catch(err => {
                if (isMounted) {
                    setError(err.message || 'Failed to load orders');
                }
            });
        return () => {
            isMounted = false;
        };
    }, []);
    if (error) {
        return <div>{error}</div>;
    }
    const totalPages = Math.ceil(orders.length / pageSize);
    const startIndex = (page - 1) * pageSize;
    const currentOrders = orders.slice(startIndex, startIndex + pageSize);
    return (
        <div>
            <h2>Orders</h2>
            <table>
                <thead>
                    <tr>
                        <th>Customer</th>
                        <th>Total</th>
                        <th>Status</th>
                        <th>Date</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {currentOrders.map(order => (
                        <tr key={order.id}>
                            <td>{order.customerName}</td>
                            <td>${order.totalAmount.toFixed(2)}</td> {/* Changed ₹ to $ */}
                            <td>{order.status}</td>
                            <td>{new Date(order.orderDate).toLocaleString()}</td>
                            <td>
                                <button
                                    data-testid={`view-button-${order.id}`}
                                    onClick={() => onViewOrder(order.id)}
                                >
                                    View Details
                                </button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
            {totalPages > 1 && (
                <div>
                    <button
                        data-testid="page-prev"
                        onClick={() => setPage(p => Math.max(1, p - 1))}
                        disabled={page === 1}
                    >
                        prev
                    </button>
                    <span>{`Page ${page} of ${totalPages}`}</span>
                    <button
                        data-testid="page-next"
                        onClick={() => setPage(p => Math.min(totalPages, p + 1))}
                        disabled={page === totalPages}
                    >
                        next
                    </button>
                </div>
            )}
        </div>
    );
}

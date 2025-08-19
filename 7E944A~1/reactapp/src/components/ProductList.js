import React, { useEffect, useState } from 'react';
import { fetchProducts, deleteProduct } from '../utils/api'; // combined imports
export default function ProductList({ onEdit, onDelete }) {
    const [products, setProducts] = useState([]);
    const [error, setError] = useState('');
    const [page, setPage] = useState(1);
    const [totalPages, setTotalPages] = useState(1);
    const [loading, setLoading] = useState(true);
    const PRODUCTS_PER_PAGE = 5;
    useEffect(() => {
        fetchProductList();
    }, [page]);
    const fetchProductList = async () => {
        setLoading(true);
        setError('');
        try {
            const allProducts = await fetchProducts();
            setTotalPages(Math.ceil(allProducts.length / PRODUCTS_PER_PAGE));
            const start = (page - 1) * PRODUCTS_PER_PAGE;
            const paginated = allProducts.slice(start, start + PRODUCTS_PER_PAGE);
            setProducts(paginated);
        } catch (err) {
            setError('Failed to load products.');
        } finally {
            setLoading(false);
        }
    };
    const handlePrevious = () => {
        if (page > 1) setPage(page - 1);
    };
    const handleNext = () => {
        if (page < totalPages) setPage(page + 1);
    };
    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this product?')) {
            try {
                await deleteProduct(id);
                fetchProductList();
            } catch (err) {
                setError('Failed to delete product.');
            }
        }
    };
    if (loading) return <div>Loading...</div>;
    if (error) return <div role="alert">{error}</div>;
    if (products.length === 0) return <div>No products found.</div>;
    return (
        <div>
            <h2>Product List</h2>
            <table role="table" border="1">
                <thead>
                    <tr>
                        <th>Name</th><th>Price</th><th>Category</th><th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {products.map(prod => (
                        <tr key={prod.id}>
                            <td>{prod.name}</td>
                            <td>{prod.price}</td>
                            <td>{prod.category}</td>
                            <td>
                                <button onClick={() => onEdit(prod.id)}>Edit</button>&nbsp;&nbsp;&nbsp;&nbsp;
                                <button onClick={() => handleDelete(prod.id)}>Delete</button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
            <div><br/><br/>
                <button onClick={handlePrevious} disabled={page === 1}>Previous</button>&nbsp;&nbsp;&nbsp;&nbsp;
                <span>{`Page ${page} of ${totalPages}`}</span>&nbsp;&nbsp;&nbsp;&nbsp;
                <button onClick={handleNext} disabled={page === totalPages}>Next</button>
            </div>
        </div>
    );
}


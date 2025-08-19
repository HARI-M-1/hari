import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import ProductList from '../components/ProductList';
export default function ProductListPage() {
    const navigate = useNavigate();
    const handleEdit = (id) => {
        navigate(`/products/edit/${id}`);
    };
    return (
        <div>
            <Link to="/products/new" className="button-link">
                  Add New Product
                  </Link>
            <ProductList onEdit={handleEdit} />
        </div>
    );
}

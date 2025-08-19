import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import ProductForm from '../components/ProductForm';
import { getProductById, updateProduct, createProduct } from '../utils/api';
export default function ProductFormPage() {
    const { id } = useParams();
    const navigate = useNavigate();
    const [product, setProduct] = useState(null);
    useEffect(() => {
        if (id) {
            getProductById(id).then(setProduct);
        }
    }, [id]);
    const handleSave = async (formData) => {
        if (id) {
            await updateProduct(id, formData);
        } else {
            await createProduct(formData);
        }
        navigate('/products');
    };
    if (id && !product) return <div>Loading...</div>;
    return (
        <ProductForm
        initialData={product}
        onSave={handleSave}
        onCancel={() => navigate('/products')}
        />
    );
}

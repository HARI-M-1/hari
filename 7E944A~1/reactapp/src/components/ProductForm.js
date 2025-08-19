import React, { useState, useEffect } from 'react';
import { createProduct } from '../utils/api'; // ✅ make sure this is here
export default function ProductForm({ initialData, onSave, onCancel }) {
    const [form, setForm] = useState({
        name: '',
        description: '',
        price: '',
        category: '',
        stockQuantity: '',
        imageUrl: ''
    });
    const [error, setError] = useState('');
    useEffect(() => {
        if (initialData) {
            setForm({
                ...initialData,
                price: initialData.price != null ? initialData.price.toString() : '',
                stockQuantity:
                    initialData.stockQuantity != null
                        ? initialData.stockQuantity.toString()
                        : ''
            });
        }
    }, [initialData]);
    const handleChange = (e) => {
        const { name, value } = e.target;
        setForm((prev) => ({ ...prev, [name]: value }));
    };
    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        try {
            const payload = {
                ...form,
                price: form.price === '' ? null : parseFloat(form.price),
                stockQuantity:
                    form.stockQuantity === '' ? null : parseInt(form.stockQuantity, 10)
            };
            const result = await createProduct(payload);
            if (onSave) onSave(result);
        } catch (err) {
            setError('Invalid product data');
        }
    };
    const handleSaveClick = async () => {
        setError('');
        try {
            const data = {
                ...form,
                price: parseFloat(form.price),
                stockQuantity: parseInt(form.stockQuantity, 10)
            };
            console.log(data);
            const result = await createProduct(data);
            onSave(result);
        } catch (err) {
            setError(err.message || 'Failed to create product');
        }
    };
    const isFormValid =
        form.name &&
        form.description &&
        form.price !== '' &&
        form.category &&
        form.stockQuantity !== '' &&
        form.imageUrl;
    return (
        <form onSubmit={handleSubmit}>
            <h2>{initialData ? 'Edit Product' : 'Add Product'}</h2>
            {error && <div>{error}</div>}
            <div>
                <label>
                    Name:
                    <input
                        name="name"
                        data-testid="name-input"
                        value={form.name}
                        onChange={handleChange}
                    />
                </label>
            </div>
            <div>
                <label>
                    Description:
                    <input
                        name="description"
                        data-testid="description-input"
                        value={form.description}
                        onChange={handleChange}
                    />
                </label>
            </div>
            <div>
                <label>
                    Price:
                    <input
                        type="number"
                        name="price"
                        data-testid="price-input"
                        value={form.price}
                        onChange={handleChange}
                    />
                </label>
            </div>
            <div>
                <label>
                    Category:
                    <input
                        name="category"
                        data-testid="category-input"
                        value={form.category}
                        onChange={handleChange}
                    />
                </label>
            </div>
            <div>
                <label>
                    Stock Quantity:
                    <input
                        type="number"
                        name="stockQuantity"
                        data-testid="stockQuantity-input"
                        value={form.stockQuantity}
                        onChange={handleChange}
                    />
                </label>
            </div>
            <div>
                <label>
                    Image URL:
                    <input
                        name="imageUrl"
                        data-testid="imageUrl-input"
                        value={form.imageUrl}
                        onChange={handleChange}
                    />
                </label>
            </div>
            <br />
            <button
                data-testid="form-save"
                type="submit"
                disabled={!isFormValid}
            >
                {initialData ? 'Update' : 'Create'}
            </button>
            &nbsp;
            <button type="button" onClick={handleSaveClick}>
                Save
            </button>
            &nbsp;
            <button type="button" onClick={onCancel}>
                Cancel
            </button>
        </form>
    );
}

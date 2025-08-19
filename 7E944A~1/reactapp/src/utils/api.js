const API_URL = 'https://8080-efaefacbccfcfbfbbecccacdebffbedece.premiumproject.examly.io';

async function handleResponse(res, actionDesc) {
    if (!res.ok) {
        const txt = await res.text();
        throw new Error(`${actionDesc} failed: ${txt || res.statusText}`);
    }
    if (res.status === 204) return null;
    const text = await res.text();
    return text ? JSON.parse(text) : null;
}
export async function adminLogin(credentials) {
    const res = await axios.post(`${API_URL}/admin/login`, credentials);
    return res.data;
}
export async function fetchProducts() {
    const res = await fetch(`${API_URL}/api/products`);
    return handleResponse(res, 'Fetch products');
}
export async function getProductById(id) {
    const res = await fetch(`${API_URL}/api/products/${id}`);
    if (!res.ok) {
        const text = await res.text();
        throw new Error(`Fetch product by id failed: ${text || res.statusText}`);
    }
    return res.json();
}
export async function createProduct(data) {
    const payload = {
        name: (data.name ?? '').trim(),
        description: (data.description ?? '').trim(),
        price: data.price === '' || data.price == null ? null : Number(data.price),
        category: (data.category ?? '').trim(),
        stockQuantity: data.stockQuantity != null ? Number(data.stockQuantity) : null,
        imageUrl: (data.imageUrl ?? '').trim()
    };
    const res = await fetch(`${API_URL}/api/products`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });
    return handleResponse(res, 'Create product');
}
export async function updateProduct(id, data) {
    const payload = {
        name: (data.name ?? '').trim(),
        description: (data.description ?? '').trim(),
        price: data.price === '' || data.price == null ? null : Number(data.price),
        category: (data.category ?? '').trim(),
        stockQuantity: data.stockQuantity != null ? Number(data.stockQuantity) : null,
        imageUrl: (data.imageUrl ?? '').trim()
    };
    const res = await fetch(`${API_URL}/api/products/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });
    return handleResponse(res, 'Update product');
}
export async function deleteProduct(id) {
    const res = await fetch(`${API_URL}/api/products/${id}`, { method: 'DELETE' });
    return handleResponse(res, 'Delete product');
}
export async function fetchOrders() {
    const res = await fetch(`${API_URL}/api/orders`);
    return handleResponse(res, 'Fetch orders');
}
export async function getOrderById(id) {
    const res = await fetch(`${API_URL}/api/orders/${id}`);
    return handleResponse(res, 'Fetch order');
}

export async function updateOrderStatus(id, status) {
    const res = await fetch(`${API_URL}/api/orders/${id}/status`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ status })
    });
    return handleResponse(res, 'Update order status');
}

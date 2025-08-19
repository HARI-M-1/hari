import React, { useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import OrderDetails from '../components/OrderDetails';
export default function OrderDetailsPage() {
    const { id } = useParams();
    const navigate = useNavigate();
    const handleBack = () => {
        navigate('/orders');
    };
    return (
        <div>
            <OrderDetails orderId={id} onBack={handleBack} />
        </div>
    );
}

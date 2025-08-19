import React, { useState } from 'react';
import OrderList from '../components/OrderList';
import OrderDetails from '../components/OrderDetails';
export default function OrderListPage() {
    const [selectedOrderId, setSelectedOrderId] = useState(null);
    const handleViewOrder = (id) => {
       setSelectedOrderId(id);
    };
    const handleBack = () => {
        setSelectedOrderId(null);
    };
    return (
        <div>
            {!selectedOrderId && <OrderList onViewOrder={handleViewOrder} />}
            {selectedOrderId && <OrderDetails orderId={selectedOrderId} onBack={handleBack} />}
        </div>
    );
}

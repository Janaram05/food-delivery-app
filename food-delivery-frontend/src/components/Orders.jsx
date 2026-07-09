import { useEffect, useState } from "react";
import axios from "axios";
import "./Orders.css";

function Orders() {
  const [orders, setOrders] = useState([]);
  const [orderItems, setOrderItems] = useState({});
  const [expandedOrders, setExpandedOrders] = useState({});

  useEffect(() => {
    axios
      .get(`${import.meta.env.VITE_API_URL}/OrdersServlet`, {
        withCredentials: true,
      })
      .then((res) => {
        setOrders(res.data);
      })
      .catch((err) => {
        console.log(err);
      });
  }, []);

  const viewDetails = (orderId) => {
    if (expandedOrders[orderId]) {
      setExpandedOrders((prev) => ({
        ...prev,
        [orderId]: false,
      }));
      return;
    }

    if (orderItems[orderId]) {
      setExpandedOrders((prev) => ({
        ...prev,
        [orderId]: true,
      }));
      return;
    }

    axios
      .get(`${import.meta.env.VITE_API_URL}/GetOrderItemsServlet`, {
        params: { orderId },
        withCredentials: true,
      })
      .then((res) => {
        setOrderItems((prev) => ({
          ...prev,
          [orderId]: res.data,
        }));

        setExpandedOrders((prev) => ({
          ...prev,
          [orderId]: true,
        }));
      })
      .catch((err) => console.log(err));
  };

  return (
    <div className="orders-container">
      <h1>My Orders</h1>

      {orders.length === 0 ? (
        <div className="empty-orders">
          <h2>No orders yet</h2>
          <p>Once you place an order, it'll show up here.</p>
        </div>
      ) : (
        orders.map((order) => (
          <div className="order-card" key={order.orderId}>
            <div className="ticket-notch" />
            <div className="order-header">
              <h2>Order #{order.orderId}</h2>

              <span className={`status ${order.status}`}>{order.status}</span>
            </div>

            <div className="order-meta">
              <p>
                <b>Payment</b> {order.paymentMethod}
              </p>

              <p>
                <b>Total</b> ₹{order.totalAmount}
              </p>

              <p>
                <b>Date</b> {order.orderDate}
              </p>
            </div>

            <button
              className="view-btn"
              onClick={() => viewDetails(order.orderId)}
            >
              {expandedOrders[order.orderId] ? "Hide Details" : "View Details"}
            </button>

            {expandedOrders[order.orderId] &&
              orderItems[order.orderId] &&
              orderItems[order.orderId].map((item) => (
                <div className="order-item-card" key={item.orderItemId}>
                  <img
                    src={item.imagePath}
                    alt={item.itemsName}
                    className="order-item-img"
                  />

                  <div className="order-item-info">
                    <h4>{item.itemsName}</h4>

                    <p>
                      Qty {item.quantity} · ₹{item.price} each
                    </p>

                    <p className="order-item-total">₹{item.itemtotal}</p>
                  </div>
                </div>
              ))}
          </div>
        ))
      )}
    </div>
  );
}

export default Orders;

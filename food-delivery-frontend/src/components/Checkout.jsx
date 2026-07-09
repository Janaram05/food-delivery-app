import { useEffect, useState } from "react";
import axios from "axios";
import "./Checkout.css";
import { useNavigate } from "react-router-dom";
import OrderSuccess from "./OrderSuccess";

function Checkout() {
  const navigate = useNavigate();

  const [user, setUser] = useState({});
  const [cartItems, setCartItems] = useState([]);
  const [paymentMethod, setPaymentMethod] = useState("cash");
  const [orderPlaced, setOrderPlaced] = useState(false);
  // Load User Details
  useEffect(() => {
    axios
      .get(`${import.meta.env.VITE_API_URL}/ProfileServlet`, {
        withCredentials: true,
      })
      .then((res) => {
        setUser(res.data);
      });
  }, []);

  // Load Cart
  useEffect(() => {
    axios
      .get(`${import.meta.env.VITE_API_URL}/CartServlet`, {
        withCredentials: true,
      })
      .then((res) => {
        setCartItems(res.data);
      });
  }, []);

  const total = cartItems.reduce(
    (sum, item) => sum + item.price * item.quantity,
    0,
  );

  const confirmOrder = () => {
    axios
      .post(
        `${import.meta.env.VITE_API_URL}/UpdateProfileServlet`,

        new URLSearchParams({
          userName: user.userName,
          email: user.email,
          address: user.address,
        }),

        {
          withCredentials: true,
        },
      )

      .then((res) => {
        console.log("Profile Updated");

        // After profile update => place order
        return axios.post(
          `${import.meta.env.VITE_API_URL}/PlaceOrderServlet`,

          new URLSearchParams({
            paymentMethod: paymentMethod,
          }),

          {
            withCredentials: true,
          },
        );
      })

      .then((res) => {
        if (res.data === "SUCCESS") {
          setOrderPlaced(true);
        }
      })

      .catch((err) => {
        console.log(err);
      });
  };

  if (orderPlaced) {
    return(
        <>
        
        <OrderSuccess />;
        </>
    )
  } else {
    return (
      <div className="checkout-container">
        <h1>Checkout</h1>

        <div className="checkout-grid">
          <div className="checkout-forms">
            <div className="checkout-card">
              <h2>Delivery Details</h2>

              <label>Name</label>
              <input
                type="text"
                value={user.userName || ""}
                onChange={(e) => setUser({ ...user, userName: e.target.value })}
              />

              <label>Email</label>
              <input
                type="email"
                value={user.email || ""}
                onChange={(e) => setUser({ ...user, email: e.target.value })}
              />

              <label>Address</label>
              <textarea
                value={user.address || ""}
                onChange={(e) => setUser({ ...user, address: e.target.value })}
              ></textarea>
            </div>

            <div className="checkout-card">
              <h2>Payment Method</h2>

              <label className="radio-row">
                <input
                  type="radio"
                  value="cash"
                  checked={paymentMethod === "cash"}
                  onChange={(e) => setPaymentMethod(e.target.value)}
                />
                Cash On Delivery
              </label>

              <label className="radio-row">
                <input
                  type="radio"
                  value="upi"
                  checked={paymentMethod === "upi"}
                  onChange={(e) => setPaymentMethod(e.target.value)}
                />
                UPI
              </label>
            </div>
          </div>

          <div className="receipt checkout-receipt">
            <div className="receipt-head">
              <span className="receipt-label">Order Summary</span>
              <span className="receipt-count">{cartItems.length} item(s)</span>
            </div>

            {cartItems.map((item) => (
              <div className="summary-item" key={item.cartId}>
                <span>
                  {item.itemName} × {item.quantity}
                </span>

                <span>₹{item.price * item.quantity}</span>
              </div>
            ))}

            <div className="receipt-divider" />

            <div className="cart-total">
              <span>Total</span>
              <h2>₹{total}</h2>
            </div>

            <button className="confirm-btn" onClick={confirmOrder}>
              Confirm Order
            </button>
          </div>
        </div>
      </div>
    );
  }
}

export default Checkout;

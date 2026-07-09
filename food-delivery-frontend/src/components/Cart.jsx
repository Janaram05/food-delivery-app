import { useEffect, useState } from "react";
import axios from "axios";
import "./Cart.css";
import { useNavigate } from "react-router-dom";

function Cart() {
  const [cartItems, setCartItems] = useState([]);
  const navigate = useNavigate();
  const restaurentId = localStorage.getItem("restaurentId");

  useEffect(() => {
    axios
      .get(`${import.meta.env.VITE_API_URL}/CartServlet`, {
        withCredentials: true,
      })
      .then((res) => {
        console.log(res.data);
        setCartItems(res.data);
      })
      .catch((err) => {
        console.log(err);
      });
  }, []);

  const updateQuantity = (cartId, quantity) => {
    if (quantity < 1) return;

    axios
      .post(
        `${import.meta.env.VITE_API_URL}UpdateServlet`,

        new URLSearchParams({
          cartId,
          quantity,
        }),
      )
      .then(() => {
        setCartItems(
          cartItems.map((item) =>
            item.cartId === cartId ? { ...item, quantity } : item,
          ),
        );
      })
      .catch((err) => {
        console.log(err);
      });
  };
  const removeItem = (cartId) => {
    axios
      .post(
        `${import.meta.env.VITE_API_URL}/DeleteServlet`,

        new URLSearchParams({
          cartId,
        }),
      )
      .then(() => {
        setCartItems(cartItems.filter((item) => item.cartId !== cartId));
      })
      .catch((err) => console.log(err));
  };

 

  const total = cartItems.reduce(
    (sum, item) => sum + item.price * item.quantity,
    0,
  );

  return (
    <div className="cart-page">
      <h1 className="cart-title">My Cart</h1>

      {cartItems.length === 0 ? (
        <div className="empty-cart-card">
          <p className="empty-cart">Your cart is empty</p>
          <button
            className="place-order-btn"
            onClick={() => navigate("/restaurent")}
          >
            Browse Restaurants
          </button>
        </div>
      ) : (
        <div className="receipt">
          <div className="receipt-head">
            <span className="receipt-label">Order Ticket</span>
            <span className="receipt-count">{cartItems.length} item(s)</span>
          </div>

          {cartItems.map((item, index) => (
            <div className="cart-item" key={index}>
              <img
                src={item.imagePath}
                alt={item.itemsName}
                className="order-item-img"
              />

              <div className="item-details">
                <h3>{item.itemName}</h3>
                <p>₹{item.price} each</p>

                <div className="quantity-controls">
                  <button
                    className="qty-btn"
                    onClick={() =>
                      updateQuantity(item.cartId, item.quantity - 1)
                    }
                  >
                    -
                  </button>

                  <span className="qty-value">{item.quantity}</span>

                  <button
                    className="qty-btn"
                    onClick={() =>
                      updateQuantity(item.cartId, item.quantity + 1)
                    }
                  >
                    +
                  </button>
                </div>
              </div>

              <div className="item-right">
                <div className="item-price">₹{item.price * item.quantity}</div>

                <button
                  className="remove-btn"
                  onClick={() => removeItem(item.cartId)}
                >
                  Remove
                </button>
              </div>
            </div>
          ))}

          <div className="receipt-divider" />

          <div className="cart-total">
            <span>Total</span>
            <h2>₹{total}</h2>
          </div>

          <div className="cart-actions">
            <button
              className="add-more-btn"
              onClick={() => navigate(`/menu/${restaurentId}`)}
            >
              Add More Items
            </button>

            <button
              className="place-order-btn"
              onClick={() => navigate("/checkout")}
            >
              Checkout
            </button>
          </div>
        </div>
      )}
    </div>
  );
}

export default Cart;

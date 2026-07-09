import axios from "axios";
import { useEffect, useState } from "react";
import "./Menu.css";
import { useNavigate, useParams } from "react-router-dom";

function Menu() {
  const [menus, setMenus] = useState([]);
  const { id } = useParams();

  useEffect(() => {
    localStorage.setItem("restaurentId", id);
  }, [id]);
  const navigate = useNavigate();
  useEffect(() => {
    console.log(
      `${import.meta.env.VITE_API_URL}/MenuServlet?restaurentId=${id}`,
    );
    axios
      .get(`${import.meta.env.VITE_API_URL}/MenuServlet?restaurentId=${id}`)
      .then((res) => {
        setMenus(res.data);
      })
      .catch((err) => {
        console.error(err);
      });
  }, []);

  const addToCart = (menuId) => {
    const formData = new URLSearchParams();

    formData.append("menuId", menuId);

    axios
      .post(`${import.meta.env.VITE_API_URL}/AddToCartServlet`, formData, {
        withCredentials: true,
      })
      .then((res) => {
        if (res.data === "Please Login First") {
          alert(res.data);
          navigate("/Login");
        }
        if (res.data === "ADDED") {
          alert("Successfully Added to Cart");
          return;
        }

        if (res.data === "DIFFERENT RESTAURENT") {
          const answer = window.confirm(
            "Your cart contains items from another restaurant.\n\nDo you want to clear the cart and add this item?",
          );

          if (answer) {
            replaceCart(menuId);
          }
        }
      })
      .catch((err) => {
        console.log(err);
      });
  };
  const replaceCart = (menuId) => {
    const formData = new URLSearchParams();

    formData.append("menuId", menuId);

    axios
      .post(`${import.meta.env.VITE_API_URL}/ReplaceCartServlet`, formData, {
        withCredentials: true,
      })
      .then((res) => {
        if (res.data === "SUCCESS") {
          alert("Cart Updated Successfully");
        }
      })
      .catch((err) => {
        console.log(err);
      });
  };
  return (
    <div className="menu-container">
      <h1 className="menu-title">The Menu</h1>

      {menus.length === 0 ? (
        <p className="empty-state">Loading the menu...</p>
      ) : (
        <div className="menu-grid">
          {menus.map((m) => (
            <div className="menu-card" key={m.menuId}>
              <img className="menu-image" src={m.ImagePath} alt={m.ItemsName} />

              <div className="menu-info">
                <span className="menu-category">{m.categroy}</span>
                <h2 className="menu-name">{m.ItemsName}</h2>

                <p className="menu-description">{m.Description}</p>

                <div className="menu-bottom">
                  <span className="menu-price">₹{m.price}</span>

                  <button
                    className="add-btn"
                    onClick={() => addToCart(m.menuId)}
                  >
                    Add To Cart
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default Menu;

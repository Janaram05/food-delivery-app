import { useState, useEffect } from "react";
import axios from "axios";
import "./Restaurent.css";
import NavBar from "./NavBar";
import { useNavigate } from "react-router-dom";

function Restaurent() {
  const [restaurents, setRestaurents] = useState([]);
  const [query, setQuery] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    axios
      .get(`${import.meta.env.VITE_API_URL}/callRestaurentServlet`)
      .then((res) => {
        setRestaurents(res.data);
      })
      .catch((error) => {
        console.error(error);
      });
  }, []);

  const filtered = restaurents.filter(
    (r) =>
      r.Name?.toLowerCase().includes(query.toLowerCase()) ||
      r.CuisineType?.toLowerCase().includes(query.toLowerCase()),
  );

  return (
    <>
      <div className="restaurant-hero">
        <span className="restaurant-hero-eyebrow">Where to today?</span>
        <h1>Pick a kitchen</h1>
      </div>

      <div className="search-container">
        <input
          type="text"
          placeholder="Search restaurants or cuisine..."
          className="search-bar"
          value={query}
          onChange={(e) => setQuery(e.target.value)}
        />
      </div>

      {restaurents.length === 0 ? (
        <p className="empty-state">
          No restaurants online right now — check back shortly.
        </p>
      ) : (
        <div className="restaurant-grid">
          {filtered.map((r) => (
            <div
              className="restaurant-card"
              key={r.RestaurentId}
              onClick={() => navigate(`/menu/${r.RestaurentId}`)}
            >
              <div className="restaurant-image-wrap">
                <img className="restaurant-image" src={r.ImagePath} alt={r.Name} />
                <span className="rating-stamp">★ {r.Rating}</span>
              </div>

              <div className="ticket-notch" />

              <div className="restaurant-info">
                <h2 className="restaurant-name">{r.Name}</h2>

                <p className="restaurant-cuisine">{r.CuisineType}</p>

                <p className="restaurant-address">📍 {r.Address}</p>

                <div className="restaurant-details">
                  <span className="delivery-time">🚚 {r.DeliveryTime} mins</span>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </>
  );
}
export default Restaurent;

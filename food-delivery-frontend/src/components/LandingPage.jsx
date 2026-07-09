import { useNavigate } from "react-router-dom";
import "./LandingPage.css";
import hero from "../assets/hero.png";

function LandingPage() {
  const navigate = useNavigate();

  return (
    <div className="landing-container">
      <img className="landing-hero-img" src={hero} alt="" aria-hidden="true" />
      <div className="landing-scrim" />

      <div className="landing-topbar">
        <span className="landing-logo">
          Dash<span className="landing-logo-dot">Bite</span>
        </span>
        <span className="landing-badge">Open &middot; 24/7</span>
      </div>

      <div className="overlay">
        <span className="eyebrow">Hungry? Order in minutes</span>
        <h1>
          Your next favorite
          <br />
          meal is on its way
        </h1>
        <p>
          Street stalls, local kitchens and neighborhood favorites — packed
          up hot and dropped at your door.
        </p>

        <div className="btn-group">
          <button className="register-btn" onClick={() => navigate("/register")}>
            Start Ordering
          </button>
          <button className="login-btn" onClick={() => navigate("/login")}>
            I already have an account
          </button>
        </div>

        <div className="landing-stats">
          <div>
            <strong>30 min</strong>
            <span>avg. delivery</span>
          </div>
          <div>
            <strong>500+</strong>
            <span>kitchens &amp; stalls</span>
          </div>
          <div>
            <strong>4.7 ★</strong>
            <span>average rating</span>
          </div>
        </div>
      </div>
    </div>
  );
}

export default LandingPage;

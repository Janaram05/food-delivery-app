import "./NavBar.css";
import { Link, useNavigate } from "react-router-dom";
import axios from "axios";

function NavBar() {
  const navigate = useNavigate();
  const logout = () => {
    axios
      .post(
        `${import.meta.env.VITE_API_URL}/LogoutServlet`,
        {},
        {
          withCredentials: true,
        },
      )
      .then((res) => {
        if (res.data === "SUCCESS") {
          navigate("/login");
        }
      })
      .catch((err) => console.log(err));
  };
  return (
    <nav className="navbar">
      <Link to="/restaurent" className="logo">
        Dash<span className="logo-dot">Bite</span>
      </Link>

      <div className="nav-links">
        <Link to="/restaurent">Home</Link>

        <Link to="/cart">Cart</Link>

        <Link to="/orders">Orders</Link>

        <Link to="/profile">Profile</Link>
        <button onClick={logout} className="logout-btn">
          Logout
        </button>
      </div>
    </nav>
  );
}
export default NavBar;

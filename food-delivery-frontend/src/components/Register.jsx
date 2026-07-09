import { useState } from "react";
import "./Register.css";
import axios from "axios";
import { Link, useNavigate } from "react-router-dom";
function Register() {
  const navigate = useNavigate();
  const [user, setUser] = useState({
    userName: "",
    email: "",
    password: "",
    address: "",
  });

  const handleChange = (e) => {
    setUser({
      ...user,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const formData = new FormData();

    formData.append("userName", user.userName);
    formData.append("email", user.email);
    formData.append("password", user.password);
    formData.append("address", user.address);

    axios
      .post(`${import.meta.env.VITE_API_URL}/RegisterServlet`, formData, {
        headers: {
          "Content-Type": "multipart/form-data",
        },
      })
      .then((res) => {
        if (res.data === "SUCCESS") {
          console.log(res.data);
          alert("Registration Successful");
          navigate("/Login");
        } else if (res.data === "Email_Already_Exists") {
          alert("Email_Already_Exists");
        }
      })
      .catch((err) => {
        console.log(err);
      });
  };

  return (
    <div className="register-container">
      <div className="register-card">
        <Link to="/" className="auth-logo">
          Dash<span className="auth-logo-dot">Bite</span>
        </Link>
        <h1>Create your account</h1>
        <p className="auth-subtitle">Join up and get your first order out the door.</p>

        <form onSubmit={handleSubmit}>
          <label>Username</label>
          <input
            type="text"
            name="userName"
            placeholder="What should we call you?"
            value={user.userName}
            onChange={handleChange}
            required
          />

          <label>Email</label>
          <input
            type="email"
            name="email"
            placeholder="you@example.com"
            value={user.email}
            onChange={handleChange}
            required
          />

          <label>Password</label>
          <input
            type="password"
            name="password"
            placeholder="Create a password"
            value={user.password}
            onChange={handleChange}
            required
          />

          <label>Delivery Address</label>
          <textarea
            name="address"
            placeholder="Where should we drop off your food?"
            value={user.address}
            onChange={handleChange}
            required
          />

          <button type="submit">Register</button>
        </form>

        <p className="auth-switch">
          Already have an account? <Link to="/login">Log in</Link>
        </p>
      </div>
    </div>
  );
}

export default Register;

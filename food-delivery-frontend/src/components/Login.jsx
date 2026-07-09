import { useState } from "react";
import "./Login.css";
import axios from "axios";
import { Link, useNavigate } from "react-router-dom";

function Login() {
  const navigate = useNavigate();
  const [loginData, setLoginData] = useState({
    email: "",
    password: "",
  });

  const handleChange = (e) => {
    setLoginData({
      ...loginData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    console.log(loginData);
    axios
      .post(
        `${import.meta.env.VITE_API_URL}/LoginServlet`,
        new URLSearchParams({
          email: loginData.email,
          password: loginData.password,
        }),
        {
          withCredentials: true,
        },
      )
      .then((res) => {
        if (res.data === "SUCCESS") {
          navigate("/restaurent", { replace: true });
        } else {
          alert("Invalid credentials");
        }
      })
      .catch((e) => {
        console.error(e);
      });
  };

  return (
    <div className="login-container">
      <form className="login-form" onSubmit={handleSubmit}>
        <Link to="/" className="auth-logo">
          Dash<span className="auth-logo-dot">Bite</span>
        </Link>
        <h2>Welcome back</h2>
        <p className="auth-subtitle">Log in to pick up where you left off.</p>

        <label>Email</label>
        <input
          name="email"
          type="email"
          placeholder="you@example.com"
          required
          onChange={handleChange}
        />

        <label>Password</label>
        <input
          name="password"
          type="password"
          placeholder="Enter your password"
          required
          onChange={handleChange}
        />

        <button type="submit">Login</button>

        <p className="auth-switch">
          New here? <Link to="/register">Create an account</Link>
        </p>
      </form>
    </div>
  );
}
export default Login;

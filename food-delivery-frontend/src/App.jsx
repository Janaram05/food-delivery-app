import Login from "./components/Login";
import Register from "./components/Register";
import LandingPage from "./components/LandingPage";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Restaurent from "./components/Restaurent";
import NavBar from "./components/NavBar";
import Menu from "./components/Menu";
import Cart from "./components/Cart";
import Layout from "./components/Layout";
import OrderSuccess from "./components/OrderSuccess";
import Profile from "./components/Profile";
import Checkout from "./components/Checkout";
import Orders from "./components/Orders";
function App() {
  return (
    <>
      

      <BrowserRouter>
        <Routes>
          <Route path="/" element={<LandingPage/>}/>
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route element={<Layout />}>
            <Route path="/restaurent" element={<Restaurent />} />
            <Route path="/menu/:id" element={<Menu />} />
            <Route path="/cart" element={<Cart />} />
            <Route path="/ordersuccess" element={<OrderSuccess />} />
            <Route path="/profile" element={<Profile />} />
            <Route path="/checkout" element={<Checkout/>}/>
            <Route path="/orders" element={<Orders/>}/>
          </Route>
        </Routes>
      </BrowserRouter>
    </>
  );
}

export default App;

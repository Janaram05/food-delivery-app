import { useNavigate } from "react-router-dom";
import "./OrderSuccess.css";

function OrderSuccess() {

    const navigate = useNavigate();

    return (

        <div className="success-container">

            <div className="success-card">

                <div className="success-stamp">Confirmed</div>

                <h1>Order placed</h1>

                <p>Your food is being prepared and packed up now.</p>

                <div className="success-eta">
                    <span>Estimated Delivery</span>
                    <h3>30 - 40 min</h3>
                </div>

                <button
                    onClick={() => navigate("/restaurent")}
                >
                    Back To Home
                </button>

            </div>

        </div>

    );

}

export default OrderSuccess;

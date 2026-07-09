import { useEffect, useState } from "react";
import axios from "axios";
import "./Profile.css";


function Profile() {
  const [user, setUser] = useState({});
  const [edit, setEdit] = useState(false);

  useEffect(() => {
    axios
      .get(`${import.meta.env.VITE_API_URL}/ProfileServlet`, {
        withCredentials: true,
      })
      .then((res) => {
        setUser(res.data);
      });
  }, []);

  const updateProfile = () => {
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
      .then(() => {
        alert("Profile Updated Successfully");
        setEdit(false);
      });
  };

  const initial = (user.userName || "?").trim().charAt(0).toUpperCase();

  return (
    <div className="profile-container">
      <div className="profile-card">
        <div className="profile-image">{initial}</div>

        <h2>My Profile</h2>
        <p className="profile-email-tag">{user.email}</p>

        <div className="profile-field">
          <label>Name</label>

          <input
            type="text"
            value={user.userName || ""}
            disabled={!edit}
            onChange={(e) =>
              setUser({
                ...user,
                userName: e.target.value,
              })
            }
          />
        </div>

        <div className="profile-field">
          <label>Email</label>

          <input
            type="email"
            value={user.email || ""}
            disabled={!edit}
            onChange={(e) =>
              setUser({
                ...user,
                email: e.target.value,
              })
            }
          />
        </div>

        <div className="profile-field">
          <label>Address</label>

          <textarea
            rows="4"
            value={user.address || ""}
            disabled={!edit}
            onChange={(e) =>
              setUser({
                ...user,
                address: e.target.value,
              })
            }
          />
        </div>

        {!edit ? (
          <button className="edit-btn" onClick={() => setEdit(true)}>
            Edit Profile
          </button>
        ) : (
          <button className="save-btn" onClick={updateProfile}>
            Save Changes
          </button>
        )}

      </div>
    </div>
  );
}

export default Profile;

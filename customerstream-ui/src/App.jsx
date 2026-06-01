import { useEffect, useState } from "react";
import { createProfile, getProfiles } from "./services/ProfileService";
import { getAnalytics } from "./services/analyticsService";
import "./App.css";

function App() {
  const [profiles, setProfiles] = useState([]);
  const [totalEvents, setTotalEvents] = useState(0);

  const [formData, setFormData] = useState({
    name: "",
    email: "",
    city: "",
  });

  const loadProfiles = async () => {
    try {
      const response = await getProfiles();
      setProfiles(response.data);
    } catch (error) {
      console.error("Profile Error:", error);
    }
  };

  const loadAnalytics = async () => {
    try {
      const response = await getAnalytics();
  
      console.log("SUCCESS");
      console.log("Analytics Data:", response.data);
  
      setTotalEvents(response.data);
    } catch (error) {
      console.error("ERROR");
      console.error(error);
    }
  };

  useEffect(() => {
    loadProfiles();
    loadAnalytics();
  }, []);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    await createProfile(formData);

    await loadProfiles();
    await loadAnalytics();

    setFormData({
      name: "",
      email: "",
      city: "",
    });
  };

  return (
    <div className="container">
      <h1>CustomerStream</h1>

      <form onSubmit={handleSubmit}>
        <input
          type="text"
          name="name"
          placeholder="Name"
          value={formData.name}
          onChange={handleChange}
          required
        />

        <input
          type="email"
          name="email"
          placeholder="Email"
          value={formData.email}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          name="city"
          placeholder="City"
          value={formData.city}
          onChange={handleChange}
          required
        />

        <button type="submit">Create Profile</button>
      </form>

      <hr />

      <h2>Total Events: {totalEvents}</h2>

      <h2>Profiles</h2>

      <table border="1">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>City</th>
          </tr>
        </thead>

        <tbody>
          {profiles.map((profile) => (
            <tr key={profile.id}>
              <td>{profile.id}</td>
              <td>{profile.name}</td>
              <td>{profile.email}</td>
              <td>{profile.city}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default App;
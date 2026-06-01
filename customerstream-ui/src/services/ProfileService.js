import axios from "axios";

const API_URL = "http://localhost:8081";

export const createProfile = (profile) =>
    axios.post(`${API_URL}/profiles`, profile);

export const getProfiles = () =>
    axios.get(`${API_URL}/profiles`);
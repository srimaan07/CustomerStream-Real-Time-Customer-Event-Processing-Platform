import axios from "axios";

const API_URL = "http://localhost:8082/analytics";

export const getAnalytics = () => {
  return axios.get(API_URL);
};
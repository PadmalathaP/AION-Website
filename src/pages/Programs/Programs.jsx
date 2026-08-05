import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8080/api", // Update this when backend shares the URL
  headers: {
    "Content-Type": "application/json",
  },
});

export default api;
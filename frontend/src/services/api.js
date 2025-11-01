import axios from 'axios';

// Create an axios instance configured for our Spring Boot backend
const api = axios.create({
  baseURL: 'http://localhost:8080/api', // The base URL of our backend
  headers: {
    'Content-Type': 'application/json',
  },
});

export default api;
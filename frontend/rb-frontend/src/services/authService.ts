// src/services/authService.ts
import api from './api';

export const login = async (username : String, password : String) => {
  const formData = new FormData();
  formData.append('username', username);
  formData.append('password', password);

  // Sending as multipart/form-data or application/x-www-form-urlencoded
  const response = await api.post('/api/auth/login', formData);
  return response.data;
};
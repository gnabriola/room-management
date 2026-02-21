// src/services/api.ts
import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080',
  withCredentials: true,
  headers: {
    'Content-Type': 'application/json'
  }
});

export default api;



/*
Students:
*gnabriola*
pass: 1111
*kowalski*
pass: hhhh

Admins:
*adminski1*
pass: pass
*/
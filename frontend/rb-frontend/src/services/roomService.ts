// src/services/roomService.js
import api from './api.ts';

export const addRoom = async (formData : any) => {
  
  const response = await api.post('/room', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  });
  return response.data;
};

export const getAllRooms = async () => {
  
  const response = await api.get('/rooms');
  return response.data;
};

export const bookRoom = async (rid : any) => {
  const response = await api.post('/book/room', { roomId : rid });
  return response.data;
}
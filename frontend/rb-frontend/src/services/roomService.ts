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

export const getAllBookings = async () => {
  const response = await api.get('/bookRecord/getAllOfUser');
  return response.data;
}

export const finishBooking = async () => {
  const response = await api.post('/bookRecord/finishBooking');
  return response.data;
}

export const getRoomById = async (rid : any) => {
  
  const response = await api.get('/room', { 
    params : {
      id : rid
    }
  });
  return response.data;
};

export const updateRoom = async (formData : any, facilities : String) => {
  
  const response = await api.put('/room', formData, {
    params: {
      facilities: facilities
    }
  });
  return response.data;
};

export const deleteRoom = async (roomId : Number) => {
  
  const response = await api.delete('/room', {
    params: {
      roomId: roomId
    }
  });
  return response.data;
};
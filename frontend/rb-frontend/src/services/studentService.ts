import api from './api.ts';

export const registerStudent = async (studentData: any) => {

  const response = await api.post('/student', studentData,);
  return response.data;
};

export const registerAdmin = async (adminData: any) => {

  const response = await api.post('/admin', adminData,);
  return response.data;
};
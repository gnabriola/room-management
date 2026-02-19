import api from './api.ts';

export const registerStudent = async (studentData: any) => {
  //const params = new URLSearchParams();
  
  // Map all keys to the params object
//   Object.keys(studentData).forEach(key => {
//     params.append(key, studentData[key]);
//   });

  const response = await api.post('/student', studentData, {
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' }
  });
  return response.data;
};
import api from './axiosConfig';

export const login = (data) => api.post('/api/auth/login', data);
export const register = (data) => api.post('/api/auth/register', data);
export const getProfile = () => api.get('/api/auth/profile');
export const getAllUsers = () => api.get('/api/auth/users');
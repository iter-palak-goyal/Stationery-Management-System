import api from './axiosConfig';

export const createRequest = (data) => api.post('/api/requests', data);

export const getMyRequests = (page = 0, size = 20) =>
  api.get(`/api/requests/my?page=${page}&size=${size}`);

export const getRequestById = (id) => api.get(`/api/requests/${id}`);

export const getAllRequests = (page = 0, size = 20, status = '') => {
  const statusParam = status ? `&status=${status}` : '';
  return api.get(`/api/requests?page=${page}&size=${size}${statusParam}`);
};

export const updateRequestStatus = (id, data) =>
  api.put(`/api/requests/${id}/status`, data);
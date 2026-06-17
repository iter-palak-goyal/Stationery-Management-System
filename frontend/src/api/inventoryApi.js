import api from './axiosConfig';

export const getAllItems = (page = 0, size = 20) =>
  api.get(`/api/inventory/items?page=${page}&size=${size}`);

export const getItemById = (id) => api.get(`/api/inventory/items/${id}`);

export const createItem = (data) => api.post('/api/inventory/items', data);

export const updateItem = (id, data) => api.put(`/api/inventory/items/${id}`, data);

export const deleteItem = (id) => api.delete(`/api/inventory/items/${id}`);

export const getLowStockItems = () => api.get('/api/inventory/items/low-stock');
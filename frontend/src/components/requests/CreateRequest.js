import React, { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { getAllItems } from '../../api/inventoryApi';
import { createRequest } from '../../api/requestApi';

const CreateRequest = ({ onClose, onSaved }) => {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState({ itemId: '', quantity: 1, reason: '' });

  useEffect(() => {
    getAllItems(0, 100).then(res => setItems(res.data.content)).catch(() => {});
  }, []);

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await createRequest({ ...form, itemId: Number(form.itemId), quantity: Number(form.quantity) });
      toast.success('Request submitted!');
      onSaved();
    } catch (err) {
      toast.error(err.response?.data?.message || 'Failed to submit request');
    }
  };

  return (
    <div style={overlay}>
      <div style={modal}>
        <h3>New Stationery Request</h3>
        <form onSubmit={handleSubmit}>
          <div style={field}>
            <label>Item</label>
            <select name="itemId" value={form.itemId} onChange={handleChange} required style={input}>
              <option value="">Select an item</option>
              {items.map(i => (
                <option key={i.id} value={i.id}>{i.name} (available: {i.availableQuantity})</option>
              ))}
            </select>
          </div>
          <div style={field}>
            <label>Quantity</label>
            <input type="number" name="quantity" min="1" value={form.quantity}
              onChange={handleChange} required style={input} />
          </div>
          <div style={field}>
            <label>Reason</label>
            <textarea name="reason" value={form.reason} onChange={handleChange}
              rows={3} style={{ ...input, resize: 'vertical' }} />
          </div>
          <div style={{ display: 'flex', gap: '12px', marginTop: '16px' }}>
            <button type="submit" style={btn('#27ae60')}>Submit</button>
            <button type="button" onClick={onClose} style={btn('#7f8c8d')}>Cancel</button>
          </div>
        </form>
      </div>
    </div>
  );
};

const overlay = { position: 'fixed', top: 0, left: 0, right: 0, bottom: 0, background: 'rgba(0,0,0,0.5)', display: 'flex', alignItems: 'center', justifyContent: 'center', zIndex: 1000 };
const modal = { background: '#fff', padding: '32px', borderRadius: '8px', width: '420px' };
const field = { marginBottom: '14px', display: 'flex', flexDirection: 'column', gap: '4px' };
const input = { padding: '8px', border: '1px solid #ddd', borderRadius: '4px' };
const btn = (bg) => ({ padding: '10px 20px', background: bg, color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer' });

export default CreateRequest;
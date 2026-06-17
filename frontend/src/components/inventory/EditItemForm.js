import React, { useState } from 'react';
import { toast } from 'react-toastify';
import { updateItem } from '../../api/inventoryApi';

const EditItemForm = ({ item, onClose, onSaved }) => {
  const [form, setForm] = useState({
    name: item.name, category: item.category, unit: item.unit,
    availableQuantity: item.availableQuantity,
    minimumQuantity: item.minimumQuantity,
    description: item.description || ''
  });

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await updateItem(item.id, form);
      toast.success('Item updated!');
      onSaved();
    } catch (err) {
      toast.error(err.response?.data?.message || 'Update failed');
    }
  };

  return (
    <div style={overlay}>
      <div style={modal}>
        <h3>Edit Item</h3>
        <form onSubmit={handleSubmit}>
          {[
            { label: 'Name', name: 'name', type: 'text' },
            { label: 'Category', name: 'category', type: 'text' },
            { label: 'Available Qty', name: 'availableQuantity', type: 'number' },
            { label: 'Minimum Qty', name: 'minimumQuantity', type: 'number' },
            { label: 'Description', name: 'description', type: 'text' },
          ].map(f => (
            <div key={f.name} style={field}>
              <label>{f.label}</label>
              <input type={f.type} name={f.name} value={form[f.name]}
                onChange={handleChange} style={input} />
            </div>
          ))}
          <div style={field}>
            <label>Unit</label>
            <select name="unit" value={form.unit} onChange={handleChange} style={input}>
              <option>pieces</option><option>boxes</option>
              <option>reams</option><option>packets</option>
            </select>
          </div>
          <div style={{ display: 'flex', gap: '12px', marginTop: '16px' }}>
            <button type="submit" style={btn('#3498db')}>Update</button>
            <button type="button" onClick={onClose} style={btn('#7f8c8d')}>Cancel</button>
          </div>
        </form>
      </div>
    </div>
  );
};

const overlay = { position: 'fixed', top: 0, left: 0, right: 0, bottom: 0, background: 'rgba(0,0,0,0.5)', display: 'flex', alignItems: 'center', justifyContent: 'center', zIndex: 1000 };
const modal = { background: '#fff', padding: '32px', borderRadius: '8px', width: '400px' };
const field = { marginBottom: '14px', display: 'flex', flexDirection: 'column', gap: '4px' };
const input = { padding: '8px', border: '1px solid #ddd', borderRadius: '4px' };
const btn = (bg) => ({ padding: '10px 20px', background: bg, color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer' });

export default EditItemForm;
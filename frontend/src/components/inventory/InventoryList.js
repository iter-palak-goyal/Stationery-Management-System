import React, { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { getAllItems, deleteItem } from '../../api/inventoryApi';
import { useAuth } from '../../context/AuthContext';
import AddItemForm from './AddItemForm';
import EditItemForm from './EditItemForm';
import LoadingSpinner from '../common/LoadingSpinner';

const InventoryList = () => {
  const { isAdmin } = useAuth();
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showAdd, setShowAdd] = useState(false);
  const [editItem, setEditItem] = useState(null);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);

  const fetchItems = async () => {
    setLoading(true);
    try {
      const res = await getAllItems(page);
      setItems(res.data.content);
      setTotalPages(res.data.totalPages);
    } catch {
      toast.error('Failed to load inventory');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { fetchItems(); }, [page]);

  const handleDelete = async (id) => {
    if (!window.confirm('Delete this item?')) return;
    try {
      await deleteItem(id);
      toast.success('Item deleted');
      fetchItems();
    } catch {
      toast.error('Delete failed');
    }
  };

  if (loading) return <LoadingSpinner />;

  return (
    <div style={{ padding: '24px' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '16px' }}>
        <h2>Inventory</h2>
        {isAdmin() && (
          <button onClick={() => setShowAdd(true)} style={btnStyle('#27ae60')}>
            + Add Item
          </button>
        )}
      </div>

      {showAdd && (
        <AddItemForm onClose={() => setShowAdd(false)} onSaved={() => { setShowAdd(false); fetchItems(); }} />
      )}
      {editItem && (
        <EditItemForm item={editItem} onClose={() => setEditItem(null)} onSaved={() => { setEditItem(null); fetchItems(); }} />
      )}

      <table style={tableStyle}>
        <thead>
          <tr style={{ background: '#2c3e50', color: '#fff' }}>
            <th style={th}>Name</th><th style={th}>Category</th>
            <th style={th}>Available</th><th style={th}>Min Qty</th>
            <th style={th}>Unit</th><th style={th}>Status</th>
            {isAdmin() && <th style={th}>Actions</th>}
          </tr>
        </thead>
        <tbody>
          {items.map(item => (
            <tr key={item.id} style={{ background: item.lowStock ? '#fff3cd' : '#fff' }}>
              <td style={td}>{item.name}</td>
              <td style={td}>{item.category}</td>
              <td style={td}>{item.availableQuantity}</td>
              <td style={td}>{item.minimumQuantity}</td>
              <td style={td}>{item.unit}</td>
              <td style={td}>
                <span style={{ color: item.lowStock ? '#e74c3c' : '#27ae60', fontWeight: 'bold' }}>
                  {item.lowStock ? '⚠ Low Stock' : '✓ OK'}
                </span>
              </td>
              {isAdmin() && (
                <td style={td}>
                  <button onClick={() => setEditItem(item)} style={btnStyle('#3498db')}>Edit</button>
                  {' '}
                  <button onClick={() => handleDelete(item.id)} style={btnStyle('#e74c3c')}>Delete</button>
                </td>
              )}
            </tr>
          ))}
        </tbody>
      </table>

      <div style={{ display: 'flex', gap: '12px', marginTop: '16px', justifyContent: 'center' }}>
        <button disabled={page === 0} onClick={() => setPage(p => p - 1)} style={btnStyle('#7f8c8d')}>Prev</button>
        <span>Page {page + 1} of {totalPages}</span>
        <button disabled={page >= totalPages - 1} onClick={() => setPage(p => p + 1)} style={btnStyle('#7f8c8d')}>Next</button>
      </div>
    </div>
  );
};

const tableStyle = { width: '100%', borderCollapse: 'collapse' };
const th = { padding: '12px', textAlign: 'left' };
const td = { padding: '10px', borderBottom: '1px solid #eee' };
const btnStyle = (bg) => ({ background: bg, color: '#fff', border: 'none', padding: '6px 12px', borderRadius: '4px', cursor: 'pointer' });

export default InventoryList;
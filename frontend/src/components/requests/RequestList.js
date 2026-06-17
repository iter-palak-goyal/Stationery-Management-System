import React, { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { getMyRequests } from '../../api/requestApi';
import CreateRequest from './CreateRequest';
import LoadingSpinner from '../common/LoadingSpinner';

const statusColor = { PENDING: '#f39c12', APPROVED: '#27ae60', REJECTED: '#e74c3c' };

const RequestList = () => {
  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showCreate, setShowCreate] = useState(false);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);

  const fetchRequests = async () => {
    setLoading(true);
    try {
      const res = await getMyRequests(page);
      setRequests(res.data.content);
      setTotalPages(res.data.totalPages);
    } catch {
      toast.error('Failed to load requests');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { fetchRequests(); }, [page]);

  if (loading) return <LoadingSpinner />;

  return (
    <div style={{ padding: '24px' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '16px' }}>
        <h2>My Requests</h2>
        <button onClick={() => setShowCreate(true)} style={btn('#27ae60')}>+ New Request</button>
      </div>

      {showCreate && (
        <CreateRequest onClose={() => setShowCreate(false)} onSaved={() => { setShowCreate(false); fetchRequests(); }} />
      )}

      {requests.length === 0 ? (
        <p style={{ color: '#7f8c8d' }}>No requests yet. Click "New Request" to submit one.</p>
      ) : (
        <table style={{ width: '100%', borderCollapse: 'collapse' }}>
          <thead>
            <tr style={{ background: '#2c3e50', color: '#fff' }}>
              <th style={th}>Item</th><th style={th}>Qty</th><th style={th}>Reason</th>
              <th style={th}>Status</th><th style={th}>Remarks</th><th style={th}>Date</th>
            </tr>
          </thead>
          <tbody>
            {requests.map(r => (
              <tr key={r.id}>
                <td style={td}>{r.itemName}</td>
                <td style={td}>{r.quantity}</td>
                <td style={td}>{r.reason || '—'}</td>
                <td style={td}>
                  <span style={{ color: statusColor[r.status], fontWeight: 'bold' }}>{r.status}</span>
                </td>
                <td style={td}>{r.adminRemarks || '—'}</td>
                <td style={td}>{new Date(r.requestedAt).toLocaleDateString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

      <div style={{ display: 'flex', gap: '12px', marginTop: '16px', justifyContent: 'center' }}>
        <button disabled={page === 0} onClick={() => setPage(p => p - 1)} style={btn('#7f8c8d')}>Prev</button>
        <span>Page {page + 1} of {Math.max(totalPages, 1)}</span>
        <button disabled={page >= totalPages - 1} onClick={() => setPage(p => p + 1)} style={btn('#7f8c8d')}>Next</button>
      </div>
    </div>
  );
};

const th = { padding: '12px', textAlign: 'left' };
const td = { padding: '10px', borderBottom: '1px solid #eee' };
const btn = (bg) => ({ background: bg, color: '#fff', border: 'none', padding: '6px 14px', borderRadius: '4px', cursor: 'pointer' });

export default RequestList;
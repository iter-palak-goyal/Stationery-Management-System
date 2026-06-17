import React, { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { getAllRequests, updateRequestStatus } from '../../api/requestApi';
import LoadingSpinner from '../common/LoadingSpinner';

const statusColor = { PENDING: '#f39c12', APPROVED: '#27ae60', REJECTED: '#e74c3c' };

const AdminRequestList = () => {
  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState('');
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [remarksMap, setRemarksMap] = useState({});

  const fetchRequests = async () => {
    setLoading(true);
    try {
      const res = await getAllRequests(page, 20, filter);
      setRequests(res.data.content);
      setTotalPages(res.data.totalPages);
    } catch {
      toast.error('Failed to load requests');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { fetchRequests(); }, [page, filter]);

  const handleDecision = async (id, status) => {
    try {
      await updateRequestStatus(id, { status, adminRemarks: remarksMap[id] || '' });
      toast.success(`Request ${status.toLowerCase()}`);
      fetchRequests();
    } catch (err) {
      toast.error(err.response?.data?.message || 'Action failed');
    }
  };

  if (loading) return <LoadingSpinner />;

  return (
    <div style={{ padding: '24px' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '16px' }}>
        <h2>All Requests</h2>
        <select value={filter} onChange={e => { setFilter(e.target.value); setPage(0); }}
          style={{ padding: '8px', border: '1px solid #ddd', borderRadius: '4px' }}>
          <option value="">All Statuses</option>
          <option value="PENDING">Pending</option>
          <option value="APPROVED">Approved</option>
          <option value="REJECTED">Rejected</option>
        </select>
      </div>

      <table style={{ width: '100%', borderCollapse: 'collapse' }}>
        <thead>
          <tr style={{ background: '#2c3e50', color: '#fff' }}>
            <th style={th}>Student</th><th style={th}>Item</th><th style={th}>Qty</th>
            <th style={th}>Reason</th><th style={th}>Status</th>
            <th style={th}>Admin Remarks</th><th style={th}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {requests.map(r => (
            <tr key={r.id}>
              <td style={td}>{r.studentId}</td>
              <td style={td}>{r.itemName}</td>
              <td style={td}>{r.quantity}</td>
              <td style={td}>{r.reason || '—'}</td>
              <td style={td}>
                <span style={{ color: statusColor[r.status], fontWeight: 'bold' }}>{r.status}</span>
              </td>
              <td style={td}>
                {r.status === 'PENDING' ? (
                  <input
                    placeholder="Optional remarks"
                    value={remarksMap[r.id] || ''}
                    onChange={e => setRemarksMap({ ...remarksMap, [r.id]: e.target.value })}
                    style={{ padding: '4px', border: '1px solid #ddd', borderRadius: '4px', width: '160px' }}
                  />
                ) : (r.adminRemarks || '—')}
              </td>
              <td style={td}>
                {r.status === 'PENDING' && (
                  <>
                    <button onClick={() => handleDecision(r.id, 'APPROVED')}
                      style={btn('#27ae60')}>Approve</button>
                    {' '}
                    <button onClick={() => handleDecision(r.id, 'REJECTED')}
                      style={btn('#e74c3c')}>Reject</button>
                  </>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>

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
const btn = (bg) => ({ background: bg, color: '#fff', border: 'none', padding: '6px 12px', borderRadius: '4px', cursor: 'pointer' });

export default AdminRequestList;
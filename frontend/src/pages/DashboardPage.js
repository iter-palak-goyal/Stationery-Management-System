import React from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const DashboardPage = () => {
  const { user, isAdmin } = useAuth();

  return (
    <div style={{ padding: '40px', maxWidth: '800px', margin: '0 auto' }}>
      <h1>Welcome, {user?.name}!</h1>
      <p style={{ color: '#7f8c8d', marginBottom: '32px' }}>Role: {user?.role}</p>

      <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '24px' }}>
        <Link to="/inventory" style={cardStyle('#3498db')}>
          <h3>📦 Inventory</h3>
          <p>{isAdmin() ? 'Manage stationery items' : 'Browse available items'}</p>
        </Link>

        {isAdmin() ? (
          <Link to="/admin/requests" style={cardStyle('#e67e22')}>
            <h3>📋 Requests</h3>
            <p>Review and approve student requests</p>
          </Link>
        ) : (
          <Link to="/requests" style={cardStyle('#27ae60')}>
            <h3>📝 My Requests</h3>
            <p>View your requests and submit new ones</p>
          </Link>
        )}
      </div>
    </div>
  );
};

const cardStyle = (bg) => ({
  background: bg, color: '#fff', padding: '24px',
  borderRadius: '8px', textDecoration: 'none',
  display: 'block', transition: 'opacity 0.2s'
});

export default DashboardPage;
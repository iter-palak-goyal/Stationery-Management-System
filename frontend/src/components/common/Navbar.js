import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';

const Navbar = () => {
  const { user, logout, isAdmin } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav style={{
      background: '#2c3e50', color: '#fff',
      padding: '12px 24px', display: 'flex',
      justifyContent: 'space-between', alignItems: 'center'
    }}>
      <div style={{ fontSize: '18px', fontWeight: 'bold' }}>
        📦 Stationery Management
      </div>
      {user && (
        <div style={{ display: 'flex', gap: '20px', alignItems: 'center' }}>
          <Link to="/dashboard" style={{ color: '#fff', textDecoration: 'none' }}>Dashboard</Link>
          <Link to="/inventory" style={{ color: '#fff', textDecoration: 'none' }}>Inventory</Link>
          {isAdmin() ? (
            <Link to="/admin/requests" style={{ color: '#fff', textDecoration: 'none' }}>All Requests</Link>
          ) : (
            <Link to="/requests" style={{ color: '#fff', textDecoration: 'none' }}>My Requests</Link>
          )}
          <span style={{ color: '#bdc3c7' }}>
            {user.name} ({user.role})
          </span>
          <button
            onClick={handleLogout}
            style={{
              background: '#e74c3c', color: '#fff',
              border: 'none', padding: '6px 14px',
              borderRadius: '4px', cursor: 'pointer'
            }}>
            Logout
          </button>
        </div>
      )}
    </nav>
  );
};

export default Navbar;
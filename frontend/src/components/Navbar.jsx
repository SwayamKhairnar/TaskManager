import React from 'react';
import { useAuth } from '../context/AuthContext';
import { CheckSquare, LogOut, User as UserIcon } from 'lucide-react';

export const Navbar = () => {
  const { user, logout } = useAuth();

  return (
    <header className="navbar">
      <div className="nav-container">
        <div className="nav-brand">
          <div className="brand-icon">
            <CheckSquare size={22} color="#ffffff" />
          </div>
          <span className="brand-name">TaskManager</span>
          <span className="brand-badge">Full Stack</span>
        </div>

        {user && (
          <div className="nav-user-actions">
            <div className="user-profile">
              <div className="avatar">
                <UserIcon size={16} />
              </div>
              <div className="user-details">
                <span className="user-name">{user.userName}</span>
                <span className="user-email">{user.email}</span>
              </div>
            </div>
            <button className="btn-logout" onClick={logout} title="Sign Out">
              <LogOut size={16} />
              <span>Logout</span>
            </button>
          </div>
        )}
      </div>
    </header>
  );
};

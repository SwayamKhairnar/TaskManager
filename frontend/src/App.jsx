import React, { useState } from 'react';
import { AuthProvider, useAuth } from './context/AuthContext';
import { LoginPage } from './pages/LoginPage';
import { RegisterPage } from './pages/RegisterPage';
import { DashboardPage } from './pages/DashboardPage';

function AppContent() {
  const { isAuthenticated, loading } = useAuth();
  const [authView, setAuthView] = useState('login'); // 'login' or 'register'

  if (loading) {
    return (
      <div className="app-loading-screen">
        <div className="spinner large"></div>
        <p>Loading TaskManager...</p>
      </div>
    );
  }

  if (isAuthenticated) {
    return <DashboardPage />;
  }

  if (authView === 'register') {
    return <RegisterPage onSwitchToLogin={() => setAuthView('login')} />;
  }

  return <LoginPage onSwitchToRegister={() => setAuthView('register')} />;
}

export default function App() {
  return (
    <AuthProvider>
      <AppContent />
    </AuthProvider>
  );
}

import React, { createContext, useContext, useState, useEffect } from 'react';
import { authService } from '../services/api';

const AuthContext = createContext(null);

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(() => {
    const savedUser = localStorage.getItem('tm_user');
    return savedUser ? JSON.parse(savedUser) : null;
  });
  const [token, setToken] = useState(() => localStorage.getItem('tm_token') || null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const initializeAuth = async () => {
      const storedToken = localStorage.getItem('tm_token');
      if (storedToken) {
        try {
          const userData = await authService.getCurrentUser();
          setUser({
            id: userData.id,
            userName: userData.userName,
            email: userData.email,
            role: userData.role,
          });
          localStorage.setItem('tm_user', JSON.stringify({
            id: userData.id,
            userName: userData.userName,
            email: userData.email,
            role: userData.role,
          }));
        } catch (error) {
          console.error('Session validation failed:', error);
          logout();
        }
      }
      setLoading(false);
    };

    initializeAuth();
  }, []);

  const login = async (email, password) => {
    const data = await authService.login(email, password);
    const userInfo = {
      id: data.id,
      userName: data.userName,
      email: data.email,
      role: data.role,
    };
    setToken(data.token);
    setUser(userInfo);
    localStorage.setItem('tm_token', data.token);
    localStorage.setItem('tm_user', JSON.stringify(userInfo));
    return data;
  };

  const register = async (userName, email, password) => {
    const data = await authService.register(userName, email, password);
    if (data.token) {
      const userInfo = {
        id: data.id,
        userName: data.userName,
        email: data.email,
        role: data.role,
      };
      setToken(data.token);
      setUser(userInfo);
      localStorage.setItem('tm_token', data.token);
      localStorage.setItem('tm_user', JSON.stringify(userInfo));
    }
    return data;
  };

  const logout = () => {
    setUser(null);
    setToken(null);
    localStorage.removeItem('tm_token');
    localStorage.removeItem('tm_user');
  };

  return (
    <AuthContext.Provider value={{ user, token, isAuthenticated: !!token, loading, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
};

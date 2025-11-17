// src/auth/AuthContext.jsx
import React, { createContext, useState } from 'react';

export const AuthContext = createContext(null);

export function AuthProvider({ children }) {
    const [token, setToken] = useState(localStorage.getItem('token'));
    const [user, setUser] = useState(JSON.parse(localStorage.getItem('user') || 'null'));

    function login(t, userObj) {
        localStorage.setItem('token', t);
        if(userObj) localStorage.setItem('user', JSON.stringify(userObj));
        setToken(t);
        setUser(userObj || JSON.parse(localStorage.getItem('user') || 'null'));
    }

    function logout() {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        setToken(null);
        setUser(null);
        window.location.href = '/login';
    }

    return (
        <AuthContext.Provider value={{ token, user, login, logout, setUser }}>
            {children}
        </AuthContext.Provider>
    );
}


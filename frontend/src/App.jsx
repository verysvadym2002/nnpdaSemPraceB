import React from 'react';
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';

import Login from './components/Login';
import Projects from './components/Projects';
import Tickets from './components/Tickets';
import TicketDetail from './components/TicketDetail';
import Profile from './components/Profile';
import AdminUsers from './components/AdminUsers';
import PrivateRoute from './components/common/PrivateRoute';

export default function App() {
    return (
        <BrowserRouter>
            <div className="app">
                <nav>
                    <Link to="/">Projects</Link> |
                    <Link to="/profile"> Profile</Link> |
                    <Link to="/admin"> Admin</Link> |
                    <Link to="/login"> Login</Link>
                </nav>

                <main>
                    <Routes>
                        <Route path="/login" element={<Login />} />

                        <Route path="/" element={<PrivateRoute><Projects /></PrivateRoute>} />
                        <Route path="/projects/:projectId/tickets" element={<PrivateRoute><Tickets /></PrivateRoute>} />
                        <Route path="/tickets/:id" element={<PrivateRoute><TicketDetail /></PrivateRoute>} />
                        <Route path="/profile" element={<PrivateRoute><Profile /></PrivateRoute>} />
                        <Route path="/admin" element={<PrivateRoute adminOnly={true}><AdminUsers /></PrivateRoute>} />
                    </Routes>
                </main>
            </div>
        </BrowserRouter>
    );
}

import React, { useEffect, useState } from 'react';
import { useApi } from '../api';

export default function AdminUsers(){
    const api = useApi();
    const [users, setUsers] = useState([]);

    useEffect(()=>{ api.adminGetUsers().then(setUsers).catch(()=>setUsers([])); }, []);

    async function remove(id){ await api.adminDeleteUser(id); setUsers(await api.adminGetUsers()); }
    async function toggleAdmin(u){
        const isAdmin = u.roles && (u.roles.includes('ADMIN') || u.roles.includes('ROLE_ADMIN'));
        const role = isAdmin ? 'USER' : 'ADMIN';
        await api.adminChangeRole(u.id, role);
        setUsers(await api.adminGetUsers());
    }

    return (
        <div>
            <h3>Admin - Users</h3>
            {users.map(u => (
                <div className="card" key={u.id}>
                    <div>{u.username} — {u.email}</div>
                    <div>Roles: {u.roles?.join(', ')}</div>
                    <button onClick={()=>toggleAdmin(u)}>{u.roles?.includes('ADMIN') ? 'Revoke admin' : 'Make admin'}</button>
                    <button onClick={()=>remove(u.id)}>Delete</button>
                </div>
            ))}
        </div>
    );
}

import React, { useContext, useEffect, useState } from 'react';
import { AuthContext } from '../auth/AuthContext';
import { useApi } from '../api';

export default function Profile(){
    const api = useApi();
    const { token, logout, user, setUser } = useContext(AuthContext);
    const [me, setMe] = useState(user);
    const [username, setUsername] = useState(me ? me.username : '');
    const [email, setEmail] = useState(me ? me.email : '');

    useEffect(()=>{
        if (token && !me) {
            api.me().then(u=>{ setMe(u); setUsername(u.username); setEmail(u.email); if (setUser) setUser(u); }).catch(()=>{});
        }
    }, [token]);

    async function save(){
        const updated = await api.updateProfile({ username, email });
        setMe(updated);
        if (setUser) setUser(updated);
        localStorage.setItem('user', JSON.stringify(updated));
        alert('Saved');
    }

    return (
        <div>
            <h3>Profile</h3>
            {!me ? <div>Not logged</div> :
                <div className="card">
                    <input value={username} onChange={e=>setUsername(e.target.value)} />
                    <input value={email} onChange={e=>setEmail(e.target.value)} />
                    <button onClick={save}>Save</button>
                    <button onClick={logout}>Logout</button>
                </div>
            }
        </div>
    );
}

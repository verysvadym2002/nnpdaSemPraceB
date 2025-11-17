import React, { useEffect, useState } from 'react';
import { useApi } from '../api';
import { useParams, Link } from 'react-router-dom';

export default function Tickets(){
    const api = useApi();
    const { projectId } = useParams();
    const [tickets, setTickets] = useState([]);
    const [title, setTitle] = useState('');
    const [desc, setDesc] = useState('');
    const [type, setType] = useState('BUG');
    const [priority, setPriority] = useState('LOW');

    useEffect(()=>{ if (projectId) api.getTicketsForProject(projectId).then(setTickets).catch(()=>setTickets([])); }, [projectId]);

    async function create(e){
        e.preventDefault();
        const body = { title, description: desc, type, priority, projectId: Number(projectId) };
        await api.createTicket(body);
        setTitle(''); setDesc('');
        setTickets(await api.getTicketsForProject(projectId));
    }

    return (
        <div>
            <h2>Tickets for project #{projectId}</h2>

            <div className="card">
                <h4>Create ticket</h4>
                <form onSubmit={create}>
                    <input placeholder="Title" value={title} onChange={e=>setTitle(e.target.value)} />
                    <textarea placeholder="Description" value={desc} onChange={e=>setDesc(e.target.value)} />
                    <select value={type} onChange={e=>setType(e.target.value)}>
                        <option>BUG</option>
                        <option>FEATURE</option>
                        <option>TASK</option>
                    </select>
                    <select value={priority} onChange={e=>setPriority(e.target.value)}>
                        <option>LOW</option>
                        <option>MEDIUM</option>
                        <option>HIGH</option>
                    </select>
                    <button>Create</button>
                </form>
            </div>

            {tickets.map(t => (
                <div className="card" key={t.id}>
                    <Link to={`/tickets/${t.id}`}><strong>{t.title}</strong></Link>
                    <div>{t.description}</div>
                    <div>State: {t.state} | Priority: {t.priority}</div>
                </div>
            ))}

        </div>
    );
}

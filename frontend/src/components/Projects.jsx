import React, { useEffect, useState } from 'react';
import { useApi } from '../api';
import { Link } from 'react-router-dom';

export default function Projects(){
    const api = useApi();
    const [projects, setProjects] = useState([]);
    const [name, setName] = useState('');
    const [desc, setDesc] = useState('');

    useEffect(()=>{ api.getProjects().then(setProjects).catch(()=>setProjects([])); }, []);

    async function create(e){
        e.preventDefault();
        await api.createProject({ name, description: desc });
        setName(''); setDesc('');
        setProjects(await api.getProjects());
    }

    return (
        <div>
            <h2>Projects</h2>
            <div className="card">
                <form onSubmit={create}>
                    <input placeholder="Name" value={name} onChange={e=>setName(e.target.value)} />
                    <textarea placeholder="Description" value={desc} onChange={e=>setDesc(e.target.value)} />
                    <button>Create</button>
                </form>
            </div>

            {projects.map(p => (
                <div className="card" key={p.id}>
                    <h3><Link to={`/projects/${p.id}/tickets`}>{p.name}</Link></h3>
                    <div>{p.description}</div>
                </div>
            ))}
        </div>
    );
}

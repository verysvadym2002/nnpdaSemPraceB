import React, { useEffect, useState } from 'react';
import { useApi } from '../api';
import { useParams, useNavigate } from 'react-router-dom';

export default function TicketDetail(){
    const { id } = useParams();
    const api = useApi();
    const nav = useNavigate();
    const [ticket, setTicket] = useState(null);
    const [comments, setComments] = useState([]);
    const [text, setText] = useState('');
    const [files, setFiles] = useState(null);
    const [attachments, setAttachments] = useState([]);

    async function load(){
        setTicket(await api.getTicket(id));
        setComments(await api.getComments(id).catch(()=>[]));
        setAttachments(await api.getAttachments(id).catch(()=>[]));
    }

    useEffect(()=>{ load(); }, [id]);

    async function addComment(e){
        e.preventDefault();
        await api.addComment(id, text);
        setText('');
        setComments(await api.getComments(id));
    }

    async function upload(e){
        e.preventDefault();
        if (!files || files.length===0) return;
        await api.uploadAttachment(id, files[0]);
        setAttachments(await api.getAttachments(id));
    }

    async function remove(){
        await api.deleteTicket(id);
        nav(-1);
    }

    if (!ticket) return <div>Loading...</div>;

    return (
        <div>
            <h2>{ticket.title}</h2>
            <div>{ticket.description}</div>
            <div>State: {ticket.state} | Priority: {ticket.priority}</div>
            <button onClick={remove}>Delete ticket</button>

            <hr/>
            <h4>Comments</h4>
            <form onSubmit={addComment}>
                <textarea value={text} onChange={e=>setText(e.target.value)} />
                <button>Add comment</button>
            </form>
            {comments.map(c => <div key={c.id} className="card">{c.text} — {c.author?.username}</div>)}

            <hr/>
            <h4>Attachments</h4>
            <form onSubmit={upload}>
                <input type="file" onChange={e=>setFiles(e.target.files)} />
                <button>Upload</button>
            </form>
            <ul>
                {attachments.map(a => <li key={a.id}><a href={`http://localhost:8080/tickets/${id}/attachments/${a.id}`} target="_blank" rel="noreferrer">{a.fileName||a.path}</a></li>)}
            </ul>

            <hr/>
            <h4>History</h4>
            <ul>
                {(ticket.history||[]).map(h => <li key={h.id}>{h.fieldName}: {h.oldValue} → {h.newValue} ({h.changedAt})</li>)}
            </ul>
        </div>
    );
}

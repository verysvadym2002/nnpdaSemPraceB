// src/api/index.js
import { useContext } from "react";
import { AuthContext } from "../auth/AuthContext"; // relativní cesta

const API_BASE = "http://localhost:8080";

function authHeaders() {
    const token = localStorage.getItem("token");
    return token ? { Authorization: `Bearer ${token}` } : {};
}

async function request(method, url, body) {
    const opts = { method, headers: { ...authHeaders() } };

    if (!(body instanceof FormData)) {
        opts.headers["Content-Type"] = "application/json";
    }

    if (body) opts.body = body instanceof FormData ? body : JSON.stringify(body);

    const res = await fetch(API_BASE + url, opts);

    if (res.status === 401) {
        localStorage.removeItem("token");
        window.location.href = "/login";
        return;
    }

    if (!res.ok) {
        const txt = await res.text();
        throw new Error(txt || "API Error");
    }

    if (res.status === 204) return null;

    const text = await res.text();
    try {
        return JSON.parse(text);
    } catch {
        return text;
    }
}

export const api = {
    login: (username, password) => request("POST", "/auth/login", { username, password }),
    register: (username, email, password) => request("POST", "/auth/register", { username, email, password }),
    me: () => request("GET", "/users/me"),
    updateProfile: (data) => request("PUT", "/users/me", data),
    myTickets: () => request("GET", "/users/me/tickets"),
    getProjects: () => request("GET", "/projects"),
    createProject: (data) => request("POST", "/projects", data),
    getProject: (id) => request("GET", `/projects/${id}`),
    deleteProject: (id) => request("DELETE", `/projects/${id}`),
    getTicketsForProject: (projectId) => request("GET", `/projects/${projectId}/tickets`),
    createTicket: (data) => request("POST", "/tickets", data),
    getTicket: (id) => request("GET", `/tickets/${id}`),
    deleteTicket: (id) => request("DELETE", `/tickets/${id}`),
    getComments: (id) => request("GET", `/tickets/${id}/comments`),
    addComment: (id, text) => request("POST", `/tickets/${id}/comments`, { text }),
    uploadAttachment: (id, file) => {
        const form = new FormData();
        form.append("file", file);
        return request("POST", `/tickets/${id}/attachments`, form);
    },
    getAttachments: (id) => request("GET", `/tickets/${id}/attachments`),
    adminGetUsers: () => request("GET", "/admin/users"),
    adminDeleteUser: (id) => request("DELETE", `/admin/users/${id}`),
    adminChangeRole: (id, role) => request("PUT", `/admin/users/${id}/role?role=${encodeURIComponent(role)}`)
};

export function useApi() {
    // jen aby React reagoval na kontext (token)
    useContext(AuthContext);
    return api;
}



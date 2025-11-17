import React, { useContext } from "react";
import { Navigate } from "react-router-dom";
import { AuthContext } from "../../auth/AuthContext"; // <--- relativní cesta (2 úrovně nahoru)

export default function PrivateRoute({ children, adminOnly }) {
    const { token, user } = useContext(AuthContext);

    if (!token) return <Navigate to="/login" />;

    if (adminOnly && (!user || !user.roles?.includes("ADMIN"))) {
        return <Navigate to="/" />;
    }

    return children;
}


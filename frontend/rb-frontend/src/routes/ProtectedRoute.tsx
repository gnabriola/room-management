import { Navigate } from "react-router-dom";
import type { ReactNode } from "react";
import { useAuth } from "../context/AuthContext.tsx";

const ProtectedRoute = ({
  children,
  requiredRole,
}: {
  children: ReactNode;
  requiredRole?: string;
}) => {
  const { user, loading } = useAuth();
  const userRoles = (user?.roles ?? []).map((role) =>
    typeof role === "string" ? role : role.authority ?? ""
  );
  let hasRequiredRole = userRoles.includes(`ROLE_${requiredRole}`) || user?.role === requiredRole;
  hasRequiredRole = hasRequiredRole || userRoles.includes(`ROLE_ADMIN`) || user?.role === 'ADMIN';

  if (loading) return null; // or spinner

  if (!user) return <Navigate to="/login" replace />;

  if (requiredRole && !hasRequiredRole)
    return <Navigate to="/unauthorized" replace />;

  return children;
};

export default ProtectedRoute;

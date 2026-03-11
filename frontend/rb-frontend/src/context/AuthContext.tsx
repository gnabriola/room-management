import { createContext, useContext, useEffect, useState, type ReactNode } from "react";
import api from "../services/api.ts";
import { useRoomContext } from '../context/RoomContext.tsx';

type AuthUser = {
  role?: string;
  roles?: Array<{ authority?: string } | string>;
  username: String;
};

type LoginCredentials = {
  username: string;
  password: string;
};

type AuthContextType = {
  user: AuthUser | null;
  login: (credentials: LoginCredentials) => Promise<void>;
  logout: () => Promise<void>;
  loading: boolean;
};

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider = ({ children }: { children: ReactNode }) => {
  
  const [user, setUser] = useState<AuthUser | null>(null);
  const [loading, setLoading] = useState(true);
  const { setRoomTBE } = useRoomContext();

  // On app load → check if user already logged in (cookie exists)
  useEffect(() => {
    api.get("/api/auth/me")
      .then(res => setUser(res.data))
      .catch(() => setUser(null))
      .finally(() => setLoading(false));
  }, []);

  const login = async (credentials: LoginCredentials) => {
    await api.post("/api/auth/login", credentials);
    const res = await api.get("/api/auth/me");
    setUser(res.data);
  };

  const logout = async () => {
    await api.post("/api/auth/logout");
    setUser(null);
    setRoomTBE(null);
    sessionStorage.removeItem("roomEdited");
  };

  return (
    <AuthContext.Provider value={{ user, login, logout, loading }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = (): AuthContextType => {
  const context = useContext(AuthContext);
  if (!context) throw new Error("useAuth must be used within AuthProvider");
  return context;
};

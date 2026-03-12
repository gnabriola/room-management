import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import { BrowserRouter } from "react-router";
import Router from "./routes/Router.tsx"
import { AuthProvider } from "./context/AuthContext.tsx";
import { RoomProvider } from "./context/RoomContext.tsx";

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <RoomProvider>
      <AuthProvider>
        <BrowserRouter>
          <Router />
        </BrowserRouter>
      </AuthProvider>
    </RoomProvider>
  </StrictMode>,
)

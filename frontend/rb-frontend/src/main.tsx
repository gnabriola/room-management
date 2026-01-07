import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
//import App from './App.tsx'
import AddRoom from './pages/AddRoom.tsx'

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <AddRoom />
  </StrictMode>,
)

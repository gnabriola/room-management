import { Routes, Route } from "react-router";
import AddRoom from '../pages/Rooms/AddRoom.tsx'
import RoomList from '../pages/Rooms/RoomList.tsx'
import RegisterStudent from '../pages/Users/RegisterStudent.tsx'
import RegisterAdmin from '../pages/Users/RegisterAdmin.tsx'
import LoginPage from '../pages/Users/Login.tsx'
import Unauthorized from '../pages/Users/Unauthorized.tsx'
import ProtectedRoute from "./ProtectedRoute.tsx";
import BookingsPage from "../pages/Users/BookingsPage.tsx"
import EditRoom from "../pages/Rooms/EditRoom.tsx";
import App from '../App.tsx'

function Router() {
    return (
        <Routes>
            <Route path="/" element={<App />} />
            
            <Route
                path="/room"
                element={
                    <ProtectedRoute requiredRole="ADMIN">
                        <AddRoom />
                    </ProtectedRoute>
                }
            />

            <Route
                path="/rooms"
                element={
                    <ProtectedRoute requiredRole="STUDENT">
                        <RoomList />
                    </ProtectedRoute>
                }
            />

            <Route path="/student" element={<RegisterStudent />} />
            <Route path="/login" element={<LoginPage />} />

            <Route
                path="/admin" 
                element={
                    <ProtectedRoute requiredRole="ADMIN">
                        <RegisterAdmin />
                    </ProtectedRoute>
                }
            />

            <Route path="/unauthorized" element={<Unauthorized />} />

            <Route
                path="/bookings" 
                element={
                    <ProtectedRoute requiredRole="STUDENT">
                        <BookingsPage />
                    </ProtectedRoute>
                }
            />

            <Route
                path="/room/edit" 
                element={
                    <ProtectedRoute requiredRole="ADMIN">
                        <EditRoom />
                    </ProtectedRoute>
                }
            />
        </Routes>
    );
}

export default Router
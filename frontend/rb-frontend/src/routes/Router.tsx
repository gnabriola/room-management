import { Routes, Route } from "react-router";
import AddRoom from '../pages/AddRoom.tsx'
import RoomList from '../pages/RoomList.tsx'
import Register from '../pages/RegisterStudent.tsx'
import App from '../App.tsx'

function Router() {
    return (
        <Routes>
            <Route path="/" element={<App />} />
            <Route path="/room" element={<AddRoom />} />
            <Route path="/rooms" element={<RoomList />} />
            <Route path="/student" element={<Register />} />
        </Routes>
    );
}

export default Router
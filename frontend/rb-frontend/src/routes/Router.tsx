import { Routes, Route } from "react-router";
import AddRoom from '../pages/AddRoom.tsx'
import RoomList from '../pages/RoomList.tsx'
import App from '../App.tsx'

function Router() {
    return (
        <Routes>
            <Route path="/" element={<App />} />
            <Route path="/room" element={<AddRoom />} />
            <Route path="/rooms" element={<RoomList />} />
        </Routes>
    );
}

export default Router
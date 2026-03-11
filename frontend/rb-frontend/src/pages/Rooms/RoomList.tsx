import { useEffect, useState } from 'react';
import { 
  Container, Grid, Card, CardContent, CardMedia, 
  Typography, Chip, Box, CircularProgress, Alert, 
  Button, Divider, DialogTitle, Dialog, DialogActions, DialogContentText, DialogContent
} from '@mui/material';
import { useNavigate } from 'react-router-dom';
import { getAllRooms, bookRoom, deleteRoom } from '../../services/roomService';
import { useAuth } from '../../context/AuthContext';
import { useRoomContext } from '../../context/RoomContext';

const RoomsPage = () => {
  const { user } = useAuth();
  const { setRoomTBE } = useRoomContext();
  const [rooms, setRooms] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const navigate = useNavigate();
  const [openConfirm, setOpenConfirm] = useState(false);
  const [selectedRoomId, setSelectedRoomId] = useState(0); // selected room to delete

  const [deleteResponse, setDeleteResponse] = useState('');
  const [deleteConfirm, setDeleteConfirm] = useState(false);

  const userRoles = (user?.roles ?? []).map((role) =>
    typeof role === "string" ? role : role.authority ?? ""
  );
  let isAdmin = userRoles.includes(`ROLE_ADMIN`) || user?.role === 'ADMIN';
  let isStudent = !isAdmin;

  const handleBooking = async (roomId) => {
    try {
      await bookRoom(roomId);
      alert("Room booked successfully!");
      
      const updatedRooms = await getAllRooms();
      setRooms(updatedRooms); 
    } catch (error) {
      alert("Booking failed. Perhaps it was already taken?");
    }
  };

  const handleDeleteClick = (id : Number) => { // when clicked on delete button, set selected id of the room
    setSelectedRoomId(id);                    // to be deleted and open the dialog window (setOpenConfirm(true))
    setOpenConfirm(true);
  };

  const handleDeleteConfirmed = async () => {
    try {
      const response = await deleteRoom(selectedRoomId);
      setOpenConfirm(false);

      setDeleteResponse(response);
      setDeleteConfirm(true);

      const allRooms = await getAllRooms();
      setRooms(allRooms);
    } catch (err) {
      setError("Failed to delete the room.");
    }
  };


  useEffect(() => {
    const fetchRooms = async () => {
      try {
        const data = await getAllRooms();
        setRooms(data);
      } catch (err) {
        setError("Failed to load rooms. Please try again later.");
      } finally {
        setLoading(false);
      }
    };
    fetchRooms();
  }, []);

  if (loading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', mt: 10 }}>
        <CircularProgress />
      </Box>
    );
  }

  if (error) {
    return (
      <Container sx={{ mt: 4 }}>
        <Alert severity="error">{error}</Alert>
      </Container>
    );
  }

  return (
    <Container sx={{ py: 8 }} maxWidth="lg">
      <Typography variant="h3" component="h1" gutterBottom align="center" sx={{ fontWeight: 'bold', mb: 6 }}>
        Available Dormitory Rooms
      </Typography>

      <Grid container spacing={4}>
        {rooms.map((room) => (
          <Grid item key={room.id} xs={12} sm={6} md={4}>
            <Card sx={{ height: '100%', display: 'flex', flexDirection: 'column', borderRadius: 4, transition: '0.3s', '&:hover': { boxShadow: 10 } }}>
              {/* Fallback image if room has no image property */}
              <CardMedia
                component="img"
                image={`http://localhost:8080/uploads/rooms/${room.name}.jpeg`}1
                alt={room.name}
                height="200"
              />
              <CardContent sx={{ flexGrow: 1 }}>
                <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 1 }}>
                  <Typography variant="h5" component="h2" sx={{ fontWeight: 'bold' }}>
                    {room.name}
                  </Typography>
                  <Chip 
                    label={room.available ? "Available" : "Booked"} 
                    color={room.available ? "success" : "error"} 
                    size="small" 
                  />
                </Box>

                <Typography variant="body2" color="text.secondary" sx={{ mb: 2 }}>
                  Floor: {room.floorNo} • Capacity: {room.capacity} Persons
                </Typography>

                <Typography variant="body1" sx={{ mb: 2, height: '3em', overflow: 'hidden', display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical' }}>
                  {room.description}
                </Typography>

                <Divider sx={{ my: 2 }} />

                <Typography variant="subtitle2" sx={{ mb: 1, color: 'text.secondary' }}>
                  Facilities:
                </Typography>
                <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 0.5 }}>
                  {room.facilityNames.map((facility) => (
                    <Chip key={facility} label={facility} size="small" variant="outlined" />
                  ))}
                </Box>
              </CardContent>

              <Box sx={{ p: 2, pt: 0, display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                <Typography variant="h6" color="primary.main" sx={{ fontWeight: 'bold' }}>
                  UAH {room.cost} <small style={{ fontSize: '0.6em', color: 'gray' }}>/ month</small>
                </Typography>

                {isStudent && <Button variant="contained" size="small" disabled={!room.available} onClick={() => handleBooking(room.id)}>
                  Book Now
                </Button>}

                {isAdmin && <Button variant="contained" color="secondary" size="small" onClick={() => {
                  setRoomTBE(room.id);
                  navigate("/room/edit");
                }}>
                  Edit room info
                </Button>}

                {isAdmin && <Button variant="contained" color="error" size="small" onClick={() => handleDeleteClick(room.id)}>
                  Delete a room
                </Button>}
              </Box>
            </Card>
          </Grid>
        ))}
      </Grid>

      <Button color="secondary" sx={{ mt: 8 }} onClick={() => {
        navigate("/");
      }}>
        Go to main page
      </Button>

      <Dialog open={openConfirm} onClose={() => setOpenConfirm(false)}>
        <DialogTitle>Delete the room?</DialogTitle>
        <DialogContent>
          <DialogContentText>
            Do you really want to delete the room? This action might be irreversible.
          </DialogContentText>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setOpenConfirm(false)}>Cancel</Button>
          <Button onClick={handleDeleteConfirmed} color="error">
            Yes, I know
          </Button>
        </DialogActions>
      </Dialog>

      <Dialog open={deleteConfirm} onClose={() => setDeleteConfirm(false)}>
        <DialogTitle>Deleting the room</DialogTitle>
        <DialogContent>
          <DialogContentText>
            {deleteResponse}
          </DialogContentText>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setDeleteConfirm(false)}>Ok</Button>
        </DialogActions>
      </Dialog>
    </Container>
  );
};

export default RoomsPage;
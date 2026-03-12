import React, { useState, useEffect } from 'react';
import {
  Container, Grid, Card, CardContent, CardMedia, Typography,
  Chip, Box, Button, Dialog, DialogTitle, DialogContent,
  DialogContentText, DialogActions, Divider, Alert
} from '@mui/material';
import CalendarMonthIcon from '@mui/icons-material/CalendarMonth';
import MeetingRoomIcon from '@mui/icons-material/MeetingRoom';
import { finishBooking, getAllBookings } from '../../services/roomService.ts';
import { useAuth } from '../../context/AuthContext.tsx';
import { useNavigate } from 'react-router-dom';

const BookingsPage = () => {
  const [bookings, setBookings] = useState([]);
  const [openConfirm, setOpenConfirm] = useState(false);
  const [selectedBookingId, setSelectedBookingId] = useState(null);
  const { logout } = useAuth();
  const navigate = useNavigate();

  // Fetch bookings on load
  useEffect(() => {
    const fetchBookings = async () => {
      try {
        const fetchedBookings = await getAllBookings();
        setBookings(fetchedBookings);
      } catch (err) {
        console.error("Failed to fetch bookings", err);
      }
    };
    fetchBookings();
  }, []);

  const handleEndBookingClick = (id) => {
    setSelectedBookingId(id);
    setOpenConfirm(true);
  };

  const handleConfirmEndBooking = async () => {
    try {
      const response = await finishBooking();
      
      setOpenConfirm(false);
      setSelectedBookingId(null);

      const updatedBookings = await getAllBookings();
      setBookings(updatedBookings);
    }
    catch (err) {
      console.error("Failed to finish the booking", err);
    }
     
  };

  const getStatusConfig = (status) => {
    switch (status) {
      case 'BOOKED':
        return { label: 'Active Booking', color: 'success', bgColor: '#e8f5e9' };
      case 'COMPLETED':
        return { label: 'Completed', color: 'default', bgColor: '#f5f5f5' };
      default:
        return { label: status, color: 'primary', bgColor: '#e3f2fd' };
    }
  };

  return (
    <Container sx={{ py: 8 }}>
      <Typography variant="h4" fontWeight="bold" gutterBottom sx={{ mb: 4 }}>
        My Booking History
      </Typography>

      <Grid container spacing={4}>
        {bookings.map((record) => {
          const statusConfig = getStatusConfig(record.status);
          const room = record.room;

          return (
            <Grid item key={record.id} xs={12} md={6}>
              <Card sx={{ 
                display: 'flex', 
                flexDirection: { xs: 'column', sm: 'row' },
                borderRadius: 3,
                overflow: 'hidden',
                boxShadow: 3
              }}>
                <CardMedia
                  component="img"
                  sx={{ width: { xs: '100%', sm: 200 }, height: { xs: 200, sm: 'auto' } }}
                  image={`http://localhost:8080/uploads/rooms/${room.name}.jpeg`}
                  alt={room.name}
                  onError={(e) => { e.target.src = "https://via.placeholder.com/200?text=Room+Photo"; }}
                />
                
                <Box sx={{ display: 'flex', flexDirection: 'column', flex: 1 }}>
                  <CardContent sx={{ flex: '1 0 auto' }}>
                    <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
                      <Typography variant="h6" fontWeight="bold">
                        {room.name}
                      </Typography>
                      <Chip 
                        label={statusConfig.label} 
                        color={statusConfig.color} 
                        size="small" 
                        sx={{ fontWeight: 'bold' }}
                      />
                    </Box>

                    <Box sx={{ display: 'flex', alignItems: 'center', mb: 1 }}>
                      <CalendarMonthIcon sx={{ fontSize: 18, mr: 1, color: 'text.secondary' }} />
                      <Typography variant="body2" color="text.secondary">
                        From: {new Date(record.bookDate).toLocaleDateString()}
                      </Typography>
                    </Box>
                    <Box sx={{ display: 'flex', alignItems: 'center', mb: 2 }}>
                      <MeetingRoomIcon sx={{ fontSize: 18, mr: 1, color: 'text.secondary' }} />
                      <Typography variant="body2" color="text.secondary">
                        Due: {new Date(record.dueDate).toLocaleDateString()}
                      </Typography>
                    </Box>

                    <Divider sx={{ my: 1 }} />
                    
                    {record.status === 'BOOKED' && (
                      <Button 
                        variant="outlined" 
                        color="error" 
                        fullWidth 
                        sx={{ mt: 1 }}
                        onClick={() => handleEndBookingClick(record.id)}
                      >
                        End Booking
                      </Button>
                    )}
                  </CardContent>
                </Box>
              </Card>
            </Grid>
          );
        })}
        
        
      </Grid>
      <Button color="error" sx={{ mt: 8 }} onClick={() => {
        logout();
        navigate("/");
      }}>
        Logout
      </Button>
      <Button color="secondary" sx={{ mt: 8 }} onClick={() => {
        navigate("/");
      }}>
        Go to main page
      </Button>

      {/* Confirmation Dialog */}
      <Dialog open={openConfirm} onClose={() => setOpenConfirm(false)}>
        <DialogTitle>Finish Booking?</DialogTitle>
        <DialogContent>
          <DialogContentText>
            Do you really want to finish the booking? This action might be irreversible.
          </DialogContentText>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setOpenConfirm(false)}>Cancel</Button>
          <Button onClick={handleConfirmEndBooking} color="error" autoFocus>
            OK, Finish
          </Button>
        </DialogActions>
      </Dialog>
    </Container>
  );
};

export default BookingsPage;
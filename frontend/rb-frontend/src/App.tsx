import './App.css'
import React from 'react';
import { 
  AppBar, 
  Toolbar, 
  Typography, 
  Button, 
  Box, 
  Avatar, 
  Container, 
  Paper 
} from '@mui/material';
import { Grid, ButtonBase } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import AccountCircleIcon from '@mui/icons-material/AccountCircle';
import MeetingRoomIcon from '@mui/icons-material/MeetingRoom';
import AddHomeWorkIcon from '@mui/icons-material/AddHomeWork';
import AdminPanelSettingsIcon from '@mui/icons-material/AdminPanelSettings';
import { useAuth } from './context/AuthContext.tsx';

const HomePage = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const userRoles = (user?.roles ?? []).map((role) =>
    typeof role === "string" ? role : role.authority ?? ""
  );

  const isAdmin = userRoles.includes("ROLE_ADMIN") || user?.role === "ADMIN";
  const isStudent = userRoles.includes("ROLE_STUDENT") || user?.role === "STUDENT";
  const isLoggedIn = !!user;

  const MenuTile = ({ title, icon, path, color }) => (
    <Grid item xs={12} sm={isAdmin ? 4 : 6}>
      <ButtonBase 
        onClick={() => navigate(path)}
        sx={{ width: '100%', textAlign: 'left', borderRadius: 2 }}
      >
        <Paper 
          elevation={3} 
          sx={{ 
            p: 4, 
            width: '100%', 
            display: 'flex', 
            flexDirection: 'column', 
            alignItems: 'center',
            transition: 'transform 0.2s',
            '&:hover': { transform: 'scale(1.03)', bgcolor: '#f5f5f5' },
            borderBottom: `4px solid ${color}`
          }}
        >
          {icon}
          <Typography variant="h6" sx={{ mt: 2, fontWeight: 'bold' }}>
            {title}
          </Typography>
        </Paper>
      </ButtonBase>
    </Grid>
  );

  return (
    <Box sx={{ flexGrow: 1, width: 1 }} >
      {/* --- TOP BAR --- */}
      <AppBar position="static" sx={{ backgroundColor: '#1a1a1a' }}>
        <Toolbar sx={{ display: 'flex', justifyContent: 'space-between' }}>
          
          {/* LEFT: User Status */}
          <Box sx={{ flex: 1, display: 'flex', alignItems: 'center', pr: 8 }}>
            <Typography variant="body1" sx={{ color: '#e8e8e8' }}>
              {user ? `Logged in as: ${user.username}` : 'Unauthenticated'}
              {user && 
                <Button color="error" onClick={() => {
                  logout();
                  navigate("/");
                }}>
                  Logout
                </Button>
              }
            </Typography>
          </Box>

          {/* MIDDLE: Branding */}
          <Box sx={{ flex: 1, display: 'flex', justifyContent: 'center', pr: 8 }}>
            <Typography 
              variant="h4" 
              sx={{ 
                fontFamily: '"Cinzel", serif', // A "jail" style font or bold serif
                fontWeight: 'bold', 
                letterSpacing: 4,
                color: '#fff'
              }}
            >
              ALCATRAZ
            </Typography>
          </Box>

          {/* RIGHT: User Icon & Navigation */}
          <Box sx={{ 
            flex: 1, 
            display: 'flex', 
            flexDirection: 'column', 
            alignItems: 'flex-end',
            gap: 0.5,
            py: 1 
          }}>
            <Box sx={{ 
              display: 'flex', 
              flexDirection: 'column', 
              alignItems: 'center',
              gap: 0.5,
              py: 1 
            }}>
              <Avatar 
                alt="U" 
                src="/path-to-your-user-icon.png" // Placeholder for your image
                sx={{ 
                  width: 50, 
                  height: 50, 
                  border: '2px solid #fff',
                  bgcolor: '#fff',
                  color: '#000',
                  my: 1.2
                }} 
              >
                {!user && <AccountCircleIcon />}
              </Avatar>
              
              <Button 
                size="small" 
                variant="contained" 
                color={user ? "secondary" : "primary"}
                onClick={() => navigate(user ? '/bookings' : '/login')}
                sx={{ fontSize: '0.75rem', px: 2 }}
              >
                {user ? 'My Profile' : 'Login'}
              </Button>
            </Box>
          </Box>

        </Toolbar>
      </AppBar>

      {/* --- MAIN CONTENT --- */}
      <Container maxWidth="md" sx={{ mt: 6 }}>
        <Grid container spacing={4} justifyContent="center">
          
          {/* CASE A & B: View All Rooms (Visible to both Student and Admin) */}
          {isLoggedIn && (isAdmin || isStudent) && (
            <MenuTile 
              title="View All Rooms" 
              icon={<MeetingRoomIcon sx={{ fontSize: 50, color: '#1976d2' }} />} 
              path="/rooms" 
              color="#1976d2"
            />
          )}

          {/* CASE B: Admin-only actions */}
          {isAdmin && (
            <>
              <MenuTile 
                title="Add New Room" 
                icon={<AddHomeWorkIcon sx={{ fontSize: 50, color: '#2e7d32' }} />} 
                path="/room" 
                color="#2e7d32"
              />
              <MenuTile 
                title="Create Admin" 
                icon={<AdminPanelSettingsIcon sx={{ fontSize: 50, color: '#ed6c02' }} />} 
                path="/admin" 
                color="#ed6c02"
              />
            </>
          )}

          {/* CASE C: Not logged in actions */}
          {!isLoggedIn && (
            <MenuTile 
              title="Register as Student" 
              icon={<AdminPanelSettingsIcon sx={{ fontSize: 50, color: '#9c27b0' }} />} 
              path="/student" 
              color="#9c27b0"
            />
          )}

        </Grid>
      </Container>
    </Box>
  );
};

export default HomePage;

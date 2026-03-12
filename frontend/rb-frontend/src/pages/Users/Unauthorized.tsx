 import React from 'react';
import { useNavigate } from 'react-router-dom';
import { Container, Box, Typography, Button, Paper } from '@mui/material';
import LockPersonIcon from '@mui/icons-material/LockPerson';
import HomeIcon from '@mui/icons-material/Home';
import LoginIcon from '@mui/icons-material/Login';

const UnauthorizedPage = () => {
  const navigate = useNavigate();

  return (
    <Container maxWidth="sm">
      <Box 
        sx={{ 
          mt: 15, 
          display: 'flex', 
          flexDirection: 'column', 
          alignItems: 'center' 
        }}
      >
        <Paper 
          elevation={3} 
          sx={{ 
            p: 5, 
            textAlign: 'center', 
            borderRadius: 4,
            width: '100%' 
          }}
        >
          <LockPersonIcon color="error" sx={{ fontSize: 80, mb: 2 }} />
          
          <Typography variant="h4" gutterBottom fontWeight="bold">
            Access Denied
          </Typography>
          
          <Typography variant="body1" color="text.secondary" sx={{ mb: 4 }}>
            You cannot access this page. It looks like you don't have the necessary permissions.
          </Typography>

          <Box sx={{ display: 'flex', gap: 2, justifyContent: 'center' }}>
            <Button 
              variant="outlined" 
              startIcon={<HomeIcon />} 
              onClick={() => navigate('/')}
            >
              Go Home
            </Button>
            
            <Button 
              variant="contained" 
              startIcon={<LoginIcon />} 
              onClick={() => navigate('/login')}
            >
              Sign In
            </Button>
          </Box>
        </Paper>
      </Box>
    </Container>
  );
};

export default UnauthorizedPage;
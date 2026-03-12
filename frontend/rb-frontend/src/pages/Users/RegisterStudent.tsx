import React, { useState } from 'react';
import { 
  Container, Paper, TextField, Button, Typography, Grid, IconButton,
  MenuItem, FormControlLabel, Checkbox, Box, Divider, Alert, InputAdornment
} from '@mui/material';
import PersonAddIcon from '@mui/icons-material/PersonAdd';
import Visibility from '@mui/icons-material/Visibility';
import VisibilityOff from '@mui/icons-material/VisibilityOff';
import { Link } from "react-router-dom";
import { registerStudent } from '../../services/studentService';

const RegisterStudent = () => {
  const [formData, setFormData] = useState({
    username: '',
    password: '',
    fullName: '',
    email: '',
    age: '',
    faculty: '',
    yearOfStudy: '',
    averageGrade: '',
    degree: 'BACHELOR',
    isUniversityActive: false
  });
  const [showPassword, setShowPassword] = useState(false);
  const [status, setStatus] = useState({ type: '', msg: '' });

  const handleChange = (e) => {
    const { name, value, checked, type } = e.target;
    setFormData({
      ...formData,
      [name]: type === 'checkbox' ? checked : value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await registerStudent(formData);
      setStatus({ type: 'success', msg: 'Registration successful!' });

    } catch (err) {
      setStatus({ type: 'error', msg: 'Registration failed. Check your data.' });
    }
  };

  return (
    <Container maxWidth="md" sx={{ mt: 8, mb: 4 }}>
      <Paper elevation={4} sx={{ p: 4, borderRadius: 3 }}>
        <Box sx={{ display: 'flex', alignItems: 'center', mb: 3 }}>
          <PersonAddIcon color="primary" sx={{ fontSize: 40, mr: 2 }} />
          <Typography variant="h4" fontWeight="bold">Student Registration</Typography>
        </Box>

        {status.msg && <Alert severity={status.type} sx={{ mb: 3 }}>{status.msg}</Alert>}

        <form onSubmit={handleSubmit}>
          <Typography variant="h6" gutterBottom color="primary">Account Information</Typography>
          <Grid container spacing={2}>
            <Grid item xs={12} sm={6}>
              <TextField fullWidth label="Username" name="username" required onChange={handleChange} />
            </Grid>
            <Grid item xs={12} sm={6}>
              <TextField fullWidth label="Email" name="email" required onChange={handleChange} />
            </Grid>
            <Grid item xs={12} sm={6}>
              <TextField
                fullWidth label="Password" name="password"
                required onChange={handleChange} 
                type={showPassword ? 'text' : 'password'}
                InputProps={{
                endAdornment: (
                  <InputAdornment position="end">
                    <IconButton onClick={() => setShowPassword(!showPassword)} edge="end">
                      {showPassword ? <VisibilityOff /> : <Visibility />}
                    </IconButton>
                  </InputAdornment>
                ),
              }}
                />
            </Grid>
            <Grid item xs={12} sm={8}>
              <TextField fullWidth label="Full Name" name="fullName" required onChange={handleChange} />
            </Grid>
            <Grid item xs={12} sm={4}>
              <TextField fullWidth label="Age" name="age" type="number" required onChange={handleChange} />
            </Grid>
          </Grid>

          <Divider sx={{ my: 4 }} />

          <Typography variant="h6" gutterBottom color="primary">Academic Profile</Typography>
          <Grid container spacing={2}>
            <Grid item xs={12} sm={6}>
              <TextField fullWidth label="Faculty" name="faculty" required onChange={handleChange} />
            </Grid>
            <Grid item xs={12} sm={3}>
              <TextField fullWidth select label="Degree" name="degree" value={formData.degree} onChange={handleChange}>
                <MenuItem value="BACHELOR">Bachelor</MenuItem>
                <MenuItem value="MASTER">Master</MenuItem>
                <MenuItem value="DOCTORATE">Doctorate</MenuItem>
              </TextField>
            </Grid>
            <Grid item xs={12} sm={3}>
              <TextField fullWidth label="Year of Study" name="yearOfStudy" type="number" required onChange={handleChange} />
            </Grid>
            <Grid item xs={12} sm={6}>
              <TextField fullWidth label="Average Grade" name="averageGrade" type="number" inputProps={{ step: "0.01" }} required onChange={handleChange} />
            </Grid>
            <Grid item xs={12}>
              <FormControlLabel
                control={<Checkbox name="isUniversityActive" checked={formData.isUniversityActive} onChange={handleChange} />}
                label="I am active in university life (Volunteer, Student Union, etc.)"
              />
            </Grid>
          </Grid>

          <Box sx={{ mt: 4 }}>
            <Button type="submit" variant="contained" size="large" fullWidth sx={{ py: 1.5, fontSize: '1.1rem', borderRadius: 2 }}>
              Create Account
            </Button>
          </Box>

          <Link to="/login">Go to login page</Link>
        </form>
      </Paper>
    </Container>
  );
};

export default RegisterStudent;
import { useState } from 'react';
import { 
  TextField, Button, Checkbox, FormControlLabel, 
  FormGroup, Typography, Box, Grid, Paper, Divider 
} from '@mui/material';
import CloudUploadIcon from '@mui/icons-material/CloudUpload';
import { addRoom } from '../../services/roomService';

// The fixed order of facilities defined by your backend logic
const FACILITY_NAMES = ["Kettle", "Iron Table", "Balcony", "Minibar", "WiFi", "Air Conditioning"];

const AddRoom = () => {
  const [roomData, setRoomData] = useState({
    name: '',
    capacity: 0,
    description: '',
    cost: 0,
    floorNo: 0,
    image: null
  });

  const [selectedFacilities, setSelectedFacilities] = useState(
    new Array(FACILITY_NAMES.length).fill(false) // State as boolean array for easy UI toggling
  );

  const [image, setImage] = useState(null);

  const handleInputChange = (e : any) => {
    const { name, value } = e.target;
    setRoomData({ ...roomData, [name]: value });
  };

  const handleFacilityChange = (index : any) => {
    const updated = [...selectedFacilities];
    updated[index] = !updated[index];
    setSelectedFacilities(updated);
  };

  const handleSubmit = async (e : any) => {
    e.preventDefault();

    // Convert boolean array [true, false] to int array [1, 0]
    const facilitiesBinary = selectedFacilities.map(val => (val ? 1 : 0));

    // Prepare Multipart FormData for the backend
    const formData = new FormData();
    formData.append('name', roomData.name);
    formData.append('capacity', String(roomData.capacity));
    formData.append('description', roomData.description);
    formData.append('cost', String(roomData.cost));
    formData.append('floorNo', String(roomData.floorNo));
    formData.append('facilities', JSON.stringify(facilitiesBinary));
    if (image) formData.append('image', image);


    try {
      let response = await addRoom(formData);

      alert('Room added successfully!');
      console.log(response);
    } catch (error) {
      alert("Failed to add a room");
      console.log(error)
    }
  };

  return (
    <Box sx={{ maxWidth: 540, mx: 'auto', mt: 4 }}>
        <Paper elevation={3} sx={{ p: 4 }}>
        <Typography variant="h5" gutterBottom>Add New Room</Typography>
        <form onSubmit={handleSubmit}>
            <Grid container spacing={2} direction={'column'}>
                <Grid columns={12}>
                    <TextField fullWidth label="Room Name" name="name" onChange={handleInputChange} required />
                </Grid>
                <Grid columns={12}>
                    <TextField fullWidth multiline rows={3} label="Description" name="description" onChange={handleInputChange} />
                </Grid>
                <Grid columns={6}>
                    <TextField fullWidth type="number" label="Capacity" name="capacity" onChange={handleInputChange} />
                </Grid>
                <Grid columns={6}>
                    <TextField fullWidth type="number" label="Cost per Month" name="cost" onChange={handleInputChange} />
                </Grid>
                <Grid columns={6}>
                    <TextField fullWidth type="number" label="Floor Number" name="floorNo" onChange={handleInputChange} />
                </Grid>

                <Grid columns={12}>
                    <Divider sx={{ my: 2 }} />
                    <Typography variant="subtitle1">Facilities</Typography>
                    <FormGroup row>
                    {FACILITY_NAMES.map((name, index) => (
                        <FormControlLabel
                        key={name}
                        control={<Checkbox checked={selectedFacilities[index]} onChange={() => handleFacilityChange(index)} />}
                        label={name}
                        />
                    ))}
                    </FormGroup>
                </Grid>

                <Grid columns={12}>
                    <Button
                        component="label"
                        variant="outlined"
                        startIcon={<CloudUploadIcon />}
                        sx={{ mt: 1 }}
                    >
                    Upload Room Image
                    <input type="file" hidden accept="image/*" onChange={(e) => setImage(e.target.files[0])} />
                    </Button>
                    {image && <Typography variant="caption" display="block">{image.name}</Typography>}
                </Grid>

                <Grid columns={12}>
                    <Button fullWidth variant="contained" color="primary" type="submit" sx={{ mt: 2 }}>
                    Create Room
                    </Button>
                </Grid>
            </Grid>
        </form>
        </Paper>
    </Box>
  );
};

export default AddRoom;
import React, { useState, useEffect } from 'react';
import { 
  TextField, Button, Checkbox, FormControlLabel, DialogContentText,
  FormGroup, Typography, Box, Grid, Paper, Divider, Dialog, DialogActions,
  DialogContent, DialogTitle
} from '@mui/material';
import CloudUploadIcon from '@mui/icons-material/CloudUpload';
import { getRoomById, updateRoom } from '../../services/roomService';
import { useRoomContext } from '../../context/RoomContext';
import { useNavigate } from 'react-router-dom';

// The fixed order of facilities defined by your backend logic
const FACILITY_NAMES = ["Kettle", "Iron Table", "Balcony", "Minibar", "Wi-Fi", "Air Conditioning"];

const EditRoom = () => {
  const [roomData, setRoomData] = useState({
    id: 0,
    name: '',
    capacity: 0,
    description: '',
    cost: 0,
    floorNo: 0,
    image: null,
  });
  const { roomEdited } = useRoomContext();
  const [loading, setLoading] = useState(true);
  const [openConfirm, setOpenConfirm] = useState(false);
  const [successfulOperation, setSuccessfulOperation] = useState(false);
  const navigate = useNavigate();
  
  useEffect(() => {
    const fetchRoom = async () => {
        setLoading(true);
        const roomOld = await getRoomById(roomEdited.id);

        setRoomData({...roomData,
            id: roomOld.id,
            name: roomOld.name,
            capacity: roomOld.capacity,
            description: roomOld.description,
            cost: roomOld.cost,
            floorNo: roomOld.floorNo,
        });

        setSelectedFacilities(getFacilitiesArray(roomOld.facilityNames));

        setLoading(false);
    };
    fetchRoom();
  }, [roomEdited]);

  const getFacilitiesArray = (arr : any) => {
    const SELECTED_FACILITIES = new Array(FACILITY_NAMES.length).fill(false);

    for (let i = 0; i < arr.length; i++) {
      console.log(arr[i]);
      const facilityReturned = arr[i];

      for (let j = 0; j < FACILITY_NAMES.length; j++) {
        const facilityChecked = FACILITY_NAMES[j];
        if(facilityChecked == facilityReturned) SELECTED_FACILITIES[j] = true;
      }
    }

    return SELECTED_FACILITIES;
  };

  const [selectedFacilities, setSelectedFacilities] = useState(
    new Array(FACILITY_NAMES.length).fill(false)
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
    const facilities = new Array<String>();
    for (let i = 0; i < selectedFacilities.length; i++) {
      if (selectedFacilities[i]) facilities.push(FACILITY_NAMES[i]);
    }

    // Prepare Multipart FormData for the backend
    const formData = new FormData();
    formData.append('id', String(roomData.id));
    formData.append('name', roomData.name);
    formData.append('capacity', String(roomData.capacity));
    formData.append('description', roomData.description);
    formData.append('cost', String(roomData.cost));
    formData.append('floorNo', String(roomData.floorNo));
    if (image) formData.append('image', image);


    try {
      let response = await updateRoom(formData, JSON.stringify(facilities));

      setSuccessfulOperation(true);
      setOpenConfirm(true);
      console.log(response);
    } catch (error) {
      setSuccessfulOperation(false);
      setOpenConfirm(true);
      console.log(error)
    }
  };
  if (loading) return <p>Loading...</p>;

  return (
    <Box sx={{ maxWidth: 540, mx: 'auto', mt: 4 }}>
        <Paper elevation={3} sx={{ p: 4 }}>
        <Typography variant="h5" gutterBottom>Edit a room {roomData.name} info</Typography>
        <form onSubmit={handleSubmit}>
            <Grid container spacing={2} direction={'column'}>
                <Grid columns={12}>
                    <TextField fullWidth multiline rows={3} label="Description" name="description" defaultValue={roomData.description} onChange={handleInputChange}/>
                </Grid>
                <Grid columns={6}>
                    <TextField fullWidth type="number" label="Capacity" name="capacity" defaultValue={roomData.capacity} onChange={handleInputChange} />
                </Grid>
                <Grid columns={6}>
                    <TextField fullWidth type="number" label="Cost per Month" name="cost" defaultValue={roomData.cost} onChange={handleInputChange} />
                </Grid>
                <Grid columns={6}>
                    <TextField fullWidth type="number" label="Floor Number" name="floorNo" defaultValue={roomData.floorNo} onChange={handleInputChange} />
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
                    <Button fullWidth variant="contained" color="secondary" type="submit" sx={{ mt: 2 }}>
                    Update room
                    </Button>
                </Grid>
            </Grid>
        </form>

        <Dialog open={openConfirm} onClose={() => setOpenConfirm(false)}>
          { successfulOperation && <DialogTitle>Room successfully updated</DialogTitle> }
          { !successfulOperation && <DialogTitle>Error updating room</DialogTitle> }

          { successfulOperation &&
          <DialogContent>
            Room <i><b>{roomData.name}</b></i> was successfully updated
          </DialogContent>}

          {!successfulOperation &&
          <DialogContent>
            Error updating room <i><b>{roomData.name}</b></i>
          </DialogContent>}

          <DialogActions>
            {successfulOperation && 
            <Button onClick={() => {setOpenConfirm(false); navigate("/rooms")}}>Ok, nice, finish</Button>}

            {!successfulOperation && 
            <Button onClick={() => setOpenConfirm(false)} color="error" autoFocus>
              Try again
            </Button>}
          </DialogActions>
        </Dialog>
        </Paper>
    </Box>
  );
};

export default EditRoom;
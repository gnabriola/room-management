import Button from '@mui/material/Button';
import { NumberField } from '@base-ui/react/number-field';
import Container from '@mui/material/Container';

function AddRoom() {
    const style_main_div = { "width": "100%", "height" : "100px", "background-color" : "blue" } as React.CSSProperties;

    return (
        <>
            <div style={style_main_div}>
                 <Button variant="contained">Contained</Button>
                 {
                    // need react routing!
                 }
            </div>
        </>
    );
}

export default AddRoom
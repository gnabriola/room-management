import api from "./api"

export const addFloor = async (formData : any) {

    const response = await api.post("/floor", formData,
        headers: 
    )

}
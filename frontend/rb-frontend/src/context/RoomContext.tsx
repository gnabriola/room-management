import { createContext, useContext, useState, type ReactNode } from "react";

type Room = {
  id: Number | null;
};

type RoomContextType = {
  roomEdited: Room | null;
  setRoomTBE: (id : Number) => void;
  removeRoomTBE: () => void;
};

const RoomContext = createContext<RoomContextType | undefined>(undefined);

export const RoomProvider = ({ children }: { children: ReactNode }) => {
  
  const [roomEdited, setRoom] = useState<Room | null>(() => {
    const savedRoom = sessionStorage.getItem("roomEdited");
    return savedRoom ? { id : Number(savedRoom) } : null;
  });

  const setRoomTBE = (id : Number | null) => {
    setRoom( { id : id } );
    if (id) sessionStorage.setItem("roomEdited", String(id));
  };

  const removeRoomTBE = () => {
    setRoom( null );
    sessionStorage.removeItem("roomEdited");
  };

  return (
    <RoomContext.Provider value={{ roomEdited, setRoomTBE, removeRoomTBE }}>
      {children}
    </RoomContext.Provider>
  );
};

export const useRoomContext = (): RoomContextType => {
  const context = useContext(RoomContext);
  if (!context) throw new Error("useRoomContext must be used within AuthProvider");
  return context;
};
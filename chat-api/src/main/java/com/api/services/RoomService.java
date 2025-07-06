package com.api.services;

import java.util.List;

import com.api.entities.Message;
import com.api.entities.Room;

public interface RoomService {
	
	Room creatRoom(String roomId);
	
	Room getRoom(String roomId) ;
	
	List<Message> geAllMessage(String roomId);

}

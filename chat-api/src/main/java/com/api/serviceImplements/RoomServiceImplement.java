package com.api.serviceImplements;

import java.util.List;
import org.springframework.stereotype.Service;
import com.api.entities.Message;
import com.api.entities.Room;
import com.api.repositories.RoomRepository;
import com.api.services.RoomService;

@Service
public class RoomServiceImplement implements RoomService {

	private RoomRepository roomRepository;

	public RoomServiceImplement(RoomRepository roomRepository) {
		this.roomRepository = roomRepository;
	}

	@Override
	public Room creatRoom(String roomId) {
		// create new room
		Room room = new Room();
		room.setRoomId(roomId);
		Room savedRoom = roomRepository.save(room);
		return savedRoom;

	}


	@Override
	public Room getRoom(String roomId) {
		Room room = this.roomRepository.findByRoomId(roomId);

		if (room == null) {

			throw new RuntimeException("Room not found");
		}

		return room;
	}

	@Override
	public List<Message> geAllMessage(String roomId) {

		Room room = this.roomRepository.findByRoomId(roomId);

		if (room == null) {

			throw new RuntimeException("Room not found");
		}

		List<Message> messages = room.getMessages();

		return messages;
	}

}

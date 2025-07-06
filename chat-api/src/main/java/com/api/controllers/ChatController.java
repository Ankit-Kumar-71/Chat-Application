package com.api.controllers;

import java.time.LocalDateTime;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;

import com.api.entities.Message;
import com.api.entities.Room;
import com.api.playload.MessageRequest;
import com.api.repositories.RoomRepository;

@Controller
@CrossOrigin("http://localhost:5173")
public class ChatController {

	private RoomRepository roomRepository;

	public ChatController(RoomRepository roomRepository) {
		this.roomRepository = roomRepository;
	}

	// For sending and receiving message
	@MessageMapping("/message/{roomId}")
	@SendTo("/topic/room/{roomId}")
	public Message sendMessage(@DestinationVariable String roomId, @RequestBody MessageRequest request) {

		Room room = this.roomRepository.findByRoomId(request.getRoomId());

		Message message = new Message();
		message.setContent(request.getContent());
		message.setSender(request.getSender());
		message.setTime(LocalDateTime.now());

		if (room != null) {
			room.getMessages().add(message);
			this.roomRepository.save(room);
		} else {
			throw new RuntimeException("room not found");
		}

		return message;

	}

}

package com.api.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.entities.Message;
import com.api.entities.Room;
import com.api.repositories.RoomRepository;
import com.api.services.RoomService;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin("http://localhost:5173")
public class RoomController {

	private RoomService roomService;

	private RoomRepository roomRepository;


	public RoomController(RoomService roomService,RoomRepository roomRepository) {
		this.roomService = roomService;
		this.roomRepository = roomRepository;
	}

	// create room
	@PostMapping
	public ResponseEntity<?> createRoom(@RequestBody String roomId) {

		if (roomRepository.findByRoomId(roomId) != null) {
			// room is already there
			return ResponseEntity.badRequest().body("Room already exists!");

		}

		Room createRoom = this.roomService.creatRoom(roomId);
		return ResponseEntity.status(HttpStatus.CREATED).body(createRoom);

	}

	// get room
	@GetMapping("/{roomId}")
	public ResponseEntity<Room> joinRoom(@PathVariable String roomId) {
		Room room = this.roomService.getRoom(roomId);
		return new ResponseEntity<Room>(room, HttpStatus.FOUND);
	}

	// get message of room

	@GetMapping("/{roomId}/messages")
	public ResponseEntity<List<Message>> getMessages(@PathVariable String roomId,
			@RequestParam(value = "page", defaultValue = " 0 ", required = false) int page,
			@RequestParam(value = "size", defaultValue = " 20 ", required = false) int size) {

		List<Message> messages = this.roomService.geAllMessage(roomId);

		int start = Math.max(0, messages.size() - (page + 1) * size);
		int end = Math.min(messages.size(), start + size);
		List<Message> paginatedMessages = messages.subList(start, end);
		return ResponseEntity.ok(paginatedMessages);
	}

}

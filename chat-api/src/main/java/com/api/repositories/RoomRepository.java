package com.api.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.api.entities.Room;

public interface RoomRepository extends MongoRepository<Room, String> {

	// get room using room id
	Room findByRoomId(String roomId);

}

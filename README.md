# Chat Application
 
A real-time, room-based chat app. Users create or join a room by its room ID and exchange messages instantly. The React frontend talks to a Spring Boot backend over REST (for rooms and history) and WebSocket/STOMP (for live messages), and messages are stored in MongoDB.
 
## Features
 
- Create a new chat room or join an existing one using a room ID
- Real-time messaging with WebSocket (STOMP over SockJS)
- Message history loaded when you enter a room, with paginated API support
- Messages persisted in MongoDB
- Relative timestamps ("5 minutes ago") and auto-scroll to the latest message
- Toast notifications for connection, join and error states
- Responsive UI built with Tailwind CSS
## Tech Stack
 
| Layer    | Technology                                                                 |
|----------|----------------------------------------------------------------------------|
| Frontend | React 19, Vite 6, Tailwind CSS 4, React Router 7, Axios, STOMP.js, SockJS  |
| Backend  | Java 17, Spring Boot, Spring Web, Spring WebSocket, Spring Data MongoDB, Lombok, Maven |
| Database | MongoDB                                                                    |
 
## Project Structure
 
```
Chat-Application/
├── chat-api/                          # Spring Boot backend
│   └── src/main/java/com/api/
│       ├── ChatApiApplication.java
│       ├── config/WebSocketConfig.java        # STOMP endpoint + broker
│       ├── controllers/
│       │   ├── ChatController.java            # WebSocket message handler
│       │   └── RoomController.java            # REST endpoints for rooms
│       ├── entities/                          # Room, Message (MongoDB)
│       ├── playload/MessageRequest.java
│       ├── repositories/RoomRepository.java
│       └── services/ + serviceImplements/
└── chat-app/                          # React + Vite frontend
    └── src/
        ├── components/                # JoinCreateChat.jsx, ChatPage.jsx
        ├── config/                    # AxiosHelper.js, Routes.jsx, helper.js
        ├── context/ChatContext.jsx    # shared room / user state
        └── services/RoomService.js    # REST API calls
```
 
## Prerequisites
 
- JDK 17+
- Node.js 18+ and npm
- MongoDB running locally (default `mongodb://localhost:27017`) or a MongoDB Atlas connection string
## Getting Started
 
### 1. Clone
 
```bash
git clone https://github.com/Ankit-Kumar-71/Chat-Application.git
cd Chat-Application
```
 
### 2. Configure the backend
 
The repository does not include an `application.properties` file, so create `chat-api/src/main/resources/application.properties`:
 
```properties
server.port=8080
 
spring.data.mongodb.uri=mongodb://localhost:27017/chat
```
 
The frontend calls `http://localhost:8080`, so keep the port at 8080 unless you also change `chat-app/src/config/AxiosHelper.js`. For Atlas, replace the URI with your connection string and keep credentials out of version control.
 
### 3. Run the backend
 
```bash
cd chat-api
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```
 
### 4. Run the frontend
 
```bash
cd chat-app
npm install
npm run dev
```
 
Open `http://localhost:5173`. The backend only allows requests and WebSocket connections from this origin.
 
### 5. Try it
 
Open the app in two browser windows, create a room in one, join it by the same room ID in the other, and start chatting.
 
## API Reference
 
### REST (`http://localhost:8080/api/rooms`)
 
| Method | Endpoint                         | Description                                                |
|--------|----------------------------------|------------------------------------------------------------|
| POST   | `/api/rooms`                     | Create a room. Body is the plain-text room ID (`Content-Type: text/plain`). Returns `201`, or `400` if it exists. |
| GET    | `/api/rooms/{roomId}`            | Get a room by ID                                           |
| GET    | `/api/rooms/{roomId}/messages`   | Get messages, newest page first. Query params: `page` (default 0), `size` (default 20) |
 
### WebSocket (STOMP over SockJS)
 
| Item                        | Value                           |
|-----------------------------|---------------------------------|
| Connect endpoint            | `/chat`                         |
| Send messages to            | `/app/message/{roomId}`         |
| Subscribe to messages from  | `/topic/room/{roomId}`          |
 
Message payload sent by the client:
 
```json
{
  "roomId": "room-1",
  "sender": "Ankit",
  "content": "Hello!"
}
```
 
Message broadcast to subscribers:
 
```json
{
  "sender": "Ankit",
  "content": "Hello!",
  "time": "2026-11-26T21:20:00"
}
```
 
## Known Limitations
 
- Messages are stored as an array inside each room document, so a very active room will grow one large document, and two messages arriving at the same moment can overwrite each other.
- There are no user accounts or authentication. Anyone who knows a room ID can join.
- The attach-file button in the chat UI is not wired up to any backend feature.
- API URL, CORS and WebSocket origins are hard-coded for local development.
- The pagination defaults in `RoomController` contain stray spaces (`" 0 "`, `" 20 "`) and may fail when `page` and `size` are omitted. The frontend avoids this by always sending both.
## Scripts
 
**Frontend** (`chat-app/`)
 
| Command           | Description                |
|-------------------|----------------------------|
| `npm run dev`     | Start the Vite dev server  |
| `npm run build`   | Production build           |
| `npm run lint`    | Run ESLint                 |
| `npm run preview` | Preview the build          |
 
**Backend** (`chat-api/`)
 
| Command                    | Description    |
|----------------------------|----------------|
| `./mvnw spring-boot:run`   | Run the API    |
| `./mvnw test`              | Run tests      |
| `./mvnw clean package`     | Build the JAR  |
 
## License
 
No license specified yet. Add one (for example MIT) before sharing the project publicly.
 

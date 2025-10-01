package ass4;
import java.util.*;

class ChatRoom {
    private String name;
    private List<String> users;

    public ChatRoom(String name) {
        this.name = name;
        this.users = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addUser(String username) {
        users.add(username);
        System.out.println(username + " joined " + name);
    }

    public void removeUser(String username) {
        users.remove(username);
        System.out.println(username + " left " + name);
    }

    public void broadcast(String message) {
        System.out.println("[" + name + "] " + message);
    }
}

class ChatServer {
    private Map<String, ChatRoom> rooms;

    public ChatServer() {
        rooms = new HashMap<>();
    }

    public void addRoom(String roomName) {
        if (!rooms.containsKey(roomName)) {
            rooms.put(roomName, new ChatRoom(roomName));
            System.out.println("Room '" + roomName + "' created.");
        } else {
            System.out.println("Room '" + roomName + "' already exists.");
        }
    }

    public ChatRoom getRoom(String roomName) {
        return rooms.get(roomName);
    }

    public void listRooms() {
        System.out.println("Available chat rooms:");
        for (String room : rooms.keySet()) {
            System.out.println("- " + room);
        }
    }
}

public class ChatApp {
    public static void main(String[] args) {
        ChatServer server = new ChatServer();

        server.addRoom("General");
        server.addRoom("Tech");
        server.addRoom("Gaming");

        server.listRooms();

        ChatRoom techRoom = server.getRoom("Tech");
        techRoom.addUser("Alice");
        techRoom.addUser("Bob");
        techRoom.broadcast("Welcome to the Tech room!");
    }
}

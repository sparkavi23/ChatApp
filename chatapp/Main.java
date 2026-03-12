package com.chatapp;

import com.chatapp.dao.ChatRoomDAO;
import com.chatapp.dao.impl.ChatRoomDAOImpl;
import com.chatapp.models.ChatRoom;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChatRoomDAO chatRoomDAO = new ChatRoomDAOImpl();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("===== Chat Room Management System =====");

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Chat Room");
            System.out.println("2. Get Chat Room by ID");
            System.out.println("3. List All Chat Rooms");
            System.out.println("4. Delete Chat Room");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Room ID: ");
                    String roomId = scanner.nextLine();
                    System.out.print("Enter User A: ");
                    String userA = scanner.nextLine();
                    System.out.print("Enter User B: ");
                    String userB = scanner.nextLine();

                    ChatRoom newRoom = new ChatRoom();
                    newRoom.setRoomId(roomId);
                    newRoom.setUserA(userA);
                    newRoom.setUserB(userB);
                    newRoom.setCreatedAt(System.currentTimeMillis());

                    chatRoomDAO.addChatRoom(newRoom);
                    System.out.println("✅ Chat Room added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Room ID to fetch: ");
                    String fetchId = scanner.nextLine();
                    ChatRoom fetched = chatRoomDAO.getChatRoomById(fetchId);
                    if (fetched != null) {
                        System.out.println("\nChat Room Found:");
                        System.out.println("Room ID: " + fetched.getRoomId());
                        System.out.println("User A: " + fetched.getUserA());
                        System.out.println("User B: " + fetched.getUserB());
                        System.out.println("Created At: " + fetched.getCreatedAt());
                    } else {
                        System.out.println("❌ No chat room found with ID: " + fetchId);
                    }
                    break;

                case 3:
                    System.out.println("\nAll Chat Rooms:");
                    List<ChatRoom> rooms = chatRoomDAO.getAllChatRooms();
                    if (rooms.isEmpty()) {
                        System.out.println("No chat rooms found.");
                    } else {
                        for (ChatRoom room : rooms) {
                            System.out.println("--------------------------------");
                            System.out.println("Room ID: " + room.getRoomId());
                            System.out.println("User A: " + room.getUserA());
                            System.out.println("User B: " + room.getUserB());
                            System.out.println("Created At: " + room.getCreatedAt());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Room ID to delete: ");
                    String deleteId = scanner.nextLine();
                    chatRoomDAO.deleteChatRoom(deleteId);
                    System.out.println("✅ Chat Room deleted (if it existed).");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}

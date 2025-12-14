/*
 * Server.java
 * Multi-threaded TCP calculation server.
 * Listens on port 5000 and accepts multiple clients concurrently.
 * Protocol (client -> server):
 * NUMBER : <value>
 * NUMBER : <value>
 * OPERATOR : + | - | * | /
 *
 * Server responses:
 * RESULT : <value>
 * ERROR : <description>
 *
 * Middle-style: clean, commented, and teacher-friendly.
 */

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static final int DEFAULT_PORT = 5000;

    public static void main(String[] args) {
        int port = DEFAULT_PORT;
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid port number. Using default: " + DEFAULT_PORT);
            }
        }
        
        System.out.println("Starting calculation server on port " + port + "...");
        System.out.println("Server will accept connections from any IP address");
        Logger.init("logs.txt");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is ready and listening...");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getRemoteSocketAddress());
                // For each connected client, spawn a new thread with ClientHandler
                Thread t = new Thread(new ClientHandler(clientSocket));
                t.start();
            }
        } catch (IOException e) {
            System.err.println("Server exception: " + e.getMessage());
        }
    }
}

/*
 * Client.java
 * Simple Java TCP client for the calculation server.
 * Reads two numbers and an operator from the console, sends the 3-line protocol,
 * then prints the server response.
 */

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static final String DEFAULT_HOST = "127.0.0.1";
    public static final int DEFAULT_PORT = 5000;

    public static void main(String[] args) {
        String host = DEFAULT_HOST;
        int port = DEFAULT_PORT;
        
        if (args.length > 0) {
            host = args[0];
        }
        if (args.length > 1) {
            try {
                port = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid port number. Using default: " + DEFAULT_PORT);
            }
        }
        
        System.out.println("Connecting to server at " + host + ":" + port);
        System.out.println("Type 'exit' or 'quit' to disconnect\n");
        
        Scanner sc = new Scanner(System.in);

        try (Socket socket = new Socket(host, port);
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected successfully!\n");
            
            while (true) {
                System.out.print("Enter number 1 (or 'exit' to quit): ");
                String n1 = sc.nextLine().trim();
                
                if (n1.equalsIgnoreCase("exit") || n1.equalsIgnoreCase("quit")) {
                    System.out.println("Disconnecting...");
                    break;
                }
                
                System.out.print("Enter number 2: ");
                String n2 = sc.nextLine().trim();
                
                if (n2.equalsIgnoreCase("exit") || n2.equalsIgnoreCase("quit")) {
                    System.out.println("Disconnecting...");
                    break;
                }
                
                System.out.print("Enter operator (+ - * /): ");
                String op = sc.nextLine().trim();
                
                if (op.equalsIgnoreCase("exit") || op.equalsIgnoreCase("quit")) {
                    System.out.println("Disconnecting...");
                    break;
                }

                out.write("NUMBER : " + n1 + "\n");
                out.write("NUMBER : " + n2 + "\n");
                out.write("OPERATOR : " + op + "\n");
                out.flush();

                String response = in.readLine();
                if (response != null) {
                    System.out.println("Server response: " + response);
                } else {
                    System.out.println("No response from server. Connection closed.");
                    break;
                }
                System.out.println();
            }
            
            System.out.println("Connection closed.");
        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

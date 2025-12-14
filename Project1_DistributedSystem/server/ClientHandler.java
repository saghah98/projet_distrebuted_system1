/*
 * ClientHandler.java
 * Handles a single client connection on its own thread.
 * Performs parsing, validation, computation and logging.
 */

import java.io.*;
import java.net.Socket;
import java.text.DecimalFormat;
import java.time.LocalDateTime;

public class ClientHandler implements Runnable {
    private Socket socket;
    private static final DecimalFormat df = new DecimalFormat("#.######");

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        String clientInfo = socket.getRemoteSocketAddress().toString();
        Logger.log(LocalDateTime.now().toString() + " " + clientInfo + " -> CONNECTED");
        
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))) {

            // Keep processing requests until client disconnects
            while (true) {
                // Read expected three lines according to protocol
                String line1 = in.readLine();
                String line2 = in.readLine();
                String line3 = in.readLine();

                String timeStamp = LocalDateTime.now().toString();
                
                // If client disconnects, exit the loop
                if (line1 == null || line2 == null || line3 == null) {
                    if (line1 == null && line2 == null && line3 == null) {
                        // Clean disconnect
                        Logger.log(timeStamp + " " + clientInfo + " -> DISCONNECTED");
                    } else {
                        String err = "ERROR : Incomplete input (expected 3 lines).";
                        out.write(err + "\n");
                        out.flush();
                        Logger.log(timeStamp + " " + clientInfo + " -> INCOMPLETE_INPUT");
                    }
                    break;
                }

            String num1Str = parseField(line1, "NUMBER");
            String num2Str = parseField(line2, "NUMBER");
            String opStr = parseField(line3, "OPERATOR");

            if (num1Str == null || num2Str == null) {
                String errMsg = "ERROR : Format error. Expected 'NUMBER : <value>' lines.";
                out.write(errMsg + "\n");
                out.flush();
                Logger.log(timeStamp + " " + clientInfo + " -> FORMAT_ERROR_NUMBER");
                return;
            }
            if (opStr == null) {
                String errMsg = "ERROR : Format error. Expected 'OPERATOR : <op>'.";
                out.write(errMsg + "\n");
                out.flush();
                Logger.log(timeStamp + " " + clientInfo + " -> FORMAT_ERROR_OPERATOR");
                return;
            }

            double a, b;
            try {
                a = Double.parseDouble(num1Str.trim());
                b = Double.parseDouble(num2Str.trim());
            } catch (NumberFormatException e) {
                String errMsg = "ERROR : Non-numeric value.";
                out.write(errMsg + "\n");
                out.flush();
                Logger.log(timeStamp + " " + clientInfo + " -> NON_NUMERIC");
                return;
            }

            String op = opStr.trim();
            String response;
            try {
                switch (op) {
                    case "+":
                        response = "RESULT : " + df.format(a + b);
                        Logger.log(timeStamp + " " + clientInfo + " -> " + a + " + " + b + " = " + df.format(a + b));
                        break;
                    case "-":
                        response = "RESULT : " + df.format(a - b);
                        Logger.log(timeStamp + " " + clientInfo + " -> " + a + " - " + b + " = " + df.format(a - b));
                        break;
                    case "*":
                        response = "RESULT : " + df.format(a * b);
                        Logger.log(timeStamp + " " + clientInfo + " -> " + a + " * " + b + " = " + df.format(a * b));
                        break;
                    case "/":
                        if (b == 0.0) {
                            response = "ERROR : Division by zero";
                            Logger.log(timeStamp + " " + clientInfo + " -> " + a + " / " + b + " = DIV_BY_ZERO");
                        } else {
                            response = "RESULT : " + df.format(a / b);
                            Logger.log(timeStamp + " " + clientInfo + " -> " + a + " / " + b + " = " + df.format(a / b));
                        }
                        break;
                    default:
                        response = "ERROR : Invalid operator. Use + - * /";
                        Logger.log(timeStamp + " " + clientInfo + " -> INVALID_OPERATOR:" + op);
                        break;
                }
            } catch (Exception e) {
                response = "ERROR : Internal server error";
                Logger.log(timeStamp + " " + clientInfo + " -> EXCEPTION:" + e.getMessage());
            }

            out.write(response + "\n");
            out.flush();
            
            } // end of while loop

        } catch (IOException e) {
            Logger.log(LocalDateTime.now().toString() + " " + clientInfo + " -> CONNECTION_ERROR: " + e.getMessage());
        } finally {
            try { socket.close(); } catch (IOException ignored) {}
        }
    }

    // Helper: parse "FIELD : value" and return value if field name matches
    private String parseField(String line, String fieldName) {
        if (line == null) return null;
        String[] parts = line.split(":", 2);
        if (parts.length != 2) return null;
        if (!parts[0].trim().equalsIgnoreCase(fieldName)) return null;
        return parts[1].trim();
    }
}

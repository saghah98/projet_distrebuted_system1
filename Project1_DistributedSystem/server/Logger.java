/*
 * Logger.java
 * Simple thread-safe logger that appends to a text file.
 * Each log entry includes a timestamp and a short message.
 */

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {
    private static String filename = "logs.txt";

    public static synchronized void init(String fname) {
        if (fname != null && !fname.isEmpty()) {
            filename = fname;
        }
        // create file if it doesn't exist
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(filename, true)))) {
            // keep empty
        } catch (IOException e) {
            System.err.println("Logger init error: " + e.getMessage());
        }
    }

    public static synchronized void log(String message) {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(filename, true)))) {
            pw.println("[" + java.time.LocalDateTime.now().toString() + "] " + message);
        } catch (IOException e) {
            System.err.println("Logging failed: " + e.getMessage());
        }
    }
}

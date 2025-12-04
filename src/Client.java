import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Client program for basic TCP socket communication.
 * It connects to the server on port 6666, sends a message,
 * reads the server's reply, and closes the connection.
 */
public class Client {
    // The host and port number of the server
    private static final String SERVER_HOST = "localhost";
    private static final int PORT = 6666;

    public static void main(String[] args) {
        // Use try-with-resources to ensure Socket is closed automatically
        try (Socket socket = new Socket(SERVER_HOST, PORT)) {
            System.out.println("Connected to server at " + SERVER_HOST + ":" + PORT);

            // Setup streams for communication
            // For sending output to the server
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true); // 'true' enables auto-flush
            // For reading input from the server
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 1. Send message to server
            String clientMessage = "Greeting from the Client!";
            out.println(clientMessage);
            System.out.println("Sent message to server: " + clientMessage);

            // 2. Read response from server
            String serverResponse = in.readLine();
            if (serverResponse != null) {
                System.out.println("Response received from server: " + serverResponse);
            }

        } catch (IOException e) {
            // Handle exceptions like connection refused, server offline, etc.
            System.err.println("Could not connect to the server: " + e.getMessage());
            System.err.println("Ensure the Server program is running before running the Client.");
        }
    }
}
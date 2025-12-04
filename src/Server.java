import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Server program for basic TCP socket communication.
 * It listens on port 6666, accepts one client, reads a message,
 * sends a reply, and closes the connection.
 */
public class Server {
    // The port number the server will listen on
    private static final int PORT = 6666;

    public static void main(String[] args) {
        // Use try-with-resources to ensure ServerSocket and Socket are closed automatically
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started. Listening on port " + PORT + "...");

            // 1. Wait for a client connection
            System.out.println("Waiting for client connection...");
            try (Socket clientSocket = serverSocket.accept()) {
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Setup streams for communication
                // For reading input from the client
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                // For writing output back to the client
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true); // 'true' enables auto-flush

                // 2. Read message from client
                String clientMessage = in.readLine();
                if (clientMessage != null) {
                    System.out.println("Message received from client: " + clientMessage);
                }

                // 3. Send message back to client
                String serverReply = "Hello Client! Your message was received successfully.";
                out.println(serverReply);
                System.out.println("Sent response to client: " + serverReply);

            } catch (IOException e) {
                System.err.println("Error establishing connection or during communication with client: " + e.getMessage());
            }

        } catch (IOException e) {
            // Handle exceptions like port already in use or unable to start server
            System.err.println("Could not listen on port " + PORT + ": " + e.getMessage());
        }
    }
}
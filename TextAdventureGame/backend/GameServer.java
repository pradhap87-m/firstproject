import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameServer {
    public static final int PORT = 5000;

    public static void main(String[] args) {
        ExecutorService pool = Executors.newCachedThreadPool();

        System.out.println("======================================");
        System.out.println("      TEXT ADVENTURE GAME SERVER");
        System.out.println("======================================");
        System.out.println("Starting server on port " + PORT + "...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started successfully.");
            System.out.println("Waiting for players...");
            System.out.println("Press Ctrl+C to stop the server.");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Player connected: " + socket.getInetAddress());
                pool.execute(new ClientHandler(socket));
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}

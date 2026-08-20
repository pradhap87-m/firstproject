import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private final Game game;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.game = new Game();

        try {
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);
        } catch (IOException e) {
            System.err.println("Could not create client streams: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        try {
            send("======================================");
            send("          TEXT ADVENTURE GAME");
            send("======================================");
            send("");
            send("What is your name?");
            send("NAME>");

            String name = input.readLine();
            if (name == null || name.trim().isEmpty()) {
                name = "Hero";
            }

            game.getPlayer().setName(name.trim());

            send("");
            send("Welcome, " + game.getPlayer().getName() + "!");
            send("Your mission: defeat the Goblin and find the Golden Crown.");
            send("");
            send(game.look());
            send("");
            send(game.getHelp());

            while (!game.isGameOver()) {
                send("");
                send("COMMAND>");

                String command = input.readLine();
                if (command == null) {
                    break;
                }

                String response = game.processCommand(command);
                send(response);
            }

            send("");
            send("======================================");
            if (game.isWinner()) {
                send("             YOU WIN!");
                send("You recovered the Golden Crown!");
            } else {
                send("             GAME OVER");
            }
            send("======================================");

        } catch (IOException e) {
            System.out.println("Player disconnected.");
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }

    private void send(String message) {
        output.println(message);
    }
}

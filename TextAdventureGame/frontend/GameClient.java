import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.Socket;

public class GameClient extends JFrame {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    private JTextArea outputArea;
    private JTextField commandField;
    private JButton sendButton;
    private JLabel connectionLabel;

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;

    public GameClient() {
        setTitle("Text Adventure Game");
        setSize(900, 650);
        setMinimumSize(new Dimension(700, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildUI();
        connectToServer();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "TEXT ADVENTURE GAME",
                SwingConstants.CENTER
        );
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        connectionLabel = new JLabel(
                "Connecting...",
                SwingConstants.CENTER
        );

        header.add(title, BorderLayout.CENTER);
        header.add(connectionLabel, BorderLayout.SOUTH);
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(outputArea);

        commandField = new JTextField();
        commandField.setFont(new Font("SansSerif", Font.PLAIN, 16));

        sendButton = new JButton("SEND");
        sendButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        sendButton.setEnabled(false);

        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.add(commandField, BorderLayout.CENTER);
        bottom.add(sendButton, BorderLayout.EAST);
        bottom.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        add(header, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendCommand());
        commandField.addActionListener(e -> sendCommand());
    }

    private void connectToServer() {
        Thread connectionThread = new Thread(() -> {
            try {
                socket = new Socket(SERVER_HOST, SERVER_PORT);

                input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );

                output = new PrintWriter(
                        socket.getOutputStream(), true
                );

                SwingUtilities.invokeLater(() -> {
                    connectionLabel.setText(
                            "Connected to localhost:" + SERVER_PORT
                    );
                    sendButton.setEnabled(true);
                    commandField.requestFocusInWindow();
                });

                readServer();

            } catch (IOException e) {
                SwingUtilities.invokeLater(() -> {
                    connectionLabel.setText("Server not connected");
                    append("Could not connect to the server.\n");
                    append("Start GameServer first, then try again.\n");
                });
            }
        });

        connectionThread.setDaemon(true);
        connectionThread.start();
    }

    private void readServer() {
        try {
            String line;

            while ((line = input.readLine()) != null) {
                String message = line;
                SwingUtilities.invokeLater(() -> append(message));
            }
        } catch (IOException e) {
            SwingUtilities.invokeLater(() -> {
                connectionLabel.setText("Disconnected");
                sendButton.setEnabled(false);
                append("\nConnection to server closed.\n");
            });
        }
    }

    private void sendCommand() {
        if (output == null) {
            return;
        }

        String command = commandField.getText().trim();

        if (command.isEmpty()) {
            return;
        }

        output.println(command);
        commandField.setText("");
        commandField.requestFocusInWindow();
    }

    private void append(String text) {
        outputArea.append(text + "\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    @Override
    public void dispose() {
        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException ignored) {
        }

        super.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameClient client = new GameClient();
            client.setVisible(true);
        });
    }
}

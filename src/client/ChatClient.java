package client;

import javax.swing.*;
import java.io.*;
import java.net.*;

public class ChatClient {
    private String serverAddress = "localhost";
    private int serverPort = 1234;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private ChatWindow window;

    public ChatClient(ChatWindow window) {
        this.window = window;
    }

    public void start() {
        try {
            socket = new Socket(serverAddress, serverPort);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            new Thread(() -> {
                try {
                    String message;
                    while ((message = in.readLine()) != null) {
                        window.addMessage(message);
                    }
                } catch (IOException e) {
                    window.addMessage("Connection lost.");
                }
            }).start();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(window, "Unable to connect to server");
            System.exit(0);
        }
    }

    public void sendMessage(String message) {
        out.println(message);
    }
}
package client;

import javax.swing.*;
import java.awt.*;

public class ChatWindow extends JFrame {
    private JTextArea textArea;
    private JTextField textField;
    private ChatClient client;

    public ChatWindow() {
        setTitle("Java Chat Application");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        textField = new JTextField();
        textField.addActionListener(e -> {
            String message = textField.getText();
            if (!message.isEmpty()) {
                client.sendMessage(message);
                textField.setText("");
            }
        });

        add(scrollPane, BorderLayout.CENTER);
        add(textField, BorderLayout.SOUTH);

        setVisible(true);

        client = new ChatClient(this);
        client.start();
    }

    public void addMessage(String message) {
        textArea.append(message + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatWindow::new);
    }
}
import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;

public class ChatBotGUI extends JFrame {

    private JPanel chatPanel;
    private JTextField inputField;

    public ChatBotGUI() {

        setTitle("CodeAlpha AI ChatBot");
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GradientPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "<html><center>🤖<br>CodeAlpha AI ChatBot</center></html>",
                SwingConstants.CENTER);

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        mainPanel.add(title, BorderLayout.NORTH);

        chatPanel = new JPanel();
        chatPanel.setOpaque(false);
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(chatPanel);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout(15, 15));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15));

        inputField = new JTextField();

        inputField.setBackground(new Color(25, 25, 55));
        inputField.setForeground(Color.WHITE);
        inputField.setCaretColor(Color.WHITE);

        inputField.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        20));

        inputField.setPreferredSize(
                new Dimension(900, 60));

        inputField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(120, 80, 255),
                                2),
                        BorderFactory.createEmptyBorder(
                                15, 20, 15, 20)));

        inputField.setText("Type your message...");

        JButton sendButton =
                new JButton("📤 SEND");

        sendButton.setPreferredSize(
                new Dimension(180, 60));

        sendButton.setBackground(
                new Color(0, 120, 255));

        sendButton.setForeground(
                Color.WHITE);

        sendButton.setFont(
                new Font("Arial",
                        Font.BOLD,
                        20));

        sendButton.setFocusPainted(false);
        sendButton.setOpaque(true);
        sendButton.setBorderPainted(false);

        JButton clearButton =
                new JButton("🗑 CLEAR");

        clearButton.setPreferredSize(
                new Dimension(180, 60));

        clearButton.setBackground(
                new Color(255, 60, 60));

        clearButton.setForeground(
                Color.WHITE);

        clearButton.setFont(
                new Font("Arial",
                        Font.BOLD,
                        20));

        clearButton.setFocusPainted(false);
        clearButton.setOpaque(true);
        clearButton.setBorderPainted(false);

        sendButton.addActionListener(
                e -> sendMessage());

        clearButton.addActionListener(
                e -> {

                    chatPanel.removeAll();

                    chatPanel.revalidate();
                    chatPanel.repaint();

                    addMessage(
                            "Bot",
                            "Chat cleared successfully.",
                            false);
                });

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                15,
                                0));

        buttonPanel.setOpaque(false);

        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(
                inputField,
                BorderLayout.CENTER);

        bottomPanel.add(
                buttonPanel,
                BorderLayout.EAST);

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH);

        add(mainPanel);

        addMessage(
                "Bot",
                "Hello! Welcome to CodeAlpha AI ChatBot.",
                false);

        setVisible(true);
    }

    private void sendMessage() {

        String msg =
                inputField.getText().trim();

        if (msg.isEmpty())
            return;

        addMessage(
                "You",
                msg,
                true);

        String reply =
                ChatBotLogic.getResponse(msg);

        addMessage(
                "Bot",
                reply,
                false);

        inputField.setText("");
    }

    private void addMessage(
            String sender,
            String text,
            boolean user) {

        JPanel wrapper =
                new JPanel(
                        new FlowLayout(
                                user ?
                                        FlowLayout.RIGHT :
                                        FlowLayout.LEFT));

        wrapper.setOpaque(false);

        JLabel bubble =
                new JLabel(
                        "<html><div style='padding:12px;'>"
                                + text
                                + "<br><small>"
                                + LocalTime.now().withNano(0)
                                + "</small></div></html>");

        bubble.setOpaque(true);

        if (user) {

            bubble.setBackground(
                    new Color(30, 120, 255));

        } else {

            bubble.setBackground(
                    new Color(65, 65, 105));
        }

        bubble.setForeground(Color.WHITE);

        bubble.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(120, 120, 180),
                                1),
                        BorderFactory.createEmptyBorder(
                                15, 20, 15, 20)));

        wrapper.add(bubble);

        chatPanel.add(wrapper);

        chatPanel.revalidate();
        chatPanel.repaint();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                ChatBotGUI::new);
    }
}
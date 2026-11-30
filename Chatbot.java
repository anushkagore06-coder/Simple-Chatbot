import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Chatbot extends JFrame {

    private final JTextArea chatArea;
    private final JTextField inputField;
    private final JButton sendButton;
    private final JButton clearButton;

    private final NLPProcessor nlpProcessor;
    private final RuleEngine ruleEngine;

    public Chatbot() {

        nlpProcessor = new NLPProcessor();
        ruleEngine = new RuleEngine();

        setTitle("Simple AI Chatbot");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        sendButton = new JButton("Send");
        clearButton = new JButton("Clear");

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        bottomPanel.add(clearButton, BorderLayout.WEST);
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        chatArea.append("Bot: Hello! Welcome to Simple AI Chatbot.\n");
        chatArea.append("Bot: Ask me about Java, AI, NLP, Machine Learning, etc.\n");
        chatArea.append("Bot: Type 'bye' to end the conversation.\n\n");

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> chatArea.setText(""));

        setVisible(true);
    }

    private void sendMessage() {

        String userInput = inputField.getText().trim();

        if (userInput.isEmpty()) {
            return;
        }

        chatArea.append("You: " + userInput + "\n");

        List<String> keywords =
                nlpProcessor.processInput(userInput);

        String response =
                ruleEngine.getResponse(userInput, keywords);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength()
        );

        String lowerInput = userInput.toLowerCase();

        if (lowerInput.equals("bye") ||
            lowerInput.equals("goodbye") ||
            lowerInput.equals("exit") ||
            lowerInput.equals("quit")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Thank you for chatting!\nGoodbye!"
            );

            System.exit(0);
        }
    }
}
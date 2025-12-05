package hw_1;

import javax.swing.*;

import java.awt.*;

public class Chat {
    static int user = 0;
    public static void main(String[] args) throws InterruptedException {
        Color COLOR = new Color(14, 160, 205);
        JFrame frame = new JFrame("загадочный чатик");
        frame.setLayout(null);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 600, 600);

        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setResizable(false);

        JTextArea sentMessages = new JTextArea();
        sentMessages.setEditable(false);
        sentMessages.setLineWrap(true);
        sentMessages.setWrapStyleWord(true);

        JScrollPane sentScroll = new JScrollPane(sentMessages);
        sentScroll.setLocation(50,0);
        sentScroll.setSize(440, 455);

        JTextArea currentMessage = new JTextArea();
        currentMessage.setLineWrap(true);
        currentMessage.setWrapStyleWord(true);

        JScrollPane scrollMessage = new JScrollPane(currentMessage);
        scrollMessage.setLocation(80, 465);
        scrollMessage.setSize(360, 50);

        JButton sendBtn = new JButton();
        sendBtn.setLocation(430, 530);
        sendBtn.setSize(100, 25);
        sendBtn.setText("отправить");
        sendBtn.setBackground(COLOR);
        sendBtn.addActionListener(e -> {
            String text = currentMessage.getText().trim();
            if (!text.isEmpty()){
                sentMessages.append("Пользователь " + (user + 1) + ": " + text + "\n\n");
                currentMessage.setText("");
            }
        });

        JButton swapBtn = new JButton();
        swapBtn.setBounds(30, 530, 150, 25);
        swapBtn.setBackground(COLOR);
        swapBtn.setText("Другой аккаунт");
        swapBtn.addActionListener(e -> {
            user = (user + 1) % 2;
        });

        panel.add(sendBtn);
        panel.add(swapBtn);
        panel.add(sentScroll);
        panel.add(scrollMessage);
        frame.add(panel);
        frame.setVisible(true);
    }
}



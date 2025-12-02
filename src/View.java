import javax.swing.*;
import java.awt.*;

public class View extends JFrame {

    public JTextField userField = new JTextField(10);
    public JPasswordField passField = new JPasswordField(10);
    public JButton loginBtn = new JButton("Zaloguj");
    public JLabel statusLabel = new JLabel(" ");

    public View() {
        super("System logowania");

        // Panel na pola tekstowe
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        fieldsPanel.add(new JLabel("Użytkownik:"));
        fieldsPanel.add(userField);
        fieldsPanel.add(new JLabel("Hasło:"));
        fieldsPanel.add(passField);

        // Panel na przycisk i status
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(loginBtn);
        bottomPanel.add(statusLabel);

        // Główny układ
        setLayout(new BorderLayout(10, 10));
        add(fieldsPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setSize(260, 160);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void ustawStatus(String text) {
        statusLabel.setText(text);
    }
}

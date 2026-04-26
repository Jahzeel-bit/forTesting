import java.awt.*;
import java.awt.event.MouseAdapter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.*;

class SignupInterface extends JFrame {
    private final JTextField usernameField;
    private final JPasswordField pinField;
    private final JPasswordField passwordField;
    private final JTextField emailField;

    public SignupInterface() {
        setTitle("Sign Up");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with background color
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 255)); // soft light background
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segue UI", Font.BOLD, 14);

        // Back to Login Label (styled clickable)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel backLabel = new JLabel("← Back to Login");
        backLabel.setForeground(new Color(0, 102, 204)); // blue link color
        backLabel.setFont(new Font("Segue UI", Font.PLAIN, 13));
        backLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(backLabel, gbc);

        // Username
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(labelFont);
        panel.add(userLabel, gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(20);
        panel.add(usernameField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        panel.add(emailLabel, gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        panel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel pinLabel = new JLabel("Enter PIN:");
        pinLabel.setFont(labelFont);
        panel.add(pinLabel, gbc);
        gbc.gridx = 1;
        pinField = new JPasswordField(4);
        panel.add(pinField, gbc);

        // Confirm Password
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel confirmLabel = new JLabel("Password:");
        confirmLabel.setFont(labelFont);
        panel.add(confirmLabel, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        panel.add(passwordField, gbc);

        //MOBILE NUMBER
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel numberLabel = new JLabel("Mobile Number:");
        confirmLabel.setFont(labelFont);
        panel.add(numberLabel, gbc);

        gbc.gridx = 1;
        JTextField numberField = new JTextField(20);
        panel.add(numberField, gbc);

        // Signup Button
        gbc.gridx = 1;
        gbc.gridy = 6;
        JButton signupButton = new JButton("Sign Up");
        signupButton.setBackground(new Color(0, 153, 76)); // green
        signupButton.setForeground(Color.WHITE);
        signupButton.setFont(new Font("Segue UI", Font.BOLD, 14));
        signupButton.setFocusPainted(false);
        signupButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        panel.add(signupButton, gbc);

        add(panel);

        // Actions
        signupButton.addActionListener(_ -> {
            String username = usernameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String pin = new String(pinField.getPassword());
            String number = numberField.getText();


            User existUser = new User("admin", "admin@example.com");

            if(username.isEmpty() || email.isEmpty() || password.isEmpty()|| number.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields are required.");
            } else {
                if(username.equalsIgnoreCase(existUser.username())) {
                    JOptionPane.showMessageDialog(null, "Username already taken.");
                    return;
                }
                if(email.equalsIgnoreCase(existUser.email())) {
                    JOptionPane.showMessageDialog(null, "Email already in use.");
                }
                else {
                    verifyRegistration(username, email,password,number);
                    ImageIcon originalIcon = new ImageIcon("src/icons/check.png");
                    Image scaledImage = originalIcon.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
                    ImageIcon resizedIcon = new ImageIcon(scaledImage);

                    JOptionPane.showMessageDialog(
                            null,
                            "<html><div style='font-family:Segoe UI; font-size:13px;'>"
                                    + "<b style='color:green;'>Registration Complete</b><br>"
                                    + "<p style='font-size:12px;'>Account Created!<br>"
                                    + "Please Login with your new account.</p>"
                                    + "</div></html>",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE,
                            resizedIcon
                    );
                    //Back to Login Interface
                    dispose();
                    LoginInterface logi = new LoginInterface();
                    logi.setVisible(true);
                }
            }
        });

        backLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                dispose();
                new LoginInterface().setVisible(true);
            }
        });
    }

    private void verifyRegistration(String name, String email, String Password, String number) {

    }

    static void main() {
        SwingUtilities.invokeLater(() -> new SignupInterface().setVisible(true));
    }
}
record User(String username, String email) {
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Loginwindow extends JFrame {

    private JTextField userField = new JTextField(15);          // JTextField
    private JPasswordField passField = new JPasswordField(15);  // JPasswordField
    private JComboBox<String> roleBox =
            new JComboBox<>(new String[]{"Student", "Teacher", "Admin"}); // JComboBox
    private JButton loginBtn = new JButton("Login");            // JButton

    public Loginwindow() {
        setTitle("Login window");                               // JFrame setup
        setSize(340, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 8, 8));

        add(new JLabel("Username"));                            // JLabel
        add(userField);
        add(new JLabel("Password"));
        add(passField);
        add(new JLabel("Role"));
        add(roleBox);
        add(new JLabel(""));
        add(loginBtn);

        // 1) ActionListener on the button (lambda version)
        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            String role = (String) roleBox.getSelectedItem();
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill in all fields");
            } else {
                JOptionPane.showMessageDialog(this, "Welcome " + user + " (" + role + ")");
            }
        });

        // 2) ItemListener on the combo box
        roleBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                System.out.println("Role changed to: " + e.getItem());
            }
        });

        // 3) KeyListener on the text field (anonymous class)
        userField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                System.out.println("Typed: " + userField.getText());
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Loginwindow::new);
    }
}
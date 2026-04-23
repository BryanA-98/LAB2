import javax.swing.*;

public class LoginFrame extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private int attempts = 0;

    public LoginFrame() {

        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(20, 20, 80, 25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(100, 20, 150, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(20, 60, 80, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(100, 60, 150, 25);
        add(txtPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(100, 100, 100, 25);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {

    String user = txtUser.getText();
    String pass = new String(txtPass.getPassword());

    User u = Data.findUser(user);

    if (u != null) {

        if (!u.active) {
            JOptionPane.showMessageDialog(this, "User is inactive. Cannot login.");
            return;
        }

        if (u.password.equals(pass)) {
            new MenuFrame(u);
            dispose();
        } else {
            attempts++;
            JOptionPane.showMessageDialog(this, "Invalid credentials");
        }

    } else {
        attempts++;
        JOptionPane.showMessageDialog(this, "User not found");
    }

    if (attempts >= 3) {
        JOptionPane.showMessageDialog(this, "User blocked");
        System.exit(0);
    }
}
}
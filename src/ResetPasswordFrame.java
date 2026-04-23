import javax.swing.*;

public class ResetPasswordFrame extends JFrame {

    public ResetPasswordFrame() {

        setTitle("Reset Password");
        setSize(350, 250);
        setLayout(null);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(100, 20, 150, 25);
        add(txtUser);

        JPasswordField txtPass1 = new JPasswordField();
        txtPass1.setBounds(100, 60, 150, 25);
        add(txtPass1);

        JPasswordField txtPass2 = new JPasswordField();
        txtPass2.setBounds(100, 100, 150, 25);
        add(txtPass2);

        JButton btn = new JButton("Update");
        btn.setBounds(100, 140, 120, 30);
        add(btn);

        btn.addActionListener(e -> {

            String user = txtUser.getText();
            String p1 = new String(txtPass1.getPassword());
            String p2 = new String(txtPass2.getPassword());

            if (!p1.equals(p2)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match");
                return;
            }

            if (!p1.matches("^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{13,}$")) {
                JOptionPane.showMessageDialog(this, "Invalid password format");
                return;
            }

            User u = Data.findUser(user);

            if (u != null) {
                u.password = p1;
                JOptionPane.showMessageDialog(this, "Password updated");
            }
        });

        setVisible(true);
    }
}
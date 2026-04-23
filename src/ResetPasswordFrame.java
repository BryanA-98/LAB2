import javax.swing.*;

public class ResetPasswordFrame extends JFrame {

    private JComboBox<String> comboUsers;
    private JPasswordField txtPass1;
    private JPasswordField txtPass2;

    public ResetPasswordFrame() {

        setTitle("Reset Password");
        setSize(350, 280);
        setLayout(null);

        // Combo de usuarios
        comboUsers = new JComboBox<>();

        for (User u : Data.users) {
            comboUsers.addItem(u.username);
        }

        comboUsers.setBounds(80, 20, 180, 25);
        add(comboUsers);

        // Label New Password
        JLabel lblPass1 = new JLabel("New Password:");
        lblPass1.setBounds(80, 55, 180, 20);
        add(lblPass1);

        // Campo contraseña nueva
        txtPass1 = new JPasswordField();
        txtPass1.setBounds(80, 75, 180, 25);
        add(txtPass1);

        // Label Confirm Password
        JLabel lblPass2 = new JLabel("Confirm New Password:");
        lblPass2.setBounds(80, 110, 180, 20);
        add(lblPass2);

        // Campo confirmar contraseña
        txtPass2 = new JPasswordField();
        txtPass2.setBounds(80, 130, 180, 25);
        add(txtPass2);

        // Botón
        JButton btn = new JButton("Update");
        btn.setBounds(80, 170, 180, 30);
        add(btn);

        btn.addActionListener(e -> updatePassword());

        setVisible(true);
    }

    private void updatePassword() {

        String username = (String) comboUsers.getSelectedItem();
        String p1 = new String(txtPass1.getPassword());
        String p2 = new String(txtPass2.getPassword());

        if (!p1.equals(p2)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match");
            return;
        }

        if (!p1.matches("^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{13,}$")) {
            JOptionPane.showMessageDialog(this,
                    "Password must have 13 characters, 1 uppercase and 1 special symbol");
            return;
        }

        User u = Data.findUser(username);

        if (u != null) {
            u.password = p1;
            JOptionPane.showMessageDialog(this, "Password updated successfully");
        }
    }
}
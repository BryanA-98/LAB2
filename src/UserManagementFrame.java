import javax.swing.*;

public class UserManagementFrame extends JFrame {

    public UserManagementFrame() {

        setTitle("User Management");
        setSize(350, 250);
        setLayout(null);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(100, 20, 150, 25);
        add(txtUser);

        JTextField txtPass = new JTextField();
        txtPass.setBounds(100, 60, 150, 25);
        add(txtPass);

        JButton btnAdd = new JButton("Add User");
        btnAdd.setBounds(100, 100, 120, 30);
        add(btnAdd);

        btnAdd.addActionListener(e -> {

            String user = txtUser.getText();
            String pass = txtPass.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Empty fields");
                return;
            }

            Data.users.add(new User(user, pass, "USER", true));
            JOptionPane.showMessageDialog(this, "User added");
        });

        setVisible(true);
    }
}
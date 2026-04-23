import javax.swing.*;

public class UserManagementFrame extends JFrame {

    private JComboBox<String> comboUsers;
    private JButton btnToggle;

    public UserManagementFrame() {

        setTitle("User Management");
        setSize(350, 200);
        setLayout(null);

        comboUsers = new JComboBox<>();

        for (User u : Data.users) {
            comboUsers.addItem(u.username);
        }

        comboUsers.setBounds(80, 30, 180, 25);
        add(comboUsers);

        btnToggle = new JButton("Activate / Deactivate");
        btnToggle.setBounds(80, 80, 180, 30);
        add(btnToggle);

        btnToggle.addActionListener(e -> toggleUser());

        setVisible(true);
    }

    private void toggleUser() {

        String username = (String) comboUsers.getSelectedItem();
        User u = Data.findUser(username);

        if (u != null) {

            u.active = !u.active;

            String status = u.active ? "activated" : "deactivated";
            JOptionPane.showMessageDialog(this, "User " + status);
        }
    }
}
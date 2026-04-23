import javax.swing.*;

public class MenuFrame extends JFrame {

    private User user;

    public MenuFrame(User user) {

        this.user = user;

        setTitle("Main Menu");
        setSize(400, 300);
        setLayout(null);

        JButton btnUsers = new JButton("User Management");
        btnUsers.setBounds(80, 50, 220, 30);
        add(btnUsers);

        JButton btnPassword = new JButton("Reset Password");
        btnPassword.setBounds(80, 100, 220, 30);
        add(btnPassword);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(80, 150, 220, 30);
        add(btnLogout);

        if (!user.role.equals("ADMIN")) {
            btnUsers.setEnabled(false);
            btnPassword.setEnabled(false);
        }

        btnUsers.addActionListener(e -> new UserManagementFrame());
        btnPassword.addActionListener(e -> new ResetPasswordFrame());
        btnLogout.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }
}
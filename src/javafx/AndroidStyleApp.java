package javafx;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AndroidStyleApp {



    private JFrame frame;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    // Material-like colors
    private final Color PRIMARY = new Color(33, 150, 243);      // Blue 500
    private final Color PRIMARY_DARK = new Color(25, 118, 210); // Blue 700
    private Color BACKGROUND = new Color(245, 245, 245);  // Light gray
    private final Color WHITE = Color.WHITE;

    public AndroidStyleApp() {
        initializeUI();
    }

    private void initializeUI() {
        frame = new JFrame("Android Style Swing App");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top App Bar
        JPanel topBar = new JPanel();
        topBar.setBackground(PRIMARY_DARK);
        topBar.setPreferredSize(new Dimension(900, 60));
        topBar.setLayout(new BorderLayout());

        JLabel title = new JLabel("  My Android-Style App");
        title.setForeground(WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        topBar.add(title, BorderLayout.WEST);

        frame.add(topBar, BorderLayout.NORTH);

        // Sidebar Menu
        JPanel sidebar = new JPanel();
        sidebar.setBackground(PRIMARY);
        sidebar.setPreferredSize(new Dimension(200, 600));
        sidebar.setLayout(new GridLayout(0, 1));

        JButton btnHome = createMenuButton("Home");
        JButton btnProfile = createMenuButton("Profile");
        JButton btnSettings = createMenuButton("Settings");

        sidebar.add(btnHome);
        sidebar.add(btnProfile);
        sidebar.add(btnSettings);

        frame.add(sidebar, BorderLayout.WEST);

        // Content Panel with CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND);

        contentPanel.add(createHomePanel(), "HOME");
        contentPanel.add(createProfilePanel(), "PROFILE");
        contentPanel.add(createSettingsPanel(), "SETTINGS");

        frame.add(contentPanel, BorderLayout.CENTER);

        // Button Actions
        btnHome.addActionListener(e -> cardLayout.show(contentPanel, "HOME"));
        btnProfile.addActionListener(e -> cardLayout.show(contentPanel, "PROFILE"));
        btnSettings.addActionListener(e -> cardLayout.show(contentPanel, "SETTINGS"));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(PRIMARY);
        button.setForeground(WHITE);
        button.setFont(new Font("SansSerif", Font.PLAIN, 16));
        button.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        button.setHorizontalAlignment(SwingConstants.LEFT);

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(PRIMARY_DARK);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(PRIMARY);
            }
        });

        return button;
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(new GridBagLayout());

        JLabel label = new JLabel("Welcome to Home Screen");
        label.setFont(new Font("SansSerif", Font.BOLD, 22));

        panel.add(label);
        return panel;
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(40));

        JLabel label = new JLabel("User Profile");
        label.setFont(new Font("SansSerif", Font.BOLD, 22));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField nameField = new JTextField("Enter your name");
        nameField.setMaximumSize(new Dimension(300, 40));

        JButton saveBtn = new JButton("Save");
        saveBtn.setBackground(PRIMARY);
        saveBtn.setForeground(WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setMaximumSize(new Dimension(200, 40));

        saveBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                        "Saved: " + nameField.getText()));

        panel.add(label);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nameField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(saveBtn);

        return panel;
    }

    private JPanel createSettingsPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50));

        JButton darkModeBtn = new JButton("Toggle Dark Mode");
        darkModeBtn.setBackground(PRIMARY);
        darkModeBtn.setForeground(WHITE);
        darkModeBtn.setFocusPainted(false);

        darkModeBtn.addActionListener(e -> {
            BACKGROUND = BACKGROUND.equals(new Color(245, 245, 245))
                    ? new Color(48, 48, 48)
                    : new Color(245, 245, 245);

            contentPanel.setBackground(BACKGROUND);
            frame.repaint();
        });

        panel.add(darkModeBtn);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AndroidStyleApp::new);
    }
}

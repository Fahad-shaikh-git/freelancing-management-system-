package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

    private JPanel sidebar, mainPanel;
    private JButton btnDashboard, btnProjects, btnClients, btnPayments, btnSettings;

    Color blue = new Color(17, 53, 95);
    Color hover = new Color(30, 80, 150);
    Color white = Color.WHITE;

    public Dashboard() {

        setTitle("Freelance Management System");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        createSidebar();
        createMainPanel();

        setVisible(true);
    }

    // ================= Sidebar =================
    private void createSidebar() {

        sidebar = new JPanel();
        sidebar.setBounds(0, 0, 230, 650);
        sidebar.setBackground(blue);
        sidebar.setLayout(null);

        JLabel logo = new JLabel("FMS");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setBounds(80, 30, 100, 40);
        sidebar.add(logo);

        btnDashboard = createButton("Dashboard", 120);
        btnProjects  = createButton("Projects", 180);
        btnClients   = createButton("Clients", 240);
        btnPayments  = createButton("Payments", 300);
        btnSettings  = createButton("Settings", 360);

        sidebar.add(btnDashboard);
        sidebar.add(btnProjects);
        sidebar.add(btnClients);
        sidebar.add(btnPayments);
        sidebar.add(btnSettings);

        add(sidebar);
    }

    // ================= Main Panel =================
    private void createMainPanel() {

        mainPanel = new JPanel();
        mainPanel.setBounds(230, 0, 870, 650);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(null);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(30, 20, 300, 30);
        mainPanel.add(title);

        // Cards
        createCard("Total Clients", "12", 30, 80);
        createCard("Total Projects", "8", 280, 80);
        createCard("Total Payments", "5", 530, 80);

        add(mainPanel);
    }

    // ================= Card UI =================
    private void createCard(String text, String value, int x, int y) {

        JPanel card = new JPanel();
        card.setBounds(x, y, 220, 120);
        card.setBackground(new Color(240, 245, 255));
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(blue, 2));

        JLabel lblText = new JLabel(text);
        lblText.setBounds(20, 20, 180, 20);
        lblText.setFont(new Font("Arial", Font.BOLD, 14));
        card.add(lblText);

        JLabel lblValue = new JLabel(value);
        lblValue.setBounds(20, 50, 180, 40);
        lblValue.setFont(new Font("Arial", Font.BOLD, 28));
        lblValue.setForeground(blue);
        card.add(lblValue);

        mainPanel.add(card);
    }

    // ================= Button =================
    private JButton createButton(String text, int y) {

        JButton btn = new JButton(text);
        btn.setBounds(20, y, 190, 40);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setBackground(blue);
        btn.setForeground(white);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover Fix (no text overlap bug)
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hover);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(blue);
            }
        });

        // Click Actions
        btn.addActionListener(e -> openSection(text));

        return btn;
    }

    // ================= Navigation =================
    private void openSection(String name) {

        switch (name) {

            case "Dashboard":
                JOptionPane.showMessageDialog(this,"Already on Dashboard");
                break;

            case "Projects":
                new ProjectForm();   // Your project GUI
                break;

            case "Clients":
                new ClientForm();    // Your client GUI
                break;

            case "Payments":
                new PaymentForm();   // Your payment GUI
                break;

            case "Settings":
                JOptionPane.showMessageDialog(this,"Settings Coming Soon");
                break;
        }
    }
}

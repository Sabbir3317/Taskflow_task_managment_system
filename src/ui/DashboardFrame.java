package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private JPanel contentPanel;

    public DashboardFrame() {

        setTitle("TaskFlow - Task Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Header

        JPanel header = new JPanel();
        header.setBackground(new Color(33, 150, 243));
        header.setPreferredSize(new Dimension(0, 70));

        JLabel title = new JLabel("TaskFlow - Task Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        header.add(title);

        add(header, BorderLayout.NORTH);

        // Sidebar

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 0, 10));
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(new Color(44, 62, 80));

        JButton btnDashboard = createButton("Dashboard");
        JButton btnAddTask = createButton("Add Task");
        JButton btnActiveTask = createButton("Active Tasks");
        JButton btnSearch = createButton("Search");
        JButton btnCompletedTask = createButton("Completed Tasks");
        JButton btnLogout = createButton("Logout");

        sidebar.add(btnDashboard);
        sidebar.add(btnAddTask);
        sidebar.add(btnActiveTask);
        sidebar.add(btnSearch);
        sidebar.add(btnCompletedTask);
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // Content Panel

        contentPanel = new JPanel(new BorderLayout());

        add(contentPanel, BorderLayout.CENTER);

        // Show Dashboard First
        
        showPanel(new DashboardPanel());
 
        // Button Actions
      
        btnDashboard.addActionListener(e -> {

            showPanel(new DashboardPanel());

        });

        btnAddTask.addActionListener(e -> {

            showPanel(new AddTaskPanel());

        });

        btnActiveTask.addActionListener(e -> {

            showPanel(new ActiveTaskPanel());

        });

        btnSearch.addActionListener(e -> {

            showPanel(new SearchPanel());

        });
        
        
        btnCompletedTask.addActionListener(e -> {

            showPanel(new CompletedTaskPanel());

        });
        

        btnLogout.addActionListener(e -> {

            int option = JOptionPane.showConfirmDialog(

                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION

            );

            if (option == JOptionPane.YES_OPTION) {

                dispose();

                new LoginFrame().setVisible(true);

            }

        });

    }

    // Change Content Panel

    private void showPanel(JPanel panel) {

        contentPanel.removeAll();

        contentPanel.add(panel, BorderLayout.CENTER);

        contentPanel.revalidate();

        contentPanel.repaint();

    }

    // Create Sidebar Buttons

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFocusPainted(false);

        button.setFont(new Font("Segoe UI", Font.BOLD, 18));

        button.setBackground(new Color(236, 240, 241));

        button.setPreferredSize(new Dimension(200, 60));

        return button;

    }

}
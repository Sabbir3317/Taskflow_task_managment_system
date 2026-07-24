package ui;

import javax.swing.*;
import java.awt.*;

public class ViewTaskPanel extends JPanel {

    public ViewTaskPanel() {

        setLayout(new BorderLayout());

        JLabel label = new JLabel("View Tasks");

        label.setHorizontalAlignment(SwingConstants.CENTER);

        label.setFont(new Font("Segoe UI", Font.BOLD, 28));

        add(label, BorderLayout.CENTER);

    }

}
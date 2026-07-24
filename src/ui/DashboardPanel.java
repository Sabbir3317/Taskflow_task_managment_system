package ui;

import dao.TaskDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {


    JLabel lblTotal;
    JLabel lblActive;
    JLabel lblCompleted;
    JLabel lblHighPriority;


    public DashboardPanel(){


        setLayout(new BorderLayout());


        setBorder(
                new EmptyBorder(
                        30,
                        30,
                        30,
                        30
                )
        );



        JLabel welcome =
                new JLabel(
                        "Welcome to TaskFlow"
                );


        welcome.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        32
                )
        );


        welcome.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        add(
                welcome,
                BorderLayout.NORTH
        );




        JPanel cardPanel =
                new JPanel(
                        new GridLayout(
                                2,
                                2,
                                30,
                                30
                        )
                );



        lblTotal =
                createCard(
                        "Total Tasks : 0"
                );


        lblActive =
                createCard(
                        "Active Tasks : 0"
                );


        lblCompleted =
                createCard(
                        "Completed Tasks : 0"
                );


        lblHighPriority =
                createCard(
                        "High Priority : 0"
                );



        cardPanel.add(lblTotal);

        cardPanel.add(lblActive);

        cardPanel.add(lblCompleted);

        cardPanel.add(lblHighPriority);



        add(
                cardPanel,
                BorderLayout.CENTER
        );



        loadStatistics();


    }





    private JLabel createCard(String text){



        JLabel label =
                new JLabel(text);



        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );


        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        label.setBorder(
                BorderFactory.createLineBorder(
                        Color.GRAY,
                        2
                )
        );


        return label;


    }





    private void loadStatistics(){


        TaskDAO dao =
                new TaskDAO();



        lblTotal.setText(
                "Total Tasks : "
                + dao.getTotalTasks()
        );



        lblActive.setText(
                "Active Tasks : "
                + dao.getActiveCount()
        );



        lblCompleted.setText(
                "Completed Tasks : "
                + dao.getCompletedCount()
        );



        lblHighPriority.setText(
                "High Priority : "
                + dao.getHighPriorityCount()
        );



    }



}
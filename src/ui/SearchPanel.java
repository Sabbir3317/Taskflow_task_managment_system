package ui;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;


public class SearchPanel extends JPanel {


    JTextField txtSearch;

    JComboBox<String> cmbFilter;

    JButton btnSearch;


    JTable table;

    DefaultTableModel model;



    public SearchPanel(){


        setLayout(new BorderLayout());



        JLabel title =
                new JLabel("Search Tasks");


        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );


        title.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        add(title,BorderLayout.NORTH);




        JPanel top =
                new JPanel();



        txtSearch =
                new JTextField(20);



        cmbFilter =
                new JComboBox<>(
                        new String[]{

                                "All",
                                "Title",
                                "Category",
                                "Priority",
                                "Status"

                        }
                );



        btnSearch =
                new JButton("Search");



        top.add(txtSearch);

        top.add(cmbFilter);

        top.add(btnSearch);



        add(top,BorderLayout.SOUTH);




        String columns[] = {


                "ID",
                "Title",
                "Category",
                "Priority",
                "Due Date",
                "Status"

        };



        model =
                new DefaultTableModel(columns,0);



        table =
                new JTable(model);



        table.setRowHeight(30);



        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );




        btnSearch.addActionListener(e -> search());


    }




    private void search(){


        model.setRowCount(0);



        String keyword =
                txtSearch.getText();



        String filter =
                cmbFilter.getSelectedItem()
                        .toString();



        TaskDAO dao =
                new TaskDAO();



        ArrayList<Task> list =
                dao.searchTasks(
                        keyword,
                        filter
                );



        for(Task t:list){


            model.addRow(
                    new Object[]{


                            t.getTaskId(),

                            t.getTitle(),

                            t.getCategory(),

                            t.getPriority(),

                            t.getDueDate(),

                            t.getStatus()


                    }
            );


        }


    }


}
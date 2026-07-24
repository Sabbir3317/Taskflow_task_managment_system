package ui;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CompletedTaskPanel extends JPanel {


    JTable table;

    DefaultTableModel model;


    JButton btnRestore;
    JButton btnDelete;
    JButton btnRefresh;



    public CompletedTaskPanel(){


        setLayout(new BorderLayout());



        JLabel title =
                new JLabel("Completed Tasks");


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




        String columns[] = {


                "ID",
                "Title",
                "Description",
                "Category",
                "Priority",
                "Due Date"


        };



        model =
                new DefaultTableModel(columns,0);



        table =
                new JTable(model);



        table.setRowHeight(30);


        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );



        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(250);



        JScrollPane scrollPane =
                new JScrollPane(table);



        add(scrollPane,BorderLayout.CENTER);




        JPanel buttonPanel =
                new JPanel();



        btnRestore =
                new JButton("Restore Task");


        btnDelete =
                new JButton("Delete");


        btnRefresh =
                new JButton("Refresh");



        buttonPanel.add(btnRestore);

        buttonPanel.add(btnDelete);

        buttonPanel.add(btnRefresh);



        add(buttonPanel,BorderLayout.SOUTH);



        loadTasks();



        btnRefresh.addActionListener(e -> {

            loadTasks();

        });



        btnRestore.addActionListener(e -> {

            restoreTask();

        });



        btnDelete.addActionListener(e -> {

            deleteTask();

        });



    }





    private void loadTasks(){


        model.setRowCount(0);



        TaskDAO dao =
                new TaskDAO();



        ArrayList<Task> list =
                dao.getCompletedTasks();




        for(Task t:list){



            model.addRow(
                    new Object[]{


                            t.getTaskId(),

                            t.getTitle(),

                            t.getDescription(),

                            t.getCategory(),

                            t.getPriority(),

                            t.getDueDate()


                    }
            );


        }



    }





    private void restoreTask(){



        int row =
                table.getSelectedRow();



        if(row==-1){


            JOptionPane.showMessageDialog(
                    this,
                    "Select a task first"
            );


            return;


        }



        int id =
                Integer.parseInt(
                        model.getValueAt(row,0)
                                .toString()
                );



        TaskDAO dao =
                new TaskDAO();



        if(dao.restoreTask(id)){



            JOptionPane.showMessageDialog(
                    this,
                    "Task Restored"
            );



            loadTasks();



        }



    }






    private void deleteTask(){



        int row =
                table.getSelectedRow();



        if(row==-1){



            JOptionPane.showMessageDialog(
                    this,
                    "Select a task first"
            );


            return;


        }



        int id =
                Integer.parseInt(
                        model.getValueAt(row,0)
                                .toString()
                );



        TaskDAO dao =
                new TaskDAO();




        if(dao.deleteTask(id)){



            JOptionPane.showMessageDialog(
                    this,
                    "Task Deleted"
            );



            loadTasks();



        }



    }


}
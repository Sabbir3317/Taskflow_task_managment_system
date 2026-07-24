package ui;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ActiveTaskPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    JButton btnEdit;
    JButton btnComplete;
    JButton btnDelete;
    JButton btnRefresh;


    public ActiveTaskPanel(){

        setLayout(new BorderLayout());


        JLabel title = new JLabel("Active Tasks");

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


        add(title, BorderLayout.NORTH);



        String columns[] = {

                "ID",
                "Title",
                "Description",
                "Category",
                "Priority",
                "Due Date",
                "Status"

        };


        model = new DefaultTableModel(columns,0);


        table = new JTable(model);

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



        btnEdit =
                new JButton("Edit Task");


        btnComplete =
                new JButton("Mark Complete");


        btnDelete =
                new JButton("Delete");


        btnRefresh =
                new JButton("Refresh");



        buttonPanel.add(btnEdit);

        buttonPanel.add(btnComplete);

        buttonPanel.add(btnDelete);

        buttonPanel.add(btnRefresh);



        add(buttonPanel,BorderLayout.SOUTH);



        loadTasks();



        btnRefresh.addActionListener(e -> {

            loadTasks();

        });



        btnComplete.addActionListener(e -> {

            completeTask();

        });



        btnDelete.addActionListener(e -> {

            deleteTask();

        });



        btnEdit.addActionListener(e -> {

            editTask();

        });


    }




    private void loadTasks(){


        model.setRowCount(0);



        TaskDAO dao =
                new TaskDAO();



        ArrayList<Task> list =
                dao.getActiveTasks();



        for(Task t:list){


            model.addRow(
                    new Object[]{

                            t.getTaskId(),

                            t.getTitle(),

                            t.getDescription(),

                            t.getCategory(),

                            t.getPriority(),

                            t.getDueDate(),

                            t.getStatus()

                    }
            );


        }

    }





    private void editTask(){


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



        ArrayList<Task> tasks =
                dao.getActiveTasks();



        Task selected = null;



        for(Task t:tasks){


            if(t.getTaskId()==id){

                selected=t;

                break;

            }


        }



        if(selected!=null){


            JFrame frame =
                    (JFrame)
                    SwingUtilities
                    .getWindowAncestor(this);



            EditTaskDialog dialog =
                    new EditTaskDialog(
                            frame,
                            selected
                    );


            dialog.setVisible(true);



            loadTasks();


        }


    }





    private void completeTask(){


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



        if(dao.completeTask(id)){


            JOptionPane.showMessageDialog(
                    this,
                    "Task Completed"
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
package ui;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import java.awt.*;

public class EditTaskDialog extends JDialog {


    JTextField txtTitle;
    JTextArea txtDescription;
    JComboBox<String> cmbCategory;
    JComboBox<String> cmbPriority;
    JComboBox<String> cmbStatus;
    JTextField txtDueDate;

    JButton btnUpdate;

    Task task;


    public EditTaskDialog(JFrame parent, Task task){


        super(parent, "Edit Task", true);


        this.task = task;


        setSize(500,550);

        setLocationRelativeTo(parent);


        setLayout(new BorderLayout());



        JLabel heading =
                new JLabel("Edit Task");


        heading.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );


        heading.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        add(heading,BorderLayout.NORTH);



        JPanel panel =
                new JPanel(new GridBagLayout());


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(10,10,10,10);


        gbc.fill =
                GridBagConstraints.HORIZONTAL;



        txtTitle =
                new JTextField(task.getTitle());


        txtDescription =
                new JTextArea(task.getDescription(),4,20);


        txtDescription.setLineWrap(true);


        txtDescription.setWrapStyleWord(true);



        cmbCategory =
                new JComboBox<>(
                        new String[]{
                                "Study",
                                "Work",
                                "Personal",
                                "Shopping",
                                "Health",
                                "Others"
                        }
                );


        cmbPriority =
                new JComboBox<>(
                        new String[]{
                                "High",
                                "Medium",
                                "Low"
                        }
                );



        cmbStatus =
                new JComboBox<>(
                        new String[]{
                                "Pending",
                                "In Progress",
                                "Completed"
                        }
                );



        txtDueDate =
                new JTextField(task.getDueDate());



        cmbCategory.setSelectedItem(
                task.getCategory()
        );


        cmbPriority.setSelectedItem(
                task.getPriority()
        );


        cmbStatus.setSelectedItem(
                task.getStatus()
        );



        int row=0;


        addField(panel,gbc,row++,
                "Title",
                txtTitle);


        addField(panel,gbc,row++,
                "Description",
                new JScrollPane(txtDescription));


        addField(panel,gbc,row++,
                "Category",
                cmbCategory);


        addField(panel,gbc,row++,
                "Priority",
                cmbPriority);


        addField(panel,gbc,row++,
                "Due Date",
                txtDueDate);


        addField(panel,gbc,row++,
                "Status",
                cmbStatus);



        btnUpdate =
                new JButton("Update Task");


        btnUpdate.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );


        gbc.gridx=0;
        gbc.gridy=row;
        gbc.gridwidth=2;


        panel.add(btnUpdate,gbc);



        add(panel,BorderLayout.CENTER);



        btnUpdate.addActionListener(e -> updateTask());


    }




    private void addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            Component component){



        gbc.gridx=0;
        gbc.gridy=row;
        gbc.gridwidth=1;


        panel.add(
                new JLabel(label),
                gbc
        );



        gbc.gridx=1;


        panel.add(
                component,
                gbc
        );


    }





    private void updateTask(){


        Task updated =
                new Task(

                        task.getTaskId(),

                        txtTitle.getText(),

                        txtDescription.getText(),

                        cmbCategory.getSelectedItem().toString(),

                        cmbPriority.getSelectedItem().toString(),

                        txtDueDate.getText(),

                        cmbStatus.getSelectedItem().toString()

                );



        TaskDAO dao =
                new TaskDAO();



        if(dao.updateTask(updated)){


            JOptionPane.showMessageDialog(
                    this,
                    "Task Updated Successfully!"
            );


            dispose();


        }else{


            JOptionPane.showMessageDialog(
                    this,
                    "Update Failed!"
            );


        }


    }

}
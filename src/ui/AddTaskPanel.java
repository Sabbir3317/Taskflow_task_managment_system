package ui;

import dao.TaskDAO;
import model.Task;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AddTaskPanel extends JPanel {

    private JTextField txtTitle;
    private JTextArea txtDescription;

    private JComboBox<String> cmbCategory;
    private JComboBox<String> cmbPriority;
    private JComboBox<String> cmbStatus;

    private JTextField txtDueDate;

    private JButton btnSave;

    public AddTaskPanel() {

        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setBorder(new EmptyBorder(30,40,30,40));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12,12,12,12);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Add New Task");

        title.setFont(new Font("Segoe UI",Font.BOLD,28));

        title.setHorizontalAlignment(SwingConstants.CENTER);

        add(title,BorderLayout.NORTH);

        Font font = new Font("Segoe UI",Font.PLAIN,16);

        txtTitle = new JTextField(25);
        txtTitle.setFont(font);

        txtDescription = new JTextArea(4,25);
        txtDescription.setFont(font);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);

        JScrollPane descScroll =
                new JScrollPane(txtDescription);

        cmbCategory = new JComboBox<>(new String[]{

                "Study",
                "Work",
                "Personal",
                "Shopping",
                "Health",
                "Others"

        });

        cmbPriority = new JComboBox<>(new String[]{

                "High",
                "Medium",
                "Low"

        });

        cmbStatus = new JComboBox<>(new String[]{

                "Pending",
                "In Progress",
                "Completed"

        });

        txtDueDate = new JTextField("2026-07-16");

        txtDueDate.setFont(font);

        cmbCategory.setFont(font);
        cmbPriority.setFont(font);
        cmbStatus.setFont(font);

        int y=0;

        addRow(formPanel,gbc,y++,"Task Title",txtTitle);

        addRow(formPanel,gbc,y++,"Description",descScroll);

        addRow(formPanel,gbc,y++,"Category",cmbCategory);

        addRow(formPanel,gbc,y++,"Priority",cmbPriority);

        addRow(formPanel,gbc,y++,"Due Date",txtDueDate);

        addRow(formPanel,gbc,y++,"Status",cmbStatus);

        btnSave = new JButton("Save Task");

        btnSave.setFont(new Font("Segoe UI",Font.BOLD,18));

        gbc.gridx=0;
        gbc.gridy=y;
        gbc.gridwidth=2;

        formPanel.add(btnSave,gbc);

        add(formPanel,BorderLayout.CENTER);

        btnSave.addActionListener(e->saveTask());

    }

    private void addRow(JPanel panel,
                        GridBagConstraints gbc,
                        int row,
                        String label,
                        Component component){

        JLabel lbl = new JLabel(label);

        lbl.setFont(new Font("Segoe UI",Font.PLAIN,16));

        gbc.gridx=0;
        gbc.gridy=row;
        gbc.gridwidth=1;

        panel.add(lbl,gbc);

        gbc.gridx=1;

        panel.add(component,gbc);

    }

    private void saveTask(){

        if(txtTitle.getText().trim().isEmpty()){

            JOptionPane.showMessageDialog(
                    this,
                    "Task Title is required!"
            );

            return;

        }

        Task task = new Task(

                txtTitle.getText(),

                txtDescription.getText(),

                cmbCategory.getSelectedItem().toString(),

                cmbPriority.getSelectedItem().toString(),

                txtDueDate.getText(),

                cmbStatus.getSelectedItem().toString()

        );

        TaskDAO dao = new TaskDAO();

        if(dao.addTask(task)){

            JOptionPane.showMessageDialog(

                    this,

                    "Task Added Successfully!"

            );

            clearFields();

        }else{

            JOptionPane.showMessageDialog(

                    this,

                    "Failed to Add Task!"

            );

        }

    }

    private void clearFields(){

        txtTitle.setText("");

        txtDescription.setText("");

        cmbCategory.setSelectedIndex(0);

        cmbPriority.setSelectedIndex(0);

        cmbStatus.setSelectedIndex(0);

        txtDueDate.setText("");

    }

}
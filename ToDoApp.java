package sample;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;

public class ToDoApp extends JFrame {

    private JTextField textField;
    private JList<String> taskList;
    private DefaultListModel<String> listModel;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                ToDoApp frame = new ToDoApp();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public ToDoApp() {
        setTitle("To-Do List App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 400);
        getContentPane().setLayout(null);

        JLabel lbl = new JLabel("Enter Task:");
        lbl.setBounds(20, 10, 100, 30);
        getContentPane().add(lbl);

        textField = new JTextField();
        textField.setBounds(20, 45, 260, 30);
        getContentPane().add(textField);

        JButton btnAdd = new JButton("Add");
        btnAdd.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnAdd.setBounds(300, 45, 100, 30);
        getContentPane().add(btnAdd);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnDelete.setBounds(160, 300, 100, 30);
        getContentPane().add(btnDelete);

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(taskList);
        scroll.setBounds(20, 95, 380, 190);
        getContentPane().add(scroll);

        // Add Button Action
        btnAdd.addActionListener(e -> {
            String task = textField.getText();
            if (!task.isEmpty()) {
                listModel.addElement(task);
                textField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a task!");
            }
        });

        // Delete Button Action
        btnDelete.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                listModel.remove(index);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task to delete!");
            }
        });
    }
}

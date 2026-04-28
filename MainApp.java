import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class Student {
    String name;
    int roll;
    double marks;

    Student(String name, int roll, double marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }
}

class LoginFrame extends JFrame implements ActionListener {
    JTextField userField;
    JPasswordField passField;

    LoginFrame() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);

        add(new JLabel("Student Management System")).setBounds(40, 10, 220, 30);

        add(new JLabel("Username:")).setBounds(20, 50, 80, 25);
        userField = new JTextField();
        userField.setBounds(100, 50, 150, 25);
        add(userField);

        add(new JLabel("Password:")).setBounds(20, 80, 80, 25);
        passField = new JPasswordField();
        passField.setBounds(100, 80, 150, 25);
        add(passField);

        JButton login = new JButton("Login");
        login.setBounds(100, 120, 80, 25);
        add(login);

        login.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (userField.getText().equals("admin") &&
                new String(passField.getPassword()).equals("1234")) {
            new StudentGUI();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login!");
        }
    }
}

class StudentGUI extends JFrame {

    ArrayList<Student> students = new ArrayList<>();

    CardLayout cl = new CardLayout();
    JPanel mainPanel = new JPanel(cl);

    JTextField nameField, rollField, marksField, searchField;
    JLabel statusLabel;

    DefaultTableModel tableModel;
    JTable displayTable, deleteTable;

    StudentGUI() {
        setTitle("Student Management System");
        setSize(700, 500);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[] { "Roll No", "Name", "Marks" }, 0);

        displayTable = new JTable(tableModel);
        deleteTable = new JTable(tableModel);

        JTabbedPane ribbon = new JTabbedPane();

        JPanel home = new JPanel();
        JButton addTab = new JButton("Add");
        JButton displayTab = new JButton("Display");
        JButton deleteTab = new JButton("Delete");
        JButton saveTab = new JButton("Save");

        home.add(addTab);
        home.add(displayTab);
        home.add(deleteTab);
        home.add(saveTab);

        JPanel searchTab = new JPanel();
        JButton searchBtnTab = new JButton("Search");
        searchTab.add(searchBtnTab);

        ribbon.addTab("Home", home);
        ribbon.addTab("Search", searchTab);

        add(ribbon, BorderLayout.NORTH);

        JPanel addPanel = new JPanel(null);

        addPanel.add(new JLabel("Name:")).setBounds(50, 50, 100, 30);
        nameField = new JTextField();
        nameField.setBounds(150, 50, 200, 30);
        addPanel.add(nameField);

        addPanel.add(new JLabel("Roll:")).setBounds(50, 100, 100, 30);
        rollField = new JTextField();
        rollField.setBounds(150, 100, 200, 30);
        addPanel.add(rollField);

        addPanel.add(new JLabel("Marks:")).setBounds(50, 150, 100, 30);
        marksField = new JTextField();
        marksField.setBounds(150, 150, 200, 30);
        addPanel.add(marksField);

        JButton addBtn = new JButton("Add Student");
        addBtn.setBounds(150, 200, 150, 30);
        addPanel.add(addBtn);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(320, 200, 100, 30);
        addPanel.add(clearBtn);

        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.add(new JScrollPane(displayTable));

        JPanel deletePanel = new JPanel(new BorderLayout());
        deletePanel.add(new JScrollPane(deleteTable));

        JButton deleteBtn = new JButton("Delete Selected");
        deletePanel.add(deleteBtn, BorderLayout.SOUTH);

        JPanel searchPanel = new JPanel(null);

        searchPanel.add(new JLabel("Enter Roll:")).setBounds(50, 50, 100, 30);
        searchField = new JTextField();
        searchField.setBounds(150, 50, 200, 30);
        searchPanel.add(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(150, 100, 100, 30);
        searchPanel.add(searchBtn);

        JTable searchTable = new JTable(new DefaultTableModel(
                new String[] { "Roll No", "Name", "Marks" }, 0));

        JScrollPane sp = new JScrollPane(searchTable);
        sp.setBounds(50, 150, 500, 200);
        searchPanel.add(sp);

        mainPanel.add(addPanel, "Add");
        mainPanel.add(displayPanel, "Display");
        mainPanel.add(deletePanel, "Delete");
        mainPanel.add(searchPanel, "Search");

        add(mainPanel, BorderLayout.CENTER);

        statusLabel = new JLabel("Welcome");
        add(statusLabel, BorderLayout.SOUTH);

        Runnable refreshTable = () -> {
            tableModel.setRowCount(0);
            for (Student s : students) {
                tableModel.addRow(new Object[] { s.roll, s.name, s.marks });
            }
        };

        addTab.addActionListener(e -> cl.show(mainPanel, "Add"));

        displayTab.addActionListener(e -> {
            refreshTable.run();
            cl.show(mainPanel, "Display");
        });

        deleteTab.addActionListener(e -> {
            refreshTable.run();
            cl.show(mainPanel, "Delete");
        });

        searchBtnTab.addActionListener(e -> cl.show(mainPanel, "Search"));

        saveTab.addActionListener(e -> {
            try (PrintWriter pw = new PrintWriter("students.txt")) {
                for (Student s : students)
                    pw.println(s.roll + "," + s.name + "," + s.marks);
                statusLabel.setText("Saved!");
            } catch (Exception ex) {
                statusLabel.setText("Error saving");
            }
        });

        addBtn.addActionListener(e -> {
            String name = nameField.getText();
            String rollText = rollField.getText();
            String marksText = marksField.getText();

            if (!name.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(this, "Invalid Name");
                return;
            }

            if (!rollText.matches("\\d+") || !marksText.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Numbers only");
                return;
            }

            int roll = Integer.parseInt(rollText);

            for (Student s : students) {
                if (s.roll == roll) {
                    JOptionPane.showMessageDialog(this, "Duplicate Roll");
                    return;
                }
            }

            double marks = Double.parseDouble(marksText);

            students.add(new Student(name, roll, marks));
            refreshTable.run();

            statusLabel.setText("Student Added");
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            marksField.setText("");
            nameField.requestFocus();
            statusLabel.setText("Fields Cleared");
        });

        deleteBtn.addActionListener(e -> {
            int row = deleteTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select row first");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Delete?");
            if (confirm == 0) {
                students.remove(row);
                refreshTable.run();
                statusLabel.setText("Deleted");
            }
        });

        searchBtn.addActionListener(e -> {
            String rollText = searchField.getText();

            if (!rollText.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Invalid roll");
                return;
            }

            int roll = Integer.parseInt(rollText);

            DefaultTableModel sm = (DefaultTableModel) searchTable.getModel();
            sm.setRowCount(0);

            for (Student s : students) {
                if (s.roll == roll) {
                    sm.addRow(new Object[] { s.roll, s.name, s.marks });
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Not Found");
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

public class MainApp {
    public static void main(String[] args) {
        new LoginFrame();
    }
}
Created a Student Grade Calculator using Java that calculates total marks, percentage, and assigns grades based on performance. The system supports multiple students, identifies weak subjects, and provides structured output. The project emphasizes logical implementation, data handling, and academic performance analysis.
//student grading
import java.util.*;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> names = new HashSet<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sc.nextLine(); // buffer clear

            System.out.println("\n===== Student " + i + " =====");

            String name;

            // Duplicate name check loop
            while (true) {
                System.out.print("Enter Name: ");
                name = sc.nextLine();

                if (names.contains(name)) {
                    System.out.println("⚠ Student name already exists! Enter a different name.");
                } else {
                    names.add(name);
                    break;
                }
            }

            System.out.print("Enter marks in C Language: ");
            int c = sc.nextInt();

            System.out.print("Enter marks in C++: ");
            int c2 = sc.nextInt();

            System.out.print("Enter marks in Java: ");
            int j = sc.nextInt();

            System.out.print("Enter marks in Python: ");
            int p = sc.nextInt();

            int total = c + c2 + j + p;
            double percentage = total / 4.0;

            // Grade logic
            String grade;
            if (percentage >= 75)
                grade = "A";
            else if (percentage >= 60)
                grade = "B";
            else if (percentage >= 50)
                grade = "C";
            else
                grade = "Fail";

            // Weak subject logic
            int min = c;
            String weak = "C";

            if (c2 < min) {
                min = c2;
                weak = "C++";
            }
            if (j < min) {
                min = j;
                weak = "Java";
            }
            if (p < min) {
                min = p;
                weak = "Python";
            }

            // Output
            System.out.println("\n--- RESULT ---");
            System.out.println("Name: " + name);
            System.out.println("Total Marks: " + total);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);
            System.out.println("Weak Subject: " + weak + " (" + min + " marks)");

            // Percentage Bar
            System.out.print("Performance: ");
            int bars = (int) (percentage / 5);

            for (int k = 0; k < bars; k++) {
                System.out.print("█");
            }

            System.out.println();
        }

        sc.close();
    }
}
Developed a Student Management System using Java with a GUI interface (Swing). The system allows users to add, search, display, and delete student records efficiently. It includes input validation, table-based data display (JTable), login authentication, and file handling for data storage. The project focuses on user-friendly design and real-world data management functionality.
//student management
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
Designed and implemented an ATM Interface using Java to simulate basic banking operations. The system includes PIN authentication, balance checking, deposit, withdrawal, transaction history, and mini statement features. It ensures secure user interaction and demonstrates object-oriented programming concepts with real-world banking logic.
//ATM Machine
import java.util.*;

// Bank Account Class
class BankAccount {
    private double balance;
    private ArrayList<String> history = new ArrayList<>();

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            return true;
        } else {
            return false;
        }
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String h : history) {
                System.out.println(h);
            }
        }
    }

    public void miniStatement() {
    if (history.isEmpty()) {
        System.out.println("No transactions yet.");
    } else {
        System.out.println("Mini Statement (All Transactions):");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

}
}

// ATM Class
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(1000);

        int correctPin = 1234;
        int attempts = 3;
        int enteredPin;

        // PIN Authentication
        while (attempts > 0) {
            System.out.print("Enter ATM PIN: ");
            enteredPin = sc.nextInt();

            if (enteredPin == correctPin) {
                System.out.println("✅ Access Granted\n");
                break;
            } else {
                attempts--;
                System.out.println("❌ Wrong PIN! Attempts left: " + attempts);
            }
        }

        if (attempts == 0) {
            System.out.println("🚫 Card Blocked!");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Mini Statement");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    double bal = account.getBalance();
                    System.out.println("💰 Balance: " + bal);

                    if (bal < 500) {
                        System.out.println("⚠ Low Balance Alert!");
                    }
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();

                    if (dep > 0) {
                        account.deposit(dep);
                        System.out.println("✅ Deposit Successful!");
                    } else {
                        System.out.println("❌ Invalid amount!");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdraw amount: ");
                    double wd = sc.nextDouble();

                    if (wd <= 0) {
                        System.out.println("❌ Invalid amount!");
                    } else if (account.withdraw(wd)) {
                        System.out.println("✅ Withdrawal Successful!");
                    } else {
                        System.out.println("❌ Insufficient Balance!");
                    }
                    break;

                case 4:
                    account.showHistory();
                    break;

                case 5:
                    account.miniStatement();
                    break;

                case 6:
                    System.out.println("Thank you for using ATM 😊");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}


package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.ResultSet;

public class Employee_Info extends JFrame {

    JTable table;
    JButton back;

    Employee_Info() {

        Color darkBlue = new Color(16, 71, 161);

        Color skyBlue = new Color(90, 170, 230);

        Color lightBlue = new Color(120, 190, 245);

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 990, 590);

        panel.setBackground(darkBlue);

        panel.setLayout(null);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("EMPLOYEE INFORMATION");

        heading.setBounds(280, 15, 420, 30);

        heading.setForeground(Color.WHITE);

        heading.setFont(new Font("Tahoma", Font.BOLD, 24));

        panel.add(heading);

        // TABLE

        table = new JTable();

        table.setBackground(lightBlue);

        table.setForeground(Color.BLACK);

        table.setRowHeight(28);

        table.setFont(new Font("Tahoma", Font.PLAIN, 14));

        table.setGridColor(Color.BLACK);

        // TABLE HEADER

        JTableHeader header = table.getTableHeader();

        header.setBackground(skyBlue);

        header.setForeground(Color.WHITE);

        header.setFont(new Font("Tahoma", Font.BOLD, 15));

        // SCROLL PANE

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(20, 80, 950, 400);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        skyBlue,
                        2
                )
        );

        panel.add(scrollPane);

        // DATABASE LOAD

        try {

            conn c = new conn();

            String q = "select * from employee_info";

            ResultSet rs =
                    c.statement.executeQuery(q);

            table.setModel(
                    DbUtils.resultSetToTableModel(rs)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // COLUMN LABELS

        JLabel l1 = new JLabel("Name");

        l1.setBounds(35, 50, 100, 20);

        l1.setForeground(Color.WHITE);

        l1.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l1);

        JLabel l2 = new JLabel("Age");

        l2.setBounds(180, 50, 100, 20);

        l2.setForeground(Color.WHITE);

        l2.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l2);

        JLabel l3 = new JLabel("Phone");

        l3.setBounds(315, 50, 100, 20);

        l3.setForeground(Color.WHITE);

        l3.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l3);

        JLabel l4 = new JLabel("Salary");

        l4.setBounds(455, 50, 100, 20);

        l4.setForeground(Color.WHITE);

        l4.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l4);

        JLabel l5 = new JLabel("Gmail");

        l5.setBounds(610, 50, 100, 20);

        l5.setForeground(Color.WHITE);

        l5.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l5);

        JLabel l6 = new JLabel("Voter ID");

        l6.setBounds(810, 50, 100, 20);

        l6.setForeground(Color.WHITE);

        l6.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l6);

        // BACK BUTTON

        back = new JButton("Back");

        back.setBounds(430, 520, 130, 35);

        back.setBackground(skyBlue);

        back.setForeground(Color.WHITE);

        back.setFont(new Font("Tahoma", Font.BOLD, 15));

        back.setFocusPainted(false);

        back.addActionListener(e -> setVisible(false));

        panel.add(back);

        // FRAME

        setUndecorated(true);

        setLayout(null);

        setSize(1000, 600);

        getContentPane().setBackground(darkBlue);

        setLocationRelativeTo(null);

        getRootPane().setBorder(
                BorderFactory.createLineBorder(Color.WHITE, 4)
        );

        setVisible(true);
    }

    public static void main(String[] args) {

        new Employee_Info();
    }
}
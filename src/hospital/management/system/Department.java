package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Department extends JFrame implements ActionListener {

    JTable table;
    JButton back;

    Department() {

        setTitle("Department");

        setSize(700, 500);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        Color darkBlue = new Color(16, 71, 161);

        Color skyBlue = new Color(174, 217, 247);

        Color lightBlue = new Color(210, 235, 252);

        // PANEL

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 685, 485);

        panel.setBackground(darkBlue);

        panel.setLayout(null);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("DEPARTMENT DETAILS");

        heading.setBounds(190, 15, 320, 30);

        heading.setForeground(Color.WHITE);

        heading.setFont(new Font("Tahoma", Font.BOLD, 24));

        panel.add(heading);

        // COLUMN LABELS

        JLabel lblDepartment = new JLabel("Department");

        lblDepartment.setBounds(90, 60, 150, 20);

        lblDepartment.setForeground(Color.WHITE);

        lblDepartment.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblDepartment);

        JLabel lblPhone = new JLabel("Phone Number");

        lblPhone.setBounds(400, 60, 150, 20);

        lblPhone.setForeground(Color.WHITE);

        lblPhone.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblPhone);

        // TABLE

        table = new JTable();

        table.setBackground(lightBlue);

        table.setForeground(Color.BLACK);

        table.setFont(new Font("Tahoma", Font.PLAIN, 14));

        table.setRowHeight(28);

        // TABLE HEADER

        JTableHeader header = table.getTableHeader();

        header.setBackground(skyBlue);

        header.setForeground(Color.BLACK);

        header.setFont(new Font("Tahoma", Font.BOLD, 15));

        // SCROLL PANE

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(20, 90, 645, 280);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        skyBlue,
                        2
                )
        );

        panel.add(scrollPane);

        // DATABASE

        try {

            conn c = new conn();

            ResultSet rs =
                    c.statement.executeQuery(
                            "select * from department"
                    );

            table.setModel(
                    DbUtils.resultSetToTableModel(rs)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // BACK BUTTON

        back = new JButton("Back");

        back.setBounds(280, 420, 120, 35);

        back.setBackground(skyBlue);

        back.setForeground(Color.WHITE);

        back.setFont(new Font("Tahoma", Font.BOLD, 15));

        back.setFocusPainted(false);

        back.addActionListener(this);

        panel.add(back);

        setUndecorated(true);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        setVisible(false);
    }

    public static void main(String[] args) {

        new Department();
    }
}
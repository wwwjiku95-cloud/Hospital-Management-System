package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.ResultSet;

public class Ambulance extends JFrame {

    JTable table;

    Ambulance() {

        setTitle("Ambulance");

        setSize(1000, 600);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        Color darkBlue = new Color(16, 71, 161);

        Color skyBlue = new Color(174, 217, 247);

        Color lightBlue = new Color(210, 235, 252);

        // PANEL

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 985, 585);

        panel.setLayout(null);

        panel.setBackground(darkBlue);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("AMBULANCE DETAILS");

        heading.setBounds(320, 20, 400, 30);

        heading.setForeground(Color.WHITE);

        heading.setFont(new Font("Tahoma", Font.BOLD, 24));

        panel.add(heading);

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

        scrollPane.setBounds(20, 90, 945, 380);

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

            String q = "select * from ambulance";

            ResultSet rs = c.statement.executeQuery(q);

            table.setModel(
                    DbUtils.resultSetToTableModel(rs)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // COLUMN LABELS

        JLabel l1 = new JLabel("Name");

        l1.setBounds(50, 60, 100, 20);

        l1.setForeground(Color.WHITE);

        l1.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l1);

        JLabel l2 = new JLabel("Gender");

        l2.setBounds(220, 60, 100, 20);

        l2.setForeground(Color.WHITE);

        l2.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l2);

        JLabel l3 = new JLabel("Car Name");

        l3.setBounds(380, 60, 100, 20);

        l3.setForeground(Color.WHITE);

        l3.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l3);

        JLabel l4 = new JLabel("Availability");

        l4.setBounds(570, 60, 120, 20);

        l4.setForeground(Color.WHITE);

        l4.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l4);

        JLabel l5 = new JLabel("Location");

        l5.setBounds(790, 60, 100, 20);

        l5.setForeground(Color.WHITE);

        l5.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(l5);

        // BACK BUTTON

        JButton back = new JButton("Back");

        back.setBounds(430, 515, 120, 35);

        back.setBackground(skyBlue);

        back.setForeground(Color.BLACK);

        back.setFont(new Font("Tahoma", Font.BOLD, 15));

        back.setFocusPainted(false);

        back.addActionListener(e -> setVisible(false));

        panel.add(back);

        setUndecorated(true);

        setVisible(true);
    }

    public static void main(String[] args) {

        new Ambulance();
    }
}
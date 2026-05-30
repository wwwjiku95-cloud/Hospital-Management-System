package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Room extends JFrame implements ActionListener {

    JTable table;
    JButton back;

    Room() {

        // FRAME

        setSize(900, 600);

        setLocationRelativeTo(null);

        setUndecorated(true);

        setLayout(null);

        // MAIN PANEL

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 890, 590);

        panel.setBackground(new Color(16, 71, 161));

        panel.setLayout(null);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("ROOM DETAILS");

        heading.setBounds(300, 15, 320, 35);

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 28)
        );

        panel.add(heading);

        // TABLE

        table = new JTable();

        table.setBackground(new Color(174, 217, 247));

        table.setForeground(new Color(20, 20, 20));

        table.setFont(
                new Font("Tahoma", Font.PLAIN, 13)
        );

        table.setRowHeight(28);

        // TABLE HEADER

        JTableHeader header = table.getTableHeader();

        header.setBackground(new Color(90, 170, 230));

        header.setForeground(Color.WHITE);

        header.setFont(
                new Font("Tahoma", Font.BOLD, 14)
        );

        // SCROLL PANE

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(20, 80, 540, 390);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(90, 170, 230),
                        2
                )
        );

        panel.add(scrollPane);

        // LOAD TABLE DATA

        try {

            conn c = new conn();

            String q = "select * from room";

            ResultSet resultSet = c.statement.executeQuery(q);

            table.setModel(
                    DbUtils.resultSetToTableModel(resultSet)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // COLUMN LABELS

        JLabel l1 = new JLabel("Room No");

        l1.setBounds(35, 50, 100, 20);

        l1.setForeground(Color.WHITE);

        l1.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        panel.add(l1);

        JLabel l2 = new JLabel("Availability");

        l2.setBounds(180, 50, 120, 20);

        l2.setForeground(Color.WHITE);

        l2.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        panel.add(l2);

        JLabel l3 = new JLabel("Price");

        l3.setBounds(345, 50, 100, 20);

        l3.setForeground(Color.WHITE);

        l3.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        panel.add(l3);

        JLabel l4 = new JLabel("Room Type");

        l4.setBounds(455, 50, 120, 20);

        l4.setForeground(Color.WHITE);

        l4.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        panel.add(l4);

        // IMAGE

        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/roomm.png")
        );

        Image image = imageIcon.getImage().getScaledInstance(
                240,
                240,
                Image.SCALE_SMOOTH
        );

        JLabel imageLabel = new JLabel(
                new ImageIcon(image)
        );

        imageLabel.setBounds(610, 160, 240, 240);

        panel.add(imageLabel);

        // BACK BUTTON

        back = new JButton("Back");

        back.setBounds(220, 510, 140, 38);

        back.setBackground(new Color(90, 170, 230));

        back.setForeground(Color.WHITE);

        back.setFont(
                new Font("Tahoma", Font.BOLD, 14)
        );

        back.setFocusPainted(false);

        back.setBorderPainted(false);

        back.addActionListener(this);

        panel.add(back);

        // FRAME VISIBLE

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        setVisible(false);
    }

    public static void main(String[] args) {

        new Room();
    }
}
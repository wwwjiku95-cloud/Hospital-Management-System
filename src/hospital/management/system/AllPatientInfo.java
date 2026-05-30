package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class AllPatientInfo extends JFrame implements ActionListener {

    JTable table;
    JButton back;

    AllPatientInfo() {

        // MAIN COLORS

        Color darkBlue = new Color(16, 71, 161);

        Color skyBlue = new Color(174, 217, 247);

        Color deepSky = new Color(140, 200, 240);

        // PANEL

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 990, 590);

        panel.setBackground(darkBlue);

        panel.setLayout(null);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("ALL PATIENT INFORMATION");

        heading.setBounds(260, 15, 500, 30);

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font("Tahoma", Font.BOLD, 22)
        );

        panel.add(heading);

        // COLUMN LABELS

        String[] labels = {
                "ID",
                "Number",
                "Name",
                "Gender",
                "Disease",
                "Room",
                "Time",
                "Deposit"
        };

        int[] xPositions = {
                20,
                130,
                250,
                360,
                470,
                590,
                700,
                850
        };

        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i]);

            label.setBounds(
                    xPositions[i],
                    55,
                    100,
                    20
            );

            label.setForeground(Color.WHITE);

            label.setFont(
                    new Font(
                            "Tahoma",
                            Font.BOLD,
                            14
                    )
            );

            panel.add(label);
        }

        // TABLE

        table = new JTable();

        table.setBackground(skyBlue);

        table.setForeground(Color.BLACK);

        table.setRowHeight(25);

        table.setFont(
                new Font("Tahoma", Font.PLAIN, 13)
        );

        // TABLE HEADER

        JTableHeader header = table.getTableHeader();

        header.setBackground(deepSky);

        header.setForeground(Color.BLACK);

        header.setFont(
                new Font("Tahoma", Font.BOLD, 14)
        );

        // SCROLL PANE

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(10, 85, 970, 390);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        deepSky,
                        2
                )
        );

        panel.add(scrollPane);

        // DATABASE LOAD

        try {

            conn c = new conn();

            ResultSet rs =
                    c.statement.executeQuery(
                            "select * from patient_info"
                    );

            table.setModel(
                    DbUtils.resultSetToTableModel(rs)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // BACK BUTTON

        back = new JButton("Back");

        back.setBounds(430, 520, 120, 32);

        back.setBackground(skyBlue);

        back.setForeground(Color.BLACK);

        back.setFocusPainted(false);

        back.setFont(
                new Font("Tahoma", Font.BOLD, 13)
        );

        back.addActionListener(this);

        panel.add(back);

        // FRAME

        setUndecorated(true);

        setLayout(null);

        setSize(1000, 600);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        setVisible(false);
    }

    public static void main(String[] args) {

        new AllPatientInfo();
    }
}
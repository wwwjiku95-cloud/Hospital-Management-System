package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.ResultSet;

public class SearchRoom extends JFrame {

    JTable table;
    Choice choice;

    SearchRoom() {

        // MAIN COLORS

        Color darkBlue = new Color(16, 71, 161);
        Color skyBlue = new Color(174, 217, 247);
        Color deepSky = new Color(140, 200, 240);

        // PANEL

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 890, 590);

        panel.setLayout(null);

        panel.setBackground(darkBlue);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("SEARCH ROOM");

        heading.setBounds(320, 20, 300, 30);

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font("Tahoma", Font.BOLD, 22)
        );

        panel.add(heading);

        // ROOM STATUS LABEL

        JLabel lblAvailability = new JLabel("Room Status");

        lblAvailability.setBounds(30, 70, 120, 20);

        lblAvailability.setForeground(Color.WHITE);

        lblAvailability.setFont(
                new Font("Tahoma", Font.BOLD, 14)
        );

        panel.add(lblAvailability);

        // CHOICE BOX

        choice = new Choice();

        choice.setBounds(170, 70, 150, 25);

        choice.setBackground(Color.WHITE);

        choice.setForeground(Color.BLACK);

        choice.add("Available");

        choice.add("Occupied");

        panel.add(choice);

        // TABLE LABELS

        String[] labels = {
                "Room Number",
                "Availability",
                "Price",
                "Room Type"
        };

        int[] x = {
                50,
                250,
                450,
                650
        };

        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i]);

            label.setBounds(x[i], 110, 150, 20);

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

        scrollPane.setBounds(10, 140, 870, 300);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        deepSky,
                        2
                )
        );

        panel.add(scrollPane);

        // LOAD ROOM DATA

        try {

            conn c = new conn();

            ResultSet rs =
                    c.statement.executeQuery(
                            "select * from room"
                    );

            table.setModel(
                    DbUtils.resultSetToTableModel(rs)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // SEARCH BUTTON

        JButton search = new JButton("Search");

        search.setBounds(350, 70, 120, 30);

        search.setBackground(skyBlue);

        search.setForeground(Color.BLACK);

        search.setFocusPainted(false);

        search.setFont(
                new Font("Tahoma", Font.BOLD, 13)
        );

        panel.add(search);

        search.addActionListener(e -> {

            try {

                conn c = new conn();

                String q =
                        "select * from room where availability = '"
                                + choice.getSelectedItem()
                                + "'";

                ResultSet rs =
                        c.statement.executeQuery(q);

                table.setModel(
                        DbUtils.resultSetToTableModel(rs)
                );

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // BACK BUTTON

        JButton back = new JButton("Back");

        back.setBounds(500, 70, 120, 30);

        back.setBackground(skyBlue);

        back.setForeground(Color.BLACK);

        back.setFocusPainted(false);

        back.setFont(
                new Font("Tahoma", Font.BOLD, 13)
        );

        panel.add(back);

        back.addActionListener(e -> setVisible(false));

        // FRAME

        setUndecorated(true);

        setLayout(null);

        setSize(900, 600);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public static void main(String[] args) {

        new SearchRoom();
    }
}
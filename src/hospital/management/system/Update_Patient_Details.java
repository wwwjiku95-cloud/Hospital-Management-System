package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class Update_Patient_Details extends JFrame {

    Choice choice;

    JTextField textRoom;
    JTextField textTime;
    JTextField textPaid;
    JTextField textPending;

    JLabel lblName;

    Update_Patient_Details() {

        // COLORS

        Color darkBlue = new Color(16, 71, 161);

        Color skyBlue = new Color(174, 217, 247);

        // PANEL

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBounds(5, 5, 940, 490);

        panel.setBackground(darkBlue);

        add(panel);

        // HEADING

        JLabel heading = new JLabel("UPDATE PATIENT DETAILS");

        heading.setBounds(240, 20, 450, 30);

        heading.setForeground(Color.WHITE);

        heading.setFont(new Font("Tahoma", Font.BOLD, 24));

        panel.add(heading);

        // PATIENT NUMBER

        JLabel lblID = new JLabel("Patient Number");

        lblID.setBounds(30, 80, 150, 20);

        lblID.setForeground(Color.WHITE);

        lblID.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblID);

        choice = new Choice();

        choice.setBounds(220, 80, 180, 25);

        choice.setBackground(Color.WHITE);

        choice.setForeground(Color.BLACK);

        panel.add(choice);

        // LOAD PATIENT NUMBERS

        try {

            conn c = new conn();

            ResultSet rs =
                    c.statement.executeQuery(
                            "select * from patient_info"
                    );

            while (rs.next()) {

                choice.add(
                        rs.getString("number")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        // NAME

        JLabel lblNameTitle = new JLabel("Name");

        lblNameTitle.setBounds(30, 130, 150, 20);

        lblNameTitle.setForeground(Color.WHITE);

        lblNameTitle.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblNameTitle);

        lblName = new JLabel();

        lblName.setBounds(220, 130, 250, 20);

        lblName.setForeground(Color.WHITE);

        lblName.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblName);

        // ROOM NUMBER

        JLabel lblRoom = new JLabel("Room Number");

        lblRoom.setBounds(30, 180, 150, 20);

        lblRoom.setForeground(Color.WHITE);

        lblRoom.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblRoom);

        textRoom = new JTextField();

        textRoom.setBounds(220, 180, 180, 25);

        textRoom.setBackground(Color.WHITE);

        textRoom.setForeground(Color.BLACK);

        panel.add(textRoom);

        // IN TIME

        JLabel lblTime = new JLabel("In Time");

        lblTime.setBounds(30, 230, 150, 20);

        lblTime.setForeground(Color.WHITE);

        lblTime.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblTime);

        textTime = new JTextField();

        textTime.setBounds(220, 230, 180, 25);

        textTime.setBackground(Color.WHITE);

        textTime.setForeground(Color.BLACK);

        panel.add(textTime);

        // DEPOSIT

        JLabel lblPaid = new JLabel("Deposit");

        lblPaid.setBounds(30, 280, 150, 20);

        lblPaid.setForeground(Color.WHITE);

        lblPaid.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblPaid);

        textPaid = new JTextField();

        textPaid.setBounds(220, 280, 180, 25);

        textPaid.setBackground(Color.WHITE);

        textPaid.setForeground(Color.BLACK);

        panel.add(textPaid);

        // PENDING AMOUNT

        JLabel lblPending = new JLabel("Pending Amount");

        lblPending.setBounds(30, 330, 150, 20);

        lblPending.setForeground(Color.WHITE);

        lblPending.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(lblPending);

        textPending = new JTextField();

        textPending.setBounds(220, 330, 180, 25);

        textPending.setBackground(Color.WHITE);

        textPending.setForeground(Color.BLACK);

        panel.add(textPending);

        // IMAGE

        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/updated.png")
        );

        Image image = imageIcon.getImage().getScaledInstance(
                300,
                300,
                Image.SCALE_SMOOTH
        );

        ImageIcon imageIcon1 = new ImageIcon(image);

        JLabel imageLabel = new JLabel(imageIcon1);

        imageLabel.setBounds(550, 100, 300, 300);

        panel.add(imageLabel);

        // CHECK BUTTON

        JButton check = new JButton("Check");

        check.setBounds(30, 400, 120, 32);

        check.setBackground(skyBlue);

        check.setForeground(Color.BLACK);

        check.setFocusPainted(false);

        check.setBorderPainted(false);

        check.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(check);

        check.addActionListener(e -> {

            try {

                conn c = new conn();

                ResultSet rs =
                        c.statement.executeQuery(
                                "select * from patient_info where number = '"
                                        + choice.getSelectedItem() + "'"
                        );

                while (rs.next()) {

                    lblName.setText(
                            rs.getString("name")
                    );

                    textRoom.setText(
                            rs.getString("room_number")
                    );

                    textTime.setText(
                            rs.getString("time")
                    );

                    textPaid.setText(
                            rs.getString("deposit")
                    );
                }

                ResultSet rs2 =
                        c.statement.executeQuery(
                                "select * from room where room_number = '"
                                        + textRoom.getText() + "'"
                        );

                while (rs2.next()) {

                    String price =
                            rs2.getString("price");

                    int amountPaid =
                            Integer.parseInt(
                                    textPaid.getText()
                            );

                    int pending =
                            Integer.parseInt(price)
                                    - amountPaid;

                    textPending.setText(
                            "" + pending
                    );
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // UPDATE BUTTON

        JButton update = new JButton("Update");

        update.setBounds(170, 400, 120, 32);

        update.setBackground(skyBlue);

        update.setForeground(Color.BLACK);

        update.setFocusPainted(false);

        update.setBorderPainted(false);

        update.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(update);

        update.addActionListener(e -> {

            try {

                conn c = new conn();

                String query =
                        "update patient_info set room_number = '"
                                + textRoom.getText()
                                + "', time = '"
                                + textTime.getText()
                                + "', deposit = '"
                                + textPaid.getText()
                                + "' where number = '"
                                + choice.getSelectedItem()
                                + "'";

                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(
                        null,
                        "Updated Successfully"
                );

                setVisible(false);

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // BACK BUTTON

        JButton back = new JButton("Back");

        back.setBounds(310, 400, 120, 32);

        back.setBackground(skyBlue);

        back.setForeground(Color.BLACK);

        back.setFocusPainted(false);

        back.setBorderPainted(false);

        back.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(back);

        back.addActionListener(e -> setVisible(false));

        // FRAME

        getContentPane().setBackground(darkBlue);

        setUndecorated(true);

        setSize(950, 500);

        setLocationRelativeTo(null);

        setLayout(null);

        getRootPane().setBorder(
                BorderFactory.createLineBorder(Color.WHITE, 4)
        );

        setVisible(true);
    }

    public static void main(String[] args) {

        new Update_Patient_Details();
    }
}
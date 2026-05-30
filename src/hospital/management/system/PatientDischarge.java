package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.util.Date;

public class PatientDischarge extends JFrame {

    Choice choice;
    JLabel rNO, inTime, outTime;

    PatientDischarge() {

        setTitle("Patient Discharge");

        setSize(800, 400);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        Color darkBlue = new Color(16, 71, 161);

        Color skyBlue = new Color(174, 217, 247);

        Color lightBlue = new Color(210, 235, 252);

        // PANEL

        JPanel panel = new JPanel();

        panel.setBounds(5, 5, 790, 390);

        panel.setLayout(null);

        panel.setBackground(darkBlue);

        add(panel);

        // HEADING

        JLabel lblCheckOut = new JLabel("PATIENT DISCHARGE");

        lblCheckOut.setBounds(230, 20, 350, 30);

        lblCheckOut.setFont(new Font("Tahoma", Font.BOLD, 24));

        lblCheckOut.setForeground(Color.WHITE);

        panel.add(lblCheckOut);

        // PATIENT NUMBER

        JLabel lblCustomerID = new JLabel("Patient Number");

        lblCustomerID.setBounds(40, 90, 150, 20);

        lblCustomerID.setFont(new Font("Tahoma", Font.BOLD, 15));

        lblCustomerID.setForeground(Color.WHITE);

        panel.add(lblCustomerID);

        choice = new Choice();

        choice.setBounds(220, 90, 180, 25);

        choice.setBackground(Color.WHITE);

        choice.setForeground(Color.BLACK);

        panel.add(choice);

        // LOAD PATIENT NUMBERS

        try {

            conn c = new conn();

            ResultSet resultSet =
                    c.statement.executeQuery(
                            "select * from patient_info"
                    );

            while (resultSet.next()) {

                choice.add(
                        resultSet.getString("number")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        // ROOM NUMBER

        JLabel lblRoomNumber = new JLabel("Room Number");

        lblRoomNumber.setBounds(40, 145, 150, 20);

        lblRoomNumber.setFont(new Font("Tahoma", Font.BOLD, 15));

        lblRoomNumber.setForeground(Color.WHITE);

        panel.add(lblRoomNumber);

        rNO = new JLabel();

        rNO.setBounds(220, 145, 250, 20);

        rNO.setForeground(Color.WHITE);

        rNO.setFont(new Font("Tahoma", Font.BOLD, 15));

        panel.add(rNO);

        // IN TIME

        JLabel lblInTime = new JLabel("In Time");

        lblInTime.setBounds(40, 200, 150, 20);

        lblInTime.setFont(new Font("Tahoma", Font.BOLD, 15));

        lblInTime.setForeground(Color.WHITE);

        panel.add(lblInTime);

        inTime = new JLabel();

        inTime.setBounds(220, 200, 350, 20);

        inTime.setForeground(Color.WHITE);

        inTime.setFont(new Font("Tahoma", Font.BOLD, 15));

        panel.add(inTime);

        // OUT TIME

        JLabel lblOutTime = new JLabel("Out Time");

        lblOutTime.setBounds(40, 255, 150, 20);

        lblOutTime.setFont(new Font("Tahoma", Font.BOLD, 15));

        lblOutTime.setForeground(Color.WHITE);

        panel.add(lblOutTime);

        Date date = new Date();

        outTime = new JLabel("" + date);

        outTime.setBounds(220, 255, 400, 20);

        outTime.setForeground(Color.WHITE);

        outTime.setFont(new Font("Tahoma", Font.BOLD, 15));

        panel.add(outTime);

        // CHECK BUTTON

        JButton check = new JButton("Check");

        check.setBounds(80, 320, 130, 35);

        check.setBackground(skyBlue);

        check.setForeground(Color.BLACK);

        check.setFont(new Font("Tahoma", Font.BOLD, 15));

        check.setFocusPainted(false);

        panel.add(check);

        check.addActionListener(e -> {

            try {

                conn c = new conn();

                ResultSet resultSet =
                        c.statement.executeQuery(
                                "select * from patient_info where number = '"
                                        + choice.getSelectedItem() + "'"
                        );

                while (resultSet.next()) {

                    rNO.setText(
                            resultSet.getString("room_number")
                    );

                    inTime.setText(
                            resultSet.getString("time")
                    );
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // DISCHARGE BUTTON

        JButton discharge = new JButton("Discharge");

        discharge.setBounds(300, 320, 130, 35);

        discharge.setBackground(skyBlue);

        discharge.setForeground(Color.BLACK);

        discharge.setFont(new Font("Tahoma", Font.BOLD, 15));

        discharge.setFocusPainted(false);

        panel.add(discharge);

        discharge.addActionListener(e -> {

            try {

                conn c = new conn();

                c.statement.executeUpdate(
                        "delete from patient_info where number = '"
                                + choice.getSelectedItem() + "'"
                );

                c.statement.executeUpdate(
                        "update room set availability = 'Available' where room_number = '"
                                + rNO.getText() + "'"
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Patient Discharged Successfully"
                );

                setVisible(false);

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // BACK BUTTON

        JButton back = new JButton("Back");

        back.setBounds(520, 320, 130, 35);

        back.setBackground(skyBlue);

        back.setForeground(Color.BLACK);

        back.setFont(new Font("Tahoma", Font.BOLD, 15));

        back.setFocusPainted(false);

        panel.add(back);

        back.addActionListener(e -> setVisible(false));

        setUndecorated(true);

        setVisible(true);
    }

    public static void main(String[] args) {

        new PatientDischarge();
    }
}
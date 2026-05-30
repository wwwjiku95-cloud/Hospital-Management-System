package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class NewPatient extends JFrame implements ActionListener {

    JComboBox<String> c1;
    JTextField textNumber, textName, textDisease, textDeposit;
    JRadioButton r1, r2;
    Choice c1Choice;
    JLabel date1;
    JButton b1, b2;

    NewPatient() {

        Color darkBlue = new Color(16, 71, 161);
        Color skyBlue = new Color(90, 170, 230);
        Color lightBlue = new Color(120, 190, 245);

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(darkBlue);
        panel.setLayout(null);
        add(panel);

        // IMAGE

        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/patient.png")
        );

        Image image = imageIcon.getImage().getScaledInstance(
                200,
                200,
                Image.SCALE_SMOOTH
        );

        JLabel label = new JLabel(new ImageIcon(image));

        label.setBounds(560, 150, 200, 200);

        panel.add(label);

        // HEADING

        JLabel labelName = new JLabel("NEW PATIENT FORM");

        labelName.setBounds(110, 20, 320, 40);

        labelName.setFont(new Font("Tahoma", Font.BOLD, 24));

        labelName.setForeground(Color.WHITE);

        panel.add(labelName);

        // ID

        JLabel labelId = new JLabel("ID");

        labelId.setBounds(35, 85, 200, 20);

        labelId.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelId.setForeground(Color.WHITE);

        panel.add(labelId);

        c1 = new JComboBox<>(new String[]{

                "Passport",
                "Voter ID",
                "Driving License"
        });

        c1.setBounds(270, 85, 170, 28);

        c1.setBackground(Color.WHITE);
        c1.setForeground(Color.BLACK);

        c1.setFont(new Font("Tahoma", Font.BOLD, 14));


        panel.add(c1);

        // NUMBER

        JLabel labelNumber = new JLabel("Number");

        labelNumber.setBounds(35, 130, 200, 20);

        labelNumber.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelNumber.setForeground(Color.WHITE);

        panel.add(labelNumber);

        textNumber = new JTextField();

        textNumber.setBounds(270, 130, 170, 28);

        textNumber.setBackground(Color.WHITE);

        textNumber.setForeground(Color.BLACK);

        textNumber.setCaretColor(Color.WHITE);

        textNumber.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(textNumber);

        // NAME

        JLabel labelName1 = new JLabel("Name");

        labelName1.setBounds(35, 175, 200, 20);

        labelName1.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelName1.setForeground(Color.WHITE);

        panel.add(labelName1);

        textName = new JTextField();

        textName.setBounds(270, 175, 170, 28);

        textName.setBackground(Color.WHITE);

        textName.setForeground(Color.BLACK);

        textName.setCaretColor(Color.WHITE);

        textName.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(textName);

        // GENDER

        JLabel labelGender = new JLabel("Gender");

        labelGender.setBounds(35, 220, 200, 20);

        labelGender.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelGender.setForeground(Color.WHITE);

        panel.add(labelGender);

        r1 = new JRadioButton("Male");

        r1.setFont(new Font("Tahoma", Font.BOLD, 14));

        r1.setForeground(Color.WHITE);

        r1.setBackground(darkBlue);

        r1.setBounds(270, 220, 80, 20);

        panel.add(r1);

        r2 = new JRadioButton("Female");

        r2.setFont(new Font("Tahoma", Font.BOLD, 14));

        r2.setForeground(Color.WHITE);

        r2.setBackground(darkBlue);

        r2.setBounds(360, 220, 100, 20);

        panel.add(r2);

        ButtonGroup bg = new ButtonGroup();

        bg.add(r1);

        bg.add(r2);

        // DISEASE

        JLabel labelDisease = new JLabel("Disease");

        labelDisease.setBounds(35, 265, 200, 20);

        labelDisease.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelDisease.setForeground(Color.WHITE);

        panel.add(labelDisease);

        textDisease = new JTextField();

        textDisease.setBounds(270, 265, 170, 28);

        textDisease.setBackground(Color.WHITE);

        textDisease.setForeground(Color.BLACK);

        textDisease.setCaretColor(Color.WHITE);

        textDisease.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(textDisease);

        // ROOM

        JLabel labelRoom = new JLabel("Room");

        labelRoom.setBounds(35, 310, 200, 20);

        labelRoom.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelRoom.setForeground(Color.WHITE);

        panel.add(labelRoom);

        c1Choice = new Choice();

        c1Choice.setBackground(Color.WHITE);

        c1Choice.setForeground(Color.BLACK);

        try {

            conn c = new conn();

            ResultSet resultSet = c.statement.executeQuery(
                    "select * from room where availability = 'Available'"
            );

            while (resultSet.next()) {

                c1Choice.add(
                        resultSet.getString("room_number")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        c1Choice.setBounds(270, 310, 170, 28);

        panel.add(c1Choice);

        // TIME

        JLabel labelDate = new JLabel("Time");

        labelDate.setBounds(35, 355, 200, 20);

        labelDate.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelDate.setForeground(Color.WHITE);

        panel.add(labelDate);

        Date date = new Date();

        date1 = new JLabel("" + date);

        date1.setBounds(270, 355, 250, 20);

        date1.setForeground(Color.WHITE);

        date1.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(date1);

        // DEPOSIT

        JLabel labelDeposit = new JLabel("Deposit");

        labelDeposit.setBounds(35, 400, 200, 20);

        labelDeposit.setFont(new Font("Tahoma", Font.BOLD, 15));

        labelDeposit.setForeground(Color.WHITE);

        panel.add(labelDeposit);

        textDeposit = new JTextField();

        textDeposit.setBounds(270, 400, 170, 28);

        textDeposit.setBackground(Color.WHITE);

        textDeposit.setForeground(Color.BLACK);

        textDeposit.setCaretColor(Color.WHITE);

        textDeposit.setFont(new Font("Tahoma", Font.BOLD, 14));

        panel.add(textDeposit);

        // ADD BUTTON

        b1 = new JButton("Add");

        b1.setBounds(110, 470, 130, 35);

        b1.setForeground(Color.WHITE);

        b1.setBackground(skyBlue);

        b1.setFont(new Font("Tahoma", Font.BOLD, 15));

        b1.setFocusPainted(false);

        b1.addActionListener(this);

        panel.add(b1);

        // BACK BUTTON

        b2 = new JButton("Back");

        b2.setBounds(280, 470, 130, 35);

        b2.setForeground(Color.WHITE);

        b2.setBackground(skyBlue);

        b2.setFont(new Font("Tahoma", Font.BOLD, 15));

        b2.setFocusPainted(false);

        b2.addActionListener(this);

        panel.add(b2);

        // FRAME

        setSize(850, 550);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(darkBlue);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {

            String radioBtn = null;

            if (r1.isSelected()) {

                radioBtn = "Male";

            } else if (r2.isSelected()) {

                radioBtn = "Female";
            }

            String s1 = (String) c1.getSelectedItem();

            String s2 = textNumber.getText();

            String s3 = textName.getText();

            String s4 = radioBtn;

            String s5 = textDisease.getText();

            String s6 = c1Choice.getSelectedItem();

            String s7 = date1.getText();

            String s8 = textDeposit.getText();

            try {

                conn c = new conn();

                String q =
                        "insert into patient_info values('" +
                                s1 + "', '" +
                                s2 + "', '" +
                                s3 + "', '" +
                                s4 + "', '" +
                                s5 + "', '" +
                                s6 + "', '" +
                                s7 + "', '" +
                                s8 + "')";

                String q1 =
                        "update room set availability = 'Occupied' where room_number = '" +
                                s6 + "'";

                c.statement.executeUpdate(q);

                c.statement.executeUpdate(q1);

                JOptionPane.showMessageDialog(
                        null,
                        "Added Successfully"
                );

                setVisible(false);

            } catch (Exception ex) {

                ex.printStackTrace();
            }

        } else {

            setVisible(false);
        }
    }

    public static void main(String[] args) {

        new NewPatient();
    }
}
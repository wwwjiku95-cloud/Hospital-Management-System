package hospital.management.system;

import javax.swing.*;
import java.awt.*;

public class Reception extends JFrame {

    Reception() {

        setTitle("Hospital Management System");

        setSize(1280, 680);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        // COLORS

        Color sidebarColor = new Color(16, 71, 161);

        Color topColor = new Color(16, 71, 161);

        Color mainColor = new Color(189, 223, 247);

        // SIDEBAR

        JPanel sidePanel = new JPanel();

        sidePanel.setLayout(null);

        sidePanel.setBounds(0, 0, 190, 720);

        sidePanel.setBackground(sidebarColor);

        add(sidePanel);

        // TOP PANEL

        JPanel topPanel = new JPanel();

        topPanel.setLayout(null);

        topPanel.setBounds(190, 0, 1090, 60);

        topPanel.setBackground(topColor);

        add(topPanel);

        // MAIN PANEL

        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(null);

        mainPanel.setBounds(205, 75, 1050, 555);

        mainPanel.setBackground(mainColor);

        add(mainPanel);

        // LOGO

        ImageIcon logoIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/logo.png")
        );

        Image logoImage = logoIcon.getImage().getScaledInstance(
                180,
                62,
                Image.SCALE_SMOOTH
        );

        JLabel logo = new JLabel(new ImageIcon(logoImage));

        logo.setBounds(10, 8, 160, 52);

        sidePanel.add(logo);

        // TITLE

        JLabel title = new JLabel(
                "Care with Compassion  •  Serve with Dedication"
        );

        title.setBounds(260, 8, 750, 40);

        title.setFont(
                new Font("Segoe UI Light", Font.PLAIN, 22)
        );

        title.setForeground(new Color(245, 245, 245));

        topPanel.add(title);

        // WATERMARK

        ImageIcon watermarkIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/watermark.png")
        );

        Image watermarkImage = watermarkIcon.getImage().getScaledInstance(
                500,
                300,
                Image.SCALE_SMOOTH
        );

        JLabel watermark = new JLabel(new ImageIcon(watermarkImage));

        watermark.setBounds(275, 140, 500, 300);

        mainPanel.add(watermark);

        // BUTTON FONT

        Font btnFont = new Font("Tahoma", Font.PLAIN, 12);

        // BUTTON SETTINGS

        int btnWidth = 165;

        int btnHeight = 34;

        int startX = 12;

        int startY = 100;

        int gap = 46;

        // BUTTON 1

        JButton b1 = new JButton("Add New Patient");

        b1.setBounds(startX, startY, btnWidth, btnHeight);

        styleButton(
                b1,
                btnFont,
                sidebarColor,
                "icon/add.png"
        );

        b1.addActionListener(e -> new NewPatient());

        sidePanel.add(b1);

        // UPDATE PATIENT BUTTON

        JButton updateBtn = new JButton("Update Patient");

        updateBtn.setBounds(
                startX,
                startY + gap,
                btnWidth,
                btnHeight
        );

        styleButton(
                updateBtn,
                btnFont,
                sidebarColor,
                "icon/update.png"
        );

        updateBtn.addActionListener(
                e -> new Update_Patient_Details()
        );

        sidePanel.add(updateBtn);

        // BUTTON 2

        JButton b2 = new JButton("Employee Info");

        b2.setBounds(
                startX,
                startY + gap * 2,
                btnWidth,
                btnHeight
        );

        styleButton(
                b2,
                btnFont,
                sidebarColor,
                "icon/employee.png"
        );

        b2.addActionListener(e -> new Employee_Info());

        sidePanel.add(b2);

        // BUTTON 3

        JButton b3 = new JButton("Room Info");

        b3.setBounds(
                startX,
                startY + gap * 3,
                btnWidth,
                btnHeight
        );

        styleButton(
                b3,
                btnFont,
                sidebarColor,
                "icon/room.png"
        );

        b3.addActionListener(e -> new Room());

        sidePanel.add(b3);

        // BUTTON 4

        JButton b4 = new JButton("Hospital Ambulance");

        b4.setBounds(
                startX,
                startY + gap * 4,
                btnWidth,
                btnHeight
        );

        styleButton(
                b4,
                btnFont,
                sidebarColor,
                "icon/ambulance.png"
        );

        b4.addActionListener(e -> new Ambulance());

        sidePanel.add(b4);

        // BUTTON 5

        JButton b5 = new JButton("Department");

        b5.setBounds(
                startX,
                startY + gap * 5,
                btnWidth,
                btnHeight
        );

        styleButton(
                b5,
                btnFont,
                sidebarColor,
                "icon/department.png"
        );

        b5.addActionListener(e -> new Department());

        sidePanel.add(b5);

        // BUTTON 6

        JButton b6 = new JButton("Patient Discharge");

        b6.setBounds(
                startX,
                startY + gap * 6,
                btnWidth,
                btnHeight
        );

        styleButton(
                b6,
                btnFont,
                sidebarColor,
                "icon/discharge.png"
        );

        b6.addActionListener(e -> new PatientDischarge());

        sidePanel.add(b6);

        // BUTTON 7

        JButton b7 = new JButton("Patient Details");

        b7.setBounds(
                startX,
                startY + gap * 7,
                btnWidth,
                btnHeight
        );

        styleButton(
                b7,
                btnFont,
                sidebarColor,
                "icon/Details.png"
        );

        b7.addActionListener(e -> new AllPatientInfo());

        sidePanel.add(b7);

        // BUTTON 8

        JButton b8 = new JButton("Search Room");

        b8.setBounds(
                startX,
                startY + gap * 8,
                btnWidth,
                btnHeight
        );

        styleButton(
                b8,
                btnFont,
                sidebarColor,
                "icon/search.png"
        );

        b8.addActionListener(e -> new SearchRoom());

        sidePanel.add(b8);


        JLabel clockLabel = new JLabel();

        clockLabel.setBounds(20, 585, 160, 25);

        clockLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        clockLabel.setForeground(Color.WHITE);

        sidePanel.add(clockLabel);

// DATE LABEL

        JLabel dateLabel = new JLabel();

        dateLabel.setBounds(20, 607, 160, 20);

        dateLabel.setFont(
                new Font("Segoe UI Light", Font.PLAIN, 11)
        );

        dateLabel.setForeground(
                new Color(220, 230, 245)
        );

        sidePanel.add(dateLabel);

// LIVE CLOCK

        javax.swing.Timer timer =
                new javax.swing.Timer(
                        1000,
                        e -> {

                            java.util.Date now =
                                    new java.util.Date();

                            java.text.SimpleDateFormat timeFormat =
                                    new java.text.SimpleDateFormat(
                                            "hh:mm:ss a"
                                    );

                            java.text.SimpleDateFormat dateFormat =
                                    new java.text.SimpleDateFormat(
                                            "dd MMM yyyy"
                                    );

                            clockLabel.setText(
                                    timeFormat.format(now)
                            );

                            dateLabel.setText(
                                    dateFormat.format(now)
                            );
                        }
                );

        timer.start();

        // LOGOUT BUTTON

        JButton b9 = new JButton("Logout");

        b9.setBounds(900, 12, 130, 34);

        b9.setFont(new Font("Tahoma", Font.PLAIN, 16));

        b9.setForeground(Color.WHITE);

        b9.setBackground(topColor);

        b9.setFocusPainted(false);

        b9.setBorder(
                BorderFactory.createLineBorder(Color.WHITE)
        );

        ImageIcon logoutIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/logout.png")
        );

        Image logoutImg = logoutIcon.getImage().getScaledInstance(
                18,
                18,
                Image.SCALE_SMOOTH
        );

        b9.setIcon(new ImageIcon(logoutImg));

        b9.addActionListener(e -> {

            setVisible(false);

            new Login();

        });

        topPanel.add(b9);

        setVisible(true);
    }

    // BUTTON STYLE METHOD

    public void styleButton(
            JButton button,
            Font font,
            Color bgColor,
            String iconPath
    ) {

        button.setFont(font);

        button.setForeground(Color.WHITE);

        button.setBackground(bgColor);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setIconTextGap(12);

        ImageIcon icon = new ImageIcon(
                ClassLoader.getSystemResource(iconPath)
        );

        Image img = icon.getImage().getScaledInstance(
                20,
                20,
                Image.SCALE_SMOOTH
        );

        button.setIcon(new ImageIcon(img));
    }

    public static void main(String[] args) {

        new Reception();
    }
}
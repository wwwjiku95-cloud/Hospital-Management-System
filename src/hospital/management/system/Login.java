package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField textField;
    JPasswordField jPasswordField;
    JButton b1, b2;

    Login() {

        // Username

        JLabel namelable = new JLabel("Username");
        namelable.setBounds(40, 20, 100, 30);
        namelable.setFont(new Font("Tahoma", Font.BOLD, 16));
        namelable.setForeground(Color.WHITE);
        add(namelable);

        // Password

        JLabel password = new JLabel("Password");
        password.setBounds(40, 70, 100, 30);
        password.setFont(new Font("Tahoma", Font.BOLD, 16));
        password.setForeground(Color.WHITE);
        add(password);

        // Username Field

        textField = new JTextField();
        textField.setBounds(150, 20, 150, 30);
        textField.setFont(new Font("Tahoma", Font.BOLD, 15));
        textField.setBackground(Color.WHITE);
        add(textField);

        // Password Field

        jPasswordField = new JPasswordField();
        jPasswordField.setBounds(150, 70, 150, 30);
        jPasswordField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        jPasswordField.setBackground(Color.WHITE);
        add(jPasswordField);

        // Enter -> Password Field

        textField.addActionListener(e -> {

            jPasswordField.requestFocus();

        });

        // Enter -> Login

        jPasswordField.addActionListener(e -> {

            b1.doClick();

        });

        // Image

        ImageIcon imageIcon = new ImageIcon(
                ClassLoader.getSystemResource("icon/login.png")
        );

        Image i1 = imageIcon.getImage().getScaledInstance(
                500,
                500,
                Image.SCALE_DEFAULT
        );

        ImageIcon imageIcon1 = new ImageIcon(i1);

        JLabel label = new JLabel(imageIcon1);
        label.setBounds(320, -30, 400, 300);

        add(label);

        // Login Button

        b1 = new JButton("Login");
        b1.setBounds(40, 140, 120, 30);
        b1.setFont(new Font("Tahoma", Font.BOLD, 15));
        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLACK);
        b1.addActionListener(this);
        add(b1);

        // Cancel Button

        b2 = new JButton("Cancel");
        b2.setBounds(180, 140, 120, 30);
        b2.setFont(new Font("Tahoma", Font.BOLD, 15));
        b2.setBackground(Color.WHITE);
        b2.setForeground(Color.BLACK);
        b2.addActionListener(this);
        add(b2);

        // Frame

        getContentPane().setBackground(new Color(16, 71, 161));

        setSize(750, 300);

        setLocationRelativeTo(null);

        setLayout(null);

        setVisible(true);
    }

    public static void main(String[] args) {

        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {

            try {

                conn c = new conn();

                String user = textField.getText();

                String pass = jPasswordField.getText();

                String q =
                        "select * from login where ID ='"
                                + user +
                                "' and PW = '" +
                                pass + "'";

                ResultSet resultSet =
                        c.statement.executeQuery(q);

                if (resultSet.next()) {

                    new Reception();

                    setVisible(false);

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Username or Password"
                    );
                }

            } catch (Exception E) {

                E.printStackTrace();
            }

        } else {

            System.exit(0);
        }
    }
}
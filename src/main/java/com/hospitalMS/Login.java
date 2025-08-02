package com.hospitalMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField usernameText;
    JPasswordField passwordText;
    JButton b1, b2;

    Login() {
        JLabel username = new JLabel("Username");
        username.setBounds(40, 20, 200, 30);
        username.setFont(new Font("Calibri", Font.BOLD, 20));
        username.setForeground(Color.black);
        add(username);

        JLabel password = new JLabel("Password");
        password.setBounds(40,80, 200, 30);
        password.setFont(new Font("Calibri", Font.BOLD, 20));
        password.setForeground(Color.black);
        add(password);

        usernameText = new JTextField();
        usernameText.setBounds(150,20, 150, 30);
        usernameText.setFont(new Font("Calibri", Font.PLAIN, 15));
        usernameText.setBackground(new Color(255, 255, 255));
        add(usernameText);

        passwordText = new JPasswordField();
        passwordText.setBounds(150, 80, 150, 30);
        passwordText.setFont(new Font("Calibri", Font.PLAIN, 15));
        passwordText.setBackground(new Color(255, 255, 255));
        add(passwordText);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
        Image image = imageIcon.getImage().getScaledInstance(400, 400, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel imageLabel = new JLabel(imageIcon1);
        imageLabel.setBounds(320, -30, 400, 300);
        add(imageLabel);

        b1 = new JButton("Login");
        b1.setBounds(40, 140, 120, 30);
        b1.setFont(new Font("serif", Font.BOLD, 15));
        b1.setBackground(Color.black);
        b1.setForeground(Color.white);

        b1.setOpaque(true);
        b1.setContentAreaFilled(true);
        b1.setBorderPainted(false);
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("Cancel");
        b2.setBounds(180, 140, 120, 30);
        b2.setFont(new Font("serif", Font.BOLD, 15));
        b2.setBackground(Color.black);
        b2.setForeground(Color.white);

        b2.setOpaque(true);
        b2.setContentAreaFilled(true);
        b2.setBorderPainted(false);

        b2.addActionListener(this);
        add(b2);

        getContentPane().setBackground(new Color(109, 164, 170));
        setSize(750, 300);
        setLocation(400,270);

        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == b1){
            try{
                DBConnection con = new DBConnection();
                String user = usernameText.getText();
                String pass = passwordText.getText();

                String q = "select * from login where ID= '"+user+"' and PW='"+pass+"'";
                ResultSet resultSet = con.statement.executeQuery(q);

                if(resultSet.next()){
                    new Reception();
                    setVisible(false);
                }else{
                    JOptionPane.showMessageDialog(null, "Credentials don't match");
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        else {
            System.exit(10);
        }
    }

    public static void main(String[] args) {
        new Login();
    }


}

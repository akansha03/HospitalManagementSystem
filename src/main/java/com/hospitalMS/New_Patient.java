package com.hospitalMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class New_Patient extends JFrame implements ActionListener {

    JComboBox comboBox;

    JTextField textNumber, textName, textDisease, textDeposit;

    JRadioButton r1, r2;

    JLabel checkinDate;

    JComboBox<String> c1;

    JButton b1, b2;

    public New_Patient() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/patient.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        JLabel patient_form = new JLabel("New Patient Form");
        patient_form.setBounds(118,11,260, 53);
        patient_form.setFont(new Font("Calibri", Font.BOLD, 20));
        panel.add(patient_form);

        JLabel patient_ID = new JLabel("ID");
        patient_ID.setBounds(35,76,200, 14);
        patient_ID.setFont(new Font("Calibri", Font.BOLD, 14));
        patient_ID.setForeground(Color.white);
        panel.add(patient_ID);

        comboBox = new JComboBox(new String[] {"Aadhar Card", "Voter ID", "Driving License"});
        comboBox.setBounds(271, 73, 150, 20);
        comboBox.setBackground(Color.white);
        comboBox.setForeground(Color.black);
        comboBox.setFont(new Font("Calibri", Font.BOLD, 14));
        panel.add(comboBox);

        JLabel identification_Number = new JLabel("Identification Number");
        identification_Number.setBounds(35,111,200, 14);
        identification_Number.setFont(new Font("Calibri", Font.BOLD, 14));
        identification_Number.setForeground(Color.white);
        panel.add(identification_Number);

        textNumber = new JTextField();
        textNumber.setBounds(271, 111, 150, 20);
        panel.add(textNumber);

        JLabel patient_name = new JLabel("Patient Name");
        patient_name.setBounds(35,149,200, 14);
        patient_name.setFont(new Font("Calibri", Font.BOLD, 14));
        patient_name.setForeground(Color.white);
        panel.add(patient_name);

        textName = new JTextField();
        textName.setBounds(271, 149, 150, 20);
        panel.add(textName);

        JLabel patient_gender = new JLabel("Gender");
        patient_gender.setBounds(35,187,200, 14);
        patient_gender.setFont(new Font("Calibri", Font.BOLD, 14));
        patient_gender.setForeground(Color.white);
        panel.add(patient_gender);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Calibri", Font.BOLD, 14));
        r1.setForeground(Color.white);
        r1.setBackground(new Color(109,164,170));
        r1.setBounds(271, 191, 80, 15);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Calibri", Font.BOLD, 14));
        r2.setForeground(Color.white);
        r2.setBackground(new Color(109,164,170));
        r2.setBounds(351, 191, 100, 15);
        panel.add(r2);

        JLabel patient_disease = new JLabel("Disease");
        patient_disease.setBounds(35,225,200, 14);
        patient_disease.setFont(new Font("Calibri", Font.BOLD, 14));
        patient_disease.setForeground(Color.white);
        panel.add(patient_disease);

        textDisease = new JTextField();
        textDisease.setBounds(271, 225, 150, 20);
        panel.add(textDisease);

        JLabel room = new JLabel("Room");
        room.setBounds(35,263,200, 14);
        room.setFont(new Font("Calibri", Font.BOLD, 14));
        room.setForeground(Color.white);
        panel.add(room);

        c1 = new JComboBox<>();
        try{
            DBConnection dbConnection = new DBConnection();
            ResultSet resultSet = dbConnection.statement.executeQuery("select * from room where availability='Available'");
            while(resultSet.next()){
                c1.addItem(resultSet.getString("room_no"));
            }

        } catch (Exception e){
            e.printStackTrace();
        }

        c1.setBounds(271, 274, 150, 20);
        c1.setFont(new Font("Calibri", Font.BOLD, 14));
        c1.setForeground(Color.black);
        c1.setBackground(Color.white);
        panel.add(c1);

        JLabel checkInTime = new JLabel("Time");
        checkInTime.setBounds(35,301,250, 14);
        checkInTime.setFont(new Font("Calibri", Font.BOLD, 14));
        checkInTime.setForeground(Color.white);
        panel.add(checkInTime);

        Date date = new Date();
        checkinDate = new JLabel("" + date);
        checkinDate.setBounds(271, 301, 250, 14);
        checkinDate.setForeground(Color.white);
        checkinDate.setFont(new Font("Calibri", Font.BOLD, 14));
        panel.add(checkinDate);


        JLabel depositAmount = new JLabel("Deposit Amount");
        depositAmount.setBounds(35,339,200, 19);
        depositAmount.setFont(new Font("Calibri", Font.BOLD, 14));
        depositAmount.setForeground(Color.white);
        panel.add(depositAmount);

        textDeposit = new JTextField();
        textDeposit.setBounds(271, 339, 150, 20);
        panel.add(textDeposit);

        b1 = new JButton("ADD");
        b1.setBounds(100, 430, 120, 30);
        b1.setForeground(Color.white);
        b1.setBackground(Color.black);
        b1.addActionListener(this);
        panel.add(b1);

        b1.setOpaque(true);
        b1.setContentAreaFilled(true);
        b1.setBorderPainted(false);

        b2 = new JButton("Back");
        b2.setBounds(260, 430, 120, 30);
        b2.setForeground(Color.white);
        b2.setBackground(Color.black);
        b2.addActionListener(this);
        panel.add(b2);

        b2.setOpaque(true);
        b2.setContentAreaFilled(true);
        b2.setBorderPainted(false);

        setUndecorated(true);
        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1) {
            DBConnection conn = new DBConnection();
            String radioBtn = null;
            if(r1.isSelected()){
                radioBtn = "Male";
            } else if(r2.isSelected())
                radioBtn = "Female";

            String s1 = (String) comboBox.getSelectedItem();
            String s2 = textNumber.getText();
            String s3 = textName.getText();
            String s4 = radioBtn;

            String s5 = textDisease.getText();
            String s6 = c1.getItemAt(0);
            String s7 = checkinDate.getText();
            String s8 = textDeposit.getText();
            try{
                String q = "insert into patient_info values ('"+s1+"', '"+s2+"', '"+s3+"', '"+s4+"', '"+s6+"', '"+s7+"','"+s8+"', '"+s5+"')";
                String q2 = "update room set availability = 'Occupied' where room_no = " + s6;
                conn.statement.executeUpdate(q);
                conn.statement.executeUpdate(q2);

                JOptionPane.showMessageDialog(null, "Added Successfully");
                setVisible(false);
            } catch (Exception exception){
                exception.printStackTrace();
            }
        }
        else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new New_Patient();
    }
}

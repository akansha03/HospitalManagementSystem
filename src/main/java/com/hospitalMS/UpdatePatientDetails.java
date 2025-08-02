package com.hospitalMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdatePatientDetails extends JFrame {

    DBConnection connection;

    UpdatePatientDetails() {

        JPanel patientP = new JPanel();
        patientP.setBounds(5,5,940,490);
        patientP.setBackground(new Color(90, 156, 163));
        patientP.setLayout(null);
        add(patientP);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png"));
        Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);

        JLabel imageLabel = new JLabel(imageIcon1);
        imageLabel.setBounds(500, 60, 300, 300);
        patientP.add(imageLabel);

        JLabel updateP = new JLabel("Update Patient Details");
        updateP.setBounds(124,11,260,25);
        updateP.setFont(new Font("Tahoma", Font.BOLD, 20));
        updateP.setForeground(Color.WHITE);
        patientP.add(updateP);

        JLabel patientN = new JLabel("Name :");
        patientN.setBounds(25,88,90,25);
        patientN.setFont(new Font("Tahoma", Font.BOLD, 14));
        patientN.setForeground(Color.white);
        patientP.add(patientN);

        Choice patient = new Choice();
        patient.setBounds(248, 85, 200, 25);
        patientP.add(patient);

        // Extract data from the patient table
        try {
            connection = new DBConnection();
            ResultSet resultSet = connection.statement.executeQuery("select * from patient_info");
            while (resultSet.next()){
                patient.add(resultSet.getString("name"));
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        JLabel roomN = new JLabel("Room Number :");
        roomN.setBounds(25,129,200, 25);
        roomN.setFont(new Font("Tahoma", Font.BOLD, 14));
        roomN.setForeground(Color.white);
        patientP.add(roomN);

        JTextField enterRoom = new JTextField();
        enterRoom.setBounds(248, 129, 200, 25);
        patientP.add(enterRoom);

        JLabel inTime = new JLabel("In Time :");
        inTime.setBounds(25, 170, 200, 14);
        inTime.setFont(new Font("Tahoma", Font.BOLD, 14));
        inTime.setForeground(Color.white);
        patientP.add(inTime);

        JTextField time  = new JTextField();
        time.setBounds(248, 173, 200, 25);
        patientP.add(time);

        JLabel amountP = new JLabel(" Amount Paid (Rs) :");
        amountP.setBounds(25, 211, 200, 25);
        amountP.setFont(new Font("Tahoma", Font.BOLD, 14));
        amountP.setForeground(Color.WHITE);
        patientP.add(amountP);

        JTextField paidAmountTxt = new JTextField();
        paidAmountTxt.setBounds(248, 214, 200, 25);
        patientP.add(paidAmountTxt);

        JLabel amountPending = new JLabel("Pending Amount :");
        amountPending.setBounds(25, 252, 200, 25);
        amountPending.setFont(new Font("Tahoma", Font.BOLD, 14));
        amountPending.setForeground(Color.WHITE);
        patientP.add(amountPending);

        JTextField pendingAmountTxt = new JTextField();
        pendingAmountTxt.setBounds(248, 255, 200, 25);
        patientP.add(pendingAmountTxt);

        JButton check = new JButton("CHECK");
        check.setBounds(168, 378, 89, 23);
        check.setForeground(Color.BLACK);
        patientP.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String pName = patient.getSelectedItem();
                String q = "select * from patient_info where name = '"+pName+"'";
                try{
                    ResultSet resultSet = connection.statement.executeQuery(q);
                    while (resultSet.next()) {
                        enterRoom.setText(resultSet.getString("roomNumber"));
                        time.setText(resultSet.getString("checkInTime"));
                        paidAmountTxt.setText(resultSet.getString("deposit"));
                    }
                    ResultSet resultSet_1 = connection.statement.executeQuery("select * from room where room_no = '"+enterRoom.getText()+"'");
                    while (resultSet_1.next()) {
                        String price = resultSet_1.getString("price");
                        int amountPaid = Integer.parseInt(price) - Integer.parseInt(paidAmountTxt.getText());
                        pendingAmountTxt.setText(""+amountPaid);
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }

            }
        });

        JButton updateDetails = new JButton("UPDATE");
        updateDetails.setBounds(268, 378, 89, 23);
        updateDetails.setForeground(Color.BLACK);
        patientP.add(updateDetails);

        updateDetails.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{

                    connection = new DBConnection();
                    String q = patient.getSelectedItem();
                    String room = enterRoom.getText();
                    String timeD = time.getText();
                    String amount = paidAmountTxt.getText();

                    connection.statement.executeUpdate("update patient_info set roomNumber = '"+room+"', checkInTime = '"+timeD+"', deposit = '"+ amount+"' where name = '"+q+"'");
                    JOptionPane.showMessageDialog(null, "Updated Successfully");
                } catch (Exception e1){
                    throw new RuntimeException(e1);
                }
            }
        });

        JButton back = new JButton("BACK");
        back.setBounds(368, 378, 89,23);
        back.setForeground(Color.BLACK);
        patientP.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(950, 500);
        setLayout(null);
        setLocation(400, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new UpdatePatientDetails();
    }
}

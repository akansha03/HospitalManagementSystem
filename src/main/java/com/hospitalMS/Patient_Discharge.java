package com.hospitalMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Patient_Discharge extends JFrame {

    DBConnection connection;

    Patient_Discharge() {

        JPanel dischargeP = new JPanel();
        dischargeP.setBounds(5,5,590, 390);
        dischargeP.setBackground(new Color(90, 156, 163));
        dischargeP.setLayout(null);
        add(dischargeP);

        JLabel checkoutT = new JLabel("CHECK-OUT");
        checkoutT.setBounds(100, 20, 250, 25);
        checkoutT.setFont(new Font("Tahoma", Font.BOLD, 20));
        checkoutT.setForeground(Color.white);
        dischargeP.add(checkoutT);

        JLabel customerId = new JLabel("Customer ID");
        customerId.setBounds(30,80,150,20);
        customerId.setFont(new Font("Tahoma", Font.BOLD, 14));
        customerId.setForeground(Color.white);
        dischargeP.add(customerId);

        Choice c1 = new Choice();
        c1.setBounds(200, 80, 150, 25);
        dischargeP.add(c1);

        try{
            connection = new DBConnection();
            ResultSet resultSet = connection.statement.executeQuery("select * from patient_info");
            while(resultSet.next()){
                c1.add(resultSet.getString("number"));
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        JLabel roomNum = new JLabel("Room Number");
        roomNum.setBounds(30, 130, 150, 20);
        roomNum.setFont(new Font("Tahoma", Font.BOLD, 14));
        roomNum.setForeground(Color.WHITE);
        dischargeP.add(roomNum);

        JLabel roomNumTxt = new JLabel("");
        roomNumTxt.setBounds(200, 130, 150, 20);
        roomNumTxt.setFont(new Font("Tahoma", Font.BOLD, 14));
        roomNumTxt.setForeground(Color.white);
        dischargeP.add(roomNumTxt);

        JLabel inTime = new JLabel("In Time");
        inTime.setBounds(30, 180, 150, 20);
        inTime.setFont(new Font("Tahoma", Font.BOLD, 14));
        inTime.setForeground(Color.white);
        dischargeP.add(inTime);

        JLabel inTimeTxt = new JLabel("");
        inTimeTxt.setBounds(200, 180, 250, 20);
        inTimeTxt.setFont(new Font("Tahoma", Font.BOLD, 14));
        inTimeTxt.setForeground(Color.white);
        dischargeP.add(inTimeTxt);

        JLabel outTime = new JLabel("Out Time");
        outTime.setBounds(30, 230, 150, 20);
        outTime.setFont(new Font("Tahoma", Font.BOLD, 14));
        outTime.setForeground(Color.WHITE);
        dischargeP.add(outTime);

        Date date = new Date();
        JLabel outTimeTxt = new JLabel(""+ date);
        outTimeTxt.setBounds(200, 230, 250, 20);
        outTimeTxt.setFont(new Font("Tahoma", Font.BOLD, 12));
        outTimeTxt.setForeground(Color.WHITE);
        dischargeP.add(outTimeTxt);

        JButton discharge = new JButton("Discharge");
        discharge.setBounds(30, 300, 120, 30);
        discharge.setForeground(Color.black);
        dischargeP.add(discharge);
        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    connection.statement.executeUpdate("delete from patient_info where number = '" + c1.getSelectedItem() + "'");
                    connection.statement.executeUpdate("update room set availability = 'Available' where room_no = '"+roomNumTxt.getText()+"'");
                    JOptionPane.showMessageDialog(null, "Patient Discharged");
                    setVisible(false);
                }
                catch (Exception e1){
                    e1.printStackTrace();
                }
            }
        });

        JButton check = new JButton("Check");
        check.setBounds(150, 300, 120, 30);
        check.setForeground(Color.black);
        dischargeP.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ResultSet resultSet = connection.statement.executeQuery("select * from patient_info where number = '" + c1.getSelectedItem() + "'");
                    while(resultSet.next()) {
                        roomNumTxt.setText(resultSet.getString("roomNumber"));
                        inTimeTxt.setText(resultSet.getString("checkInTime"));
                    }
                }
                catch (Exception exception){
                    exception.printStackTrace();
                }
            }
        });

        JButton back = new JButton("Back");
        back.setBounds(270, 300, 120, 30);
        back.setForeground(Color.black);
        dischargeP.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(800, 400);
        setVisible(true);
        setLayout(null);
        setLocation(400, 250);
    }

    public static void main(String[] args) {
        new Patient_Discharge();

    }
}

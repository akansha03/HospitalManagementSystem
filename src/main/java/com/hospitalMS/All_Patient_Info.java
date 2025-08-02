package com.hospitalMS;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class All_Patient_Info extends JFrame {


    All_Patient_Info(){

        JPanel patientP = new JPanel();
        patientP.setBounds(5,5,912, 590);
        patientP.setBackground(new Color(90,156,163));
        patientP.setLayout(null);
        add(patientP);

        JTable jTable = new JTable();
        jTable.setBounds(10,40, 900, 450);
        jTable.setBackground(new Color(90, 156, 163));
        jTable.setFont(new Font("Calibri", Font.PLAIN, 14));
        patientP.add(jTable);

        try {
            DBConnection connection = new DBConnection();
            String query = "select * from patient_info";
            ResultSet resultSet = connection.statement.executeQuery(query);
            jTable.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e){
            e.printStackTrace();
        }

        JLabel identity = new JLabel("Identity");
        identity.setBounds(10, 11, 100, 30);
        identity.setForeground(Color.white);
        patientP.add(identity);

        JLabel patientID = new JLabel("ID");
        patientID.setBounds(125, 11, 100, 30);
        patientID.setForeground(Color.white);
        patientP.add(patientID);

        JLabel patientName = new JLabel("Name");
        patientName.setBounds(235, 11, 100, 30);
        patientName.setForeground(Color.white);
        patientP.add(patientName);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(350, 11, 100, 30);
        gender.setForeground(Color.white);
        patientP.add(gender);

        JLabel roomNo = new JLabel("Room");
        roomNo.setBounds(460, 11, 100, 30);
        roomNo.setForeground(Color.white);
        patientP.add(roomNo);

        JLabel checkInDate = new JLabel("CheckIn");
        checkInDate.setBounds(575, 11, 100, 30);
        checkInDate.setForeground(Color.white);
        patientP.add(checkInDate);

        JLabel depositAm = new JLabel("Deposit");
        depositAm.setBounds(680, 11, 100, 30);
        depositAm.setForeground(Color.white);
        patientP.add(depositAm);

        JLabel patientDisease = new JLabel("Disease");
        patientDisease.setBounds(800, 11, 100, 30);
        patientDisease.setForeground(Color.white);
        patientP.add(patientDisease);

        JButton backB = new JButton("BACK");
        backB.setBounds(450, 510, 120, 30);
        backB.setForeground(Color.BLACK);
        patientP.add(backB);
        backB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(920, 600);
        setLayout(null);
        setLocation(300, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new All_Patient_Info();
    }

}

package com.hospitalMS;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame{

    Department(){

        JPanel departmentP = new JPanel();
        departmentP.setBounds(5,5,690, 490);
        departmentP.setBackground(new Color(90, 156, 163));
        departmentP.setLayout(null);
        add(departmentP);

        JTable jTable = new JTable();
        jTable.setBounds(0,40,700, 350);
        jTable.setBackground(new Color(90, 156, 163));
        jTable.setFont(new Font("Calibri", Font.BOLD, 14));
        departmentP.add(jTable);
        try{
            DBConnection connection = new DBConnection();
            String query = "select * from department";
            ResultSet resultSet = connection.statement.executeQuery(query);

            jTable.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e){
            e.printStackTrace();
        }

        JLabel departmentN = new JLabel("Department");
        departmentN.setBounds(10, 11, 105, 20);
        departmentN.setFont(new Font("Calibri", Font.BOLD, 14));
        departmentP.add(departmentN);

        JLabel phoneN = new JLabel("Phone Number");
        phoneN.setBounds(350, 11, 120, 20);
        phoneN.setFont(new Font("Calibri", Font.BOLD, 14));
        departmentP.add(phoneN);

        JButton backB = new JButton("BACK");
        backB.setBounds(400, 410, 130, 30);
        backB.setForeground(Color.black);
        departmentP.add(backB);

        backB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(700, 500);
        setLayout(null);
        setLocation(350,250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Department();
    }
}

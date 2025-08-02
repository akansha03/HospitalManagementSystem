package com.hospitalMS;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employees extends JFrame {

    Employees() {

        JPanel employeeP = new JPanel();
        employeeP.setBounds(5,5,990,590);
        employeeP.setBackground(new Color(109, 164, 170));
        employeeP.setLayout(null);
        add(employeeP);

        JTable jTable = new JTable();
        jTable.setBounds(10, 34, 980, 450);
        jTable.setBackground(new Color(109,164, 170));
        jTable.setFont(new Font("Calibri", Font.PLAIN, 12));
        employeeP.add(jTable);

        try{
            DBConnection connection = new DBConnection();
            String query = "select * from employees";
            ResultSet resultSet = connection.statement.executeQuery(query);
            jTable.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e){
            e.printStackTrace();
        }

        JLabel drName = new JLabel("Name");
        drName.setBounds(10,11,105,20);
        drName.setFont(new Font("Calibri", Font.BOLD, 14));
        drName.setForeground(Color.WHITE);
        employeeP.add(drName);

        JLabel drAge = new JLabel("Age");
        drAge.setBounds(178,11,105,20);
        drAge.setFont(new Font("Calibri", Font.BOLD, 14));
        drAge.setForeground(Color.WHITE);
        employeeP.add(drAge);

        JLabel phoneNumber = new JLabel("Phone Number");
        phoneNumber.setBounds(335,11,125,20);
        phoneNumber.setFont(new Font("Calibri", Font.BOLD, 14));
        phoneNumber.setForeground(Color.WHITE);
        employeeP.add(phoneNumber);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(500,11,125,20);
        salary.setFont(new Font("Calibri", Font.BOLD, 14));
        salary.setForeground(Color.WHITE);
        employeeP.add(salary);

        JLabel email = new JLabel("Email ID");
        email.setBounds(660,11,125,20);
        email.setFont(new Font("Calibri", Font.BOLD, 14));
        email.setForeground(Color.WHITE);
        employeeP.add(email);

        JLabel identityNum = new JLabel("Aadhar Number");
        identityNum.setBounds(825,11,125,20);
        identityNum.setFont(new Font("Calibri", Font.BOLD, 14));
        identityNum.setForeground(Color.WHITE);
        employeeP.add(identityNum);

        JButton backB = new JButton("BACK");
        backB.setBounds(350, 500, 120, 30);
        backB.setForeground(Color.BLACK);
        backB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        employeeP.add(backB);
        setUndecorated(true);
        setSize(1000, 600);
        setLocation(350, 230);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Employees();
    }
}

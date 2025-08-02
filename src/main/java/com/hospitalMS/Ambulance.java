package com.hospitalMS;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame{

    Ambulance() {

        DBConnection connection = new DBConnection();

        JPanel ambulance = new JPanel();
        ambulance.setBounds(0,0,920, 600);
        ambulance.setBackground(new Color(90,156,163));
        ambulance.setLayout(null);
        add(ambulance);

        JLabel ambulanceTxt = new JLabel("Ambulance Details");
        ambulanceTxt.setBounds(350, 50, 250, 20);
        ambulanceTxt.setFont(new Font("Tahoma", Font.BOLD, 20));
        ambulanceTxt.setForeground(Color.WHITE);
        ambulance.add(ambulanceTxt);

        JTable jTable = new JTable();
        jTable.setBackground(new Color(90, 156, 163));
        jTable.setFont(new Font("Tahoma", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(jTable);
        scrollPane.setBounds(0,100,900,300);
        scrollPane.setBorder(null);
        ambulance.add(scrollPane);

        /* JLabel name = new JLabel("Name");
        name.setBounds(10,150, 120,20);
        name.setFont(new Font("Tahoma", Font.BOLD, 15));
        name.setForeground(Color.WHITE);
        ambulance.add(name);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(140,150, 120,20);
        gender.setFont(new Font("Tahoma", Font.BOLD, 15));
        gender.setForeground(Color.WHITE);
        ambulance.add(gender);

        JLabel carName = new JLabel("Car Name");
        carName.setBounds(280,150, 200,20);
        carName.setFont(new Font("Tahoma", Font.BOLD, 15));
        carName.setForeground(Color.WHITE);
        ambulance.add(carName);

        JLabel available = new JLabel("Availability");
        available.setBounds(420,150, 120,20);
        available.setFont(new Font("Tahoma", Font.BOLD, 15));
        available.setForeground(Color.WHITE);
        ambulance.add(available);

        JLabel location = new JLabel("Location");
        location.setBounds(560,150, 120,20);
        location.setFont(new Font("Tahoma", Font.BOLD, 15));
        location.setForeground(Color.WHITE);
        ambulance.add(location);*/

        try{
            String query = "select * from ambulance";
            ResultSet resultSet = connection.statement.executeQuery(query);
            jTable.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e){
            throw new RuntimeException(e);
        }

        JButton back = new JButton("BACK");
        back.setBounds(750, 510, 120, 30);
        back.setForeground(Color.BLACK);
        ambulance.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(920, 600);
        setLayout(null);
        setLocation(400,200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Ambulance();
    }
}

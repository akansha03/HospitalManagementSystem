package com.hospitalMS;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {

    JTable jTable;

    Room() {

        JPanel roomP = new JPanel();
        roomP.setBounds(5,5,890, 590);
        roomP.setBackground(new Color(90, 156, 163));
        roomP.setLayout(null);
        add(roomP);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);

        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel roomLabel = new JLabel(imageIcon1);
        roomLabel.setBounds(600,200, 200, 200);
        roomP.add(roomLabel);

        jTable = new JTable();
        jTable.setBounds(10,40, 500, 400);
        jTable.setBackground(new Color(90, 156, 163));
        roomP.add(jTable);

        try{

            DBConnection conn = new DBConnection();
            String query = "select * from room";
            ResultSet resultSet = conn.statement.executeQuery(query);
            jTable.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch(Exception e) {
            e.printStackTrace();
        }

        JLabel roomNo = new JLabel("Room No");
        roomNo.setBounds(12, 15, 80, 15);
        roomNo.setFont(new Font("Calibri", Font.BOLD, 14));
        roomP.add(roomNo);

        JLabel availabilityL = new JLabel("Availability");
        availabilityL.setBounds(140, 15, 100, 15);
        availabilityL.setFont(new Font("Calibri", Font.BOLD, 14));
        roomP.add(availabilityL);

        JLabel roomPrice = new JLabel("Price");
        roomPrice.setBounds(260, 15, 80, 15);
        roomPrice.setFont(new Font("Calibri", Font.BOLD, 14));
        roomP.add(roomPrice);

        JLabel roomType = new JLabel("Room Type");
        roomType.setBounds(390, 15, 100, 15);
        roomType.setFont(new Font("Calibri", Font.BOLD, 14));
        roomP.add(roomType);

        JButton backB = new JButton("Back");
        backB.setBounds(200, 500, 120, 30);
        backB.setForeground(Color.black);
        roomP.add(backB);

        backB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(900, 600);
        setLayout(null);
        setLocation(300, 230);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Room();
    }
}

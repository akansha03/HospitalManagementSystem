package com.hospitalMS;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame {

    Choice selectRoom;

    JTable jTable;

    SearchRoom() {
        DBConnection connection = new DBConnection();

        JPanel sRoomP = new JPanel();
        sRoomP.setBounds(5,5,690, 490);
        sRoomP.setBackground(new Color(90,156,163));
        sRoomP.setLayout(null);
        add(sRoomP);

        JLabel roomS = new JLabel("Search For Room");
        roomS.setBounds(250,11,186,31);
        roomS.setForeground(Color.white);
        roomS.setFont(new Font("Tahoma", Font.BOLD, 20));
        sRoomP.add(roomS);


        JLabel status = new JLabel("Status");
        status.setBounds(50,73, 120, 20);
        status.setForeground(Color.white);
        status.setFont(new Font("Tahoma", Font.BOLD, 14));
        sRoomP.add(status);

        selectRoom = new Choice();
        selectRoom.setBounds(170,73,120,20);
        selectRoom.add("Available");
        selectRoom.add("Occupied");
        sRoomP.add(selectRoom);

        jTable = new JTable();
        jTable.setBounds(0,187,700, 210);
        jTable.setBackground(new Color(90,156, 163));
        jTable.setForeground(Color.white);
        sRoomP.add(jTable);

        try{
            String query = "select * from room";
            ResultSet resultSet = connection.statement.executeQuery(query);
            jTable.setModel(DbUtils.resultSetToTableModel(resultSet));
        }
        catch (Exception e){
            e.printStackTrace();
        }

        JLabel roomNum = new JLabel("Room No");
        roomNum.setBounds(0,160, 120, 20);
        roomNum.setFont(new Font("Tahoma", Font.BOLD, 15));
        roomNum.setForeground(Color.white);
        sRoomP.add(roomNum);

        JLabel roomStatus = new JLabel("Status");
        roomStatus.setBounds(175, 160, 120, 20);
        roomStatus.setFont(new Font("Tahoma", Font.BOLD, 15));
        roomStatus.setForeground(Color.WHITE);
        sRoomP.add(roomStatus);

        JLabel roomPrice = new JLabel("Price");
        roomPrice.setBounds(350, 160, 120, 20);
        roomPrice.setFont(new Font("Tahoma", Font.BOLD, 15));
        roomPrice.setForeground(Color.WHITE);
        sRoomP.add(roomPrice);

        JLabel roomType = new JLabel("Room Type");
        roomType.setBounds(525, 160,120,20);
        roomType.setFont(new Font("Tahoma", Font.BOLD, 15));
        roomType.setForeground(Color.WHITE);
        sRoomP.add(roomType);

        JButton search = new JButton("SEARCH");
        search.setBounds(200,420, 120,20);
        search.setForeground(Color.BLACK);
        sRoomP.add(search);
        search.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "select * from room where availability = '"+selectRoom.getSelectedItem()+"'";
                try {
                    ResultSet resultSet = connection.statement.executeQuery(q);
                    jTable.setModel(DbUtils.resultSetToTableModel(resultSet));
                } catch (Exception ex){
                    throw new RuntimeException(ex);
                }
            }
        });

       JButton back = new JButton("BACK");
        back.setBounds(380,420, 120,20);
        back.setForeground(Color.BLACK);
        sRoomP.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(700, 500);
        setLayout(null);
        setLocation(450, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SearchRoom();
    }



}

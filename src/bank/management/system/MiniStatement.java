package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame{
    
    MiniStatement(String pinnumber){
        
        setLayout(null);
        
        setTitle("Mini Statement");
     
        getContentPane().setBackground(Color.WHITE);
        
        JLabel mini = new JLabel();
        mini.setFont(new Font("Courier New", Font.BOLD, 12));
        mini.setBounds(20,100,400,300);
        add(mini);
        
        JLabel bank = new JLabel("Indian Bank");
        bank.setFont(new Font("System", Font.BOLD, 16));
        bank.setBounds(150,20,100,20);
        add(bank);
         
        JLabel card = new JLabel();
        card.setFont(new Font("System", Font.BOLD, 14));
        card.setBounds(20,80,300,20);
        add(card);
        
        JLabel balance = new JLabel();
        balance.setFont(new Font("System", Font.BOLD, 14));
        balance.setBounds(20,400,300,20);
        add(balance);
        
        
        //login table me query maare
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = '"+pinnumber+"'");
            while(rs.next()){
                card.setText("Card Number: "+ rs.getString("cardnumber").substring(0, 4)+ "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
        //bank table me query maare
        try{
            int bal = 0;
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            while(rs.next()){
               mini.setText(mini.getText()+ "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
                                                     + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
                                                     + rs.getString("amount")+ "<br><br><html>"); 
                if(rs.getString("type").equals("Deposit")){
                           bal += Integer.parseInt(rs.getString("amount").replace(",", ""));
                       }else{
                           bal -= Integer.parseInt(rs.getString("amount").replace(",", ""));
                       }
            }
            balance.setText("Your Current account balance is Rs " + bal);
            
        }catch(Exception e){
            System.out.println(e);
        }
        
       
        
        setSize(400, 600);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        
    }
    
    public static void main(String args[]){
        new MiniStatement("");
    }
    
}

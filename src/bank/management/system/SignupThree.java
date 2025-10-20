package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener{
    
    JRadioButton savingAcc,fda,currentAcc,recDepAcc;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;
    String pinnumber;
    
    SignupThree(String formno){
        this.formno = formno;
        
       setLayout(null);
        
       JLabel l1 = new JLabel("Page 3: Account Details");
       l1.setFont(new Font("Raleway", Font.BOLD, 22));
       l1.setBounds(280,40,400,40);
       add(l1);
       
       JLabel accountType = new JLabel("Account Type");
       accountType.setFont(new Font("Raleway", Font.BOLD, 22));
       accountType.setBounds(100,140,200,30);
       add(accountType);
       
       savingAcc = new JRadioButton("Saving Account"); 
       savingAcc.setFont(new Font("Raleway", Font.BOLD,16));
       savingAcc.setBackground(Color.WHITE);
       savingAcc.setBounds(100,180,150,20);
       add(savingAcc);
       
       fda = new JRadioButton("Fixed Deposit Account"); 
       fda.setFont(new Font("Raleway", Font.BOLD,16));
       fda.setBackground(Color.WHITE);
       fda.setBounds(350,180,200,20);
       add(fda);
       
       currentAcc = new JRadioButton("Current Account"); 
       currentAcc.setFont(new Font("Raleway", Font.BOLD,16));
       currentAcc.setBackground(Color.WHITE);
       currentAcc.setBounds(100,220,150,20);
       add(currentAcc);
       
       recDepAcc = new JRadioButton("Recurring Deposit Account"); 
       recDepAcc.setFont(new Font("Raleway", Font.BOLD,16));
       recDepAcc.setBackground(Color.WHITE);
       recDepAcc.setBounds(350,220,250,20);
       add(recDepAcc);
       
       ButtonGroup groupaccount = new ButtonGroup();
       groupaccount.add(fda);
       groupaccount.add(savingAcc);
       groupaccount.add(currentAcc);
       groupaccount.add(recDepAcc);
       
       JLabel cardNum = new JLabel("Card Number");
       cardNum.setFont(new Font("Raleway", Font.BOLD, 22));
       cardNum.setBounds(100,300,200,30);
       add(cardNum);
       
       JLabel pinNum = new JLabel("XXXX-XXXX-XXXX-4184");
       pinNum.setFont(new Font("Raleway", Font.BOLD, 22));
       pinNum.setBounds(330,300,300,30);
       add(pinNum);
       
       JLabel cardDetails = new JLabel("Your 16 Digit Card Number");
       cardDetails.setFont(new Font("Raleway", Font.BOLD, 12));
       cardDetails.setBounds(100,330,300,30);
       add(cardDetails);
       
       JLabel pin = new JLabel("PIN:");
       pin.setFont(new Font("Raleway", Font.BOLD, 22));
       pin.setBounds(100,370,200,30);
       add(pin);
       
       JLabel pnumber = new JLabel("XXXX");
       pnumber.setFont(new Font("Raleway", Font.BOLD, 22));
       pnumber.setBounds(330,370,200,30);
       add(pnumber);
       
       JLabel pinDetails = new JLabel("Your 4 Digit PIN");
       pinDetails.setFont(new Font("Raleway", Font.BOLD, 12));
       pinDetails.setBounds(100,400,300,30);
       add(pinDetails);
       
       JLabel serviceReq = new JLabel("Services Required:");
       serviceReq.setFont(new Font("Raleway", Font.BOLD, 22));
       serviceReq.setBounds(100,450,250,30);
       add(serviceReq);
       
       c1 = new JCheckBox("ATM CARD");
       c1.setBackground(Color.WHITE);
       c1.setFont(new Font("Raleway", Font.BOLD, 16));
       c1.setBounds(100, 500, 200, 30);
       add(c1);
       
       c2 = new JCheckBox("Internet Banking");
       c2.setBackground(Color.WHITE);
       c2.setFont(new Font("Raleway", Font.BOLD, 16));
       c2.setBounds(350, 500, 200, 30);
       add(c2);
       
       c3 = new JCheckBox("Mobile Banking");
       c3.setBackground(Color.WHITE);
       c3.setFont(new Font("Raleway", Font.BOLD, 16));
       c3.setBounds(100, 550, 200, 30);
       add(c3);
       
       c4 = new JCheckBox("EMAIL & SMS Alerts");
       c4.setBackground(Color.WHITE);
       c4.setFont(new Font("Raleway", Font.BOLD, 16));
       c4.setBounds(350, 550, 200, 30);
       add(c4);
       
       c5 = new JCheckBox("Cheque Box");
       c5.setBackground(Color.WHITE);
       c5.setFont(new Font("Raleway", Font.BOLD, 16));
       c5.setBounds(100, 600, 200, 30);
       add(c5);
       
       c6 = new JCheckBox("E Statement");
       c6.setBackground(Color.WHITE);
       c6.setFont(new Font("Raleway", Font.BOLD, 16));
       c6.setBounds(350, 600, 200, 30);
       add(c6);
       
       c7 = new JCheckBox("Hereby declares that the above entered details are correctto the best of my knowledge ");
       c7.setBackground(Color.WHITE);
       c7.setFont(new Font("Raleway", Font.BOLD, 12));
       c7.setBounds(100, 680, 600, 30);
       add(c7);
       
       submit = new JButton("Submit");
       submit.setBackground(Color.BLACK);
       submit.setForeground(Color.WHITE);
       submit.setFont(new Font("Raleway", Font.BOLD,14));
       submit.setBounds(250,720, 100,30);
       submit.addActionListener(this);
       add(submit);
       
       cancel = new JButton("Cancel");
       cancel.setBackground(Color.BLACK);
       cancel.setForeground(Color.WHITE);
       cancel.setFont(new Font("Raleway", Font.BOLD,14));
       cancel.setBounds(420,720, 100,30);
       cancel.addActionListener(this);
       add(cancel);
       
       
              
        setSize(850,820);
        setLocation(350,0);
        setVisible(true);
       
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== submit){
            String accountType = null;
            if(savingAcc.isSelected()){
                accountType = "Saving Account";
            }else if(fda.isSelected()){
                accountType = "Fixed Deposit Account";
            }else if(currentAcc.isSelected()){
                accountType = "Current Account";
            }else if(recDepAcc.isSelected()){
                accountType = "Recurring Deposit Account";
            }
            
            Random random = new Random();
            String cardNum ="" + Math.abs((random.nextLong() % 90000000L)+ 5040936000000000L);
            
            String pinNum = "" + Math.abs((random.nextLong() % 9000L) + 1000L);
            
            String facility = "";
            if(c1.isSelected()){
                facility = facility + " ATM CARD";
            }else if(c2.isSelected()){
                facility = facility + " Internet Banking";
            }else if(c3.isSelected()){
                facility = facility + " Mobile Banking";
            }else if(c4.isSelected()){
                facility = facility + " EMAIL & SMS Alerts";
            }else if(c5.isSelected()){
                facility = facility + " Cheque Box";
            }else if(c6.isSelected()){
                facility = facility + " E Statement";
            }
            
            try{
                if(accountType == null){
                   JOptionPane.showMessageDialog(null, "Account Type is Required");
                }else {
                    Conn conn = new Conn();
                    String query1 = "insert into signupthree values('"+formno+"','"+accountType+"','"+cardNum+"','"+pinNum+"','"+facility+"')";
                    String query2 = "insert into login values('"+formno+"','"+cardNum+"','"+pinNum+"')";
                    conn.s.executeUpdate(query1);
                    conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null,"Card Number: "+ cardNum+"\n Pin:" + pinNum);
                    
                   // new Transactions(pinnumber).setVisible(true);
                   setVisible(false);
                   new Deposit(pinNum).setVisible(false);
                }
                
            }catch(Exception e){
                System.out.println(e);
                e.printStackTrace();
                
            }
            
            
        }else if(ae.getSource()==cancel){
            setVisible(false);
            new Login().setVisible(true);
        }
        
    }
    public static void main(String args[]){
        new SignupThree("");
    }
}

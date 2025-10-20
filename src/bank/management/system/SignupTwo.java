package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener{
    
  
    JTextField panTextField, aadharTextField;
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    JComboBox reli,cate,in,edu,ocu;
    String formno;
  
    
    SignupTwo(String formno){
        this.formno = formno;
        
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE2");
       
        JLabel additionalDetails = new JLabel("Page 1: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 33);
        add(additionalDetails);
        
        JLabel religion = new JLabel("Religion:");
        religion.setFont(new Font("Raleway", Font.BOLD, 20));
        religion.setBounds(100, 140, 100, 30);
        add(religion);
        
        String valReligion[] = {"Muslim","Hindu","Sikh","Christian","Buddhist","Other"};
        reli = new JComboBox(valReligion);
        reli.setBounds(300,140,400,30);
        reli.setBackground(Color.WHITE);
        add(reli);
        
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        category.setBounds(100, 190, 200, 30);
        add(category);
        
        String valCategory[] = {"General","OBC","SC","ST","NT","Other"};
        cate = new JComboBox(valCategory);
        cate.setBounds(300,190,400,30);
        cate.setBackground(Color.WHITE);
        add(cate);
        
        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Raleway", Font.BOLD, 20));
        income.setBounds(100, 240,200, 30);
        add(income);
        
        String valIncome[] = {"NULL","< 1,50,000","< 2,50,000","< 5,00,000","Up to 10,00,000"};
        in = new JComboBox(valIncome);
        in.setBounds(300,240,400,30);
        in.setBackground(Color.WHITE);
        add(in);
        
        JLabel education = new JLabel("Educational");
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        education.setBounds(100, 290,200, 30);
        add(education);
        
        
        JLabel qualification = new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(100, 315,200, 30);
        add(qualification);
        
        String educationalValues[] = {"Non Graduation","Graduate","Post Graduation","Doctrate","Others"};
        edu = new JComboBox(educationalValues);
        edu.setBounds(300,315,400,30);
        edu.setBackground(Color.WHITE);
        add(edu);
        
        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        occupation.setBounds(100, 390,200, 30);
        add(occupation);
        
        String occupationValues[] = {"Salaried","Self-Employed","Business","Student","Retired"};
        ocu = new JComboBox(occupationValues);
        ocu.setBounds(300,390,400,30);
        ocu.setBackground(Color.WHITE);
        add(ocu);
        
        JLabel panNumber = new JLabel("PAN Number:");
        panNumber.setFont(new Font("Raleway", Font.BOLD, 20));
        panNumber.setBounds(100, 440,200, 30);
        add(panNumber);
        
        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        panTextField.setBounds(300, 440 ,400,30);
        add(panTextField);
        
        JLabel aadhar = new JLabel("Aadhar Number:");
        aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        aadhar.setBounds(100, 490,200, 30);
        add(aadhar);
        
        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        aadharTextField.setBounds(300, 490 ,400,30);
        add(aadharTextField);
        
        JLabel seniorCitizen = new JLabel("Senior Citizen:");
        seniorCitizen.setFont(new Font("Raleway", Font.BOLD, 20));
        seniorCitizen.setBounds(100, 540,200, 30);
        add(seniorCitizen);
        
        syes = new JRadioButton("YES");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("NO");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        
        JLabel existingAccount = new JLabel("Existing Account:");
        existingAccount.setFont(new Font("Raleway", Font.BOLD, 20));
        existingAccount.setBounds(100, 590,200, 30);
        add(existingAccount);
        
        eyes = new JRadioButton("YES");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("NO");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
       
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620, 660, 80,30);
        next.addActionListener(this);
        add(next);
             
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850, 800);
        setLocation(350,10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
       
        String religion = (String) reli.getSelectedItem();
        String category = (String) cate.getSelectedItem();
        String income = (String) in.getSelectedItem();
        String education = (String) edu.getSelectedItem();
        String occupation =(String) ocu.getSelectedItem();
        String seniorCitizen = null;
        if(syes.isSelected()){
            seniorCitizen = "YES";
        }else if(sno.isSelected()){
            seniorCitizen = "NO";
        }
        
        String existingAccount = null;
        if(eyes.isSelected()){
            existingAccount = "YES";
        }else if(eno.isSelected()){
            existingAccount = "NO";
        }
        
        String panNumber  = panTextField.getText();
        String aadhar = aadharTextField.getText();
       
        // PUTTING THESE VALUES IN DB
   
        try{
            Conn c = new Conn();
            String query = "insert into signuptwo values('"+formno+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+panNumber+"','"+aadhar+"','"+seniorCitizen+"','"+existingAccount+"')";
            c.s.executeUpdate(query);
           
           //Signup3 Object
           setVisible(false);
           new SignupThree(formno).setVisible(true);
           
        }catch(Exception e){
            System.out.println(e);
        }
        
   
    }
    
    public static void main(String args[]){
        new SignupTwo("");
    }
}



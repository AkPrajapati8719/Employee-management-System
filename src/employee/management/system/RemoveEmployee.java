package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveEmployee extends JFrame implements ActionListener {

    JButton delete,back;

    Choice choiceEmpId;

    RemoveEmployee(){

        JLabel label = new JLabel("Employee ID:");
        label.setBounds(50, 50, 100, 30);
        label.setFont(new Font("Tahoma",Font.BOLD,20));
        add(label);

        choiceEmpId = new Choice();
        choiceEmpId.setBounds(200 , 50, 150, 30);
        add(choiceEmpId);

        try{
            conn c = new conn();
            String query = "select * from employee";
            ResultSet rs = c.statement.executeQuery(query);
            while(rs.next()){
                choiceEmpId.add(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }



        JLabel labelName = new JLabel("Name");
        labelName.setBounds(50 , 100, 150, 30);
        labelName.setFont(new Font("Tahoma",Font.BOLD,20));
        add(labelName);

        JLabel textName = new JLabel();
        textName.setBounds(200,100,150,30);
        add(textName);

//        phone number

        JLabel labelPhone = new JLabel("Phone");
        labelPhone.setBounds(50,150,150,30);
        labelPhone.setFont(new Font("Tahoma",Font.BOLD,20));
        add(labelPhone);

        JLabel textPhone = new JLabel();
        textPhone.setBounds(200,150,150,30);
        add(textPhone);
//        email

        JLabel labelEmail = new JLabel("Email");
        labelEmail.setBounds(50,200,150,30);
        labelEmail.setFont(new Font("Tahoma",Font.BOLD,20));
        add(labelEmail);

        JLabel textEmail = new JLabel();
        textEmail.setBounds(200,200,150,30);
        add(textEmail);


        try{
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from employee where empId ='"+choiceEmpId.getSelectedItem()+"' ")  ;
            while(rs.next()){
                textName.setText(rs.getString("name"));
                textPhone.setText(rs.getString("phone"));
                textEmail.setText(rs.getString("email"));
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        choiceEmpId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try{
                    conn c = new conn();
                     ResultSet rs = c.statement.executeQuery("select * from employee where empId ='"+choiceEmpId.getSelectedItem()+"' ")  ;
                      while(rs.next()){
                          textName.setText(rs.getString("name"));
                          textPhone.setText(rs.getString("phone"));
                          textEmail.setText(rs.getString("email"));                                                                     
                      }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });


        delete = new JButton("Delete");
        delete.setBounds(100,300,100,30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.white);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(250,300,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(700,80,200,200);
        add(img);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image i22 = i11.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel image = new JLabel(i33);
        image.setBounds(0,0,1120,630);
        add(image);
                                                                                               

        setSize(1000,400);
        setLayout(null);
        setLocation(300,150);
        setVisible(true);

    }

    public static void main(String[] args) {
        new RemoveEmployee();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         if(e.getSource()== delete){
             try{
                 conn c = new conn();
                 String query = "delete from employee where empId = '"+choiceEmpId.getSelectedItem()+"'" ;
                 c.statement.executeUpdate(query);
                 JOptionPane.showMessageDialog(null,"Employee deleted successfully :");
                 setVisible(false);
                 new Main_class();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         } else{
               setVisible(false);
         }
    }
}

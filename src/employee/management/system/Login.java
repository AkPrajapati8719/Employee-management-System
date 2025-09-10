package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField heading;
    JTextField tusername;
    JPasswordField tpassword;
    JButton login;
    JButton back;

    Login(){

//        heading for the login form
        JLabel heading = new JLabel("Login Form");
        heading.setBounds(250, 0,150,30);
        add(heading);

        JLabel  username = new JLabel("Username");
        username.setBounds(40,35,100,30);
        add(username);
//text / username input here
        tusername = new JTextField();
        tusername.setBounds(120,35,150,30);
        add(tusername);

        JLabel password = new JLabel("Password");
        password.setBounds(40,75,100,30);
        add(password);
//password input here

        tpassword = new JPasswordField();
        tpassword.setBounds(120,75,150,30);
        add(tpassword);

//        buttons to login or back

        login = new JButton("LOGIN");
        login.setBounds(120,140,150,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);

      //  back button
        back = new JButton("BACK");
        back.setBounds(120,180,150,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

//        set image on login form

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel img2 = new JLabel(i33);
        img2.setBounds(330,10,600,400);
        add(img2);

//        set BackGround Image to login form here
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);


//login form size or box at screen

        setSize(600,300);
        setLocation(450, 200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == login){
            try{
                String username = tusername.getText();
                String password = tpassword.getText();
//          Object of the connection class

                conn conn = new conn();
                String query = "select * from login where username = '"+username+"' and password = '"+password+"' ";
                ResultSet resultSet = conn.statement.executeQuery(query);
                if(resultSet.next()){
                    setVisible(false);
                    new Main_class();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == back) {
            System.exit(50);
        }else{
            System.out.println("please press button !");
        }

    }

    public static void main(String[] args) {
        new
                Login();
    }

}

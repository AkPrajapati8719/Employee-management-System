package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame {

    Main_class(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1120,630);
        add(image);

        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(340,143,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD , 25));
        image.add(heading);
//add employee buttons
        JButton add= new JButton("Add Employee");
        add.setBounds(335,270,150,40);
        add.setForeground(Color.white);
        add.setBackground(Color.BLACK);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                to add an employee
                new AddEmployee();
                setVisible(false);

            }
        });
        image.add(add);


//        view employee here
        JButton view = new JButton("View Employee");
        view.setBounds(565,270,150,40);
        view.setForeground(Color.white);
        view.setBackground(Color.BLACK);
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                view the employees
                new ViewEmployee();
                setVisible(false);
            }
        });
        image.add(view);


//        remove Employees
        JButton remove = new JButton("Remove Employee");
        remove.setBounds(440, 370,150,40);
        remove.setForeground(Color.white);
        remove.setBackground(Color.BLACK);
        remove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                remove an employee
                new RemoveEmployee();
            }
        });
        image.add(remove);


//set the size of the display
        setSize(1120,630);
        setVisible(true);
        setLocation(250,100);
        setLayout(null);
    }

    public static void main(String[] args) {
        new Main_class();
    }

}

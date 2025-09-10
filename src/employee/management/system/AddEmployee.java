package employee.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddEmployee extends JFrame implements ActionListener {

    Random ran = new Random();
    int number = ran.nextInt(999999);

    JTextField tname, tfname, taddress, tphone, taadhar, temail, tsalary, tdesignation;
    JLabel tEmpId;

    JDateChooser tdob;
    JComboBox boxEducation;

    JButton add,back;


    AddEmployee(){
//        back Ground COlor
        getContentPane().setBackground(new Color(163,255,188));

//        heading for add employee
        JLabel heading = new JLabel("Add Employee Detail");
        heading.setBounds(320,30, 500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(name);
//input for name
        tname = new JTextField();
        tname.setBounds(200,150,150,30);
        tname.setBackground(new Color(177,252,197));
        add(tname);

//       father name
        JLabel fname = new JLabel("Father name");
        fname.setBounds(400,150,150,30);
        fname.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(fname);

//        input for father name
        tfname = new JTextField();
        tfname.setBounds(600,150,150,30);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

//   dob
        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(50,200,150,30);
        dob.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(dob);
//calander for the date of birth
        tdob = new JDateChooser();
        tdob.setBounds(200,200,150,30);
        tdob.setBackground(new Color(177 ,252,197));
        add(tdob);

//        salary
        JLabel salary = new JLabel("Salary");
        salary.setBounds(400,200,150,30);
        salary.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(salary);

//        input for father name
        tsalary = new JTextField();
        tsalary.setBounds(600,200,150,30);
        tsalary.setBackground(new Color(177,252,197));
        add(tsalary);

//        address
        JLabel address = new JLabel("Address");
        address.setBounds(50,250,150,30);
        address.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(address);
//input for address
        taddress = new JTextField();
        taddress.setBounds(200,250,150,30);
        taddress.setBackground(new Color(177,252,197));
        add(taddress);

//        Phone
        JLabel phone = new JLabel("Phone No.");
        phone.setBounds(400,250,150,30);
        phone.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(phone);

//        input for phone
        tphone = new JTextField();
        tphone.setBounds(600,250,150,30);
        tphone.setBackground(new Color(177,252,197));
        add(tphone);

//        email
        JLabel email = new JLabel("Email");
        email.setBounds(50,300,150,30);
        email.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(email);
//input for email
        temail = new JTextField();
        temail.setBounds(200,300,150,30);
        temail.setBackground(new Color(177,252,197));
        add(temail);


//        aadhar name
        JLabel aadhar = new JLabel("Aadhar No.");
        aadhar.setBounds(400,300,150,30);
        aadhar.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(aadhar);

//        input for father name
        taadhar = new JTextField();
        taadhar.setBounds(600,300,150,30);
        taadhar.setBackground(new Color(177,252,197));
        add(taadhar);

//        designation
        JLabel designation = new JLabel("Designation");
        designation.setBounds(50,350,150,30);
        designation.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(designation);
//input for designation
        tdesignation = new JTextField();
        tdesignation.setBounds(200,350,150,30);
        tdesignation.setBackground(new Color(177,252,197));
        add(tdesignation);

//        highest education
        JLabel education = new JLabel("Highest Education");
        education.setBounds(400,350,200,30);
        education.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(education);

        String items[]= {"BBA","B.TECH","BCA","BA","B.COM","MBA","MCA","MA","M.TECH"};
        boxEducation = new JComboBox<>(items);
        boxEducation.setBounds(600,350,150,30);
        boxEducation.setBackground(new Color(177,252,197));
        add(boxEducation);
//empId
        JLabel empId = new JLabel("Employee Id :");
        empId.setBounds(50,400,150,30);
        empId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(empId);

//        input for father name
        tEmpId = new JLabel(""+number);
        tEmpId.setBounds(200,400,150,30);
        tEmpId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        tEmpId.setForeground(Color.red);
        add(tEmpId);

//        add employee button
        add = new JButton("Add");
        add.setBounds(200,500,150,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.white);
        add.addActionListener(this);
        add(add);

//        back button
        back = new JButton("Back");
        back.setBounds(530,500,150,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);


//    Set Background Size
        setSize(900,700);
        setLayout(null);
        setLocation(300,50);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == add){
            String name = tname.getText();
            String fname = tfname.getText();
            String dob = ((JTextField) tdob.getDateEditor().getUiComponent()).getText();
            String salary = tsalary.getText();
            String address = taddress.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String aadhar = taadhar.getText();
            String designation = tdesignation.getText();
            String education = (String)boxEducation.getSelectedItem();
            String empId = tEmpId.getText();

            try{
                conn c = new conn();
                String query = "insert into employee values('"+name+"','"+fname+"','"+dob+"','"+salary+"','"+address+"','"+phone+"','"+email+"','"+designation+"','"+education+"','"+aadhar+"','"+empId+"')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Details added successfully");
                setVisible(false);
                new Main_class();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }else{
            setVisible(false);
            new Main_class();
        }

    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}

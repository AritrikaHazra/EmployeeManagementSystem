package employee.management.system;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;


public class AddEmployee extends JFrame implements ActionListener {

    JTextField tfname, tffname, tfaddress, tfphone, tfemail, tfsalary, tfdesignation, tfeducation;
    JRadioButton rbmale, rbfemale;
    JLabel empid;
    JDateChooser dcdob;
    JComboBox<String> Boxeducation;
    JTextField tfempid;
    JButton submit, cancel;

    AddEmployee() {

        getContentPane().setBackground(new Color(0,128,128));

        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(320, 30, 500, 30);
        //heading.setBackground(new Color(0,128,128));
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);

        JLabel name = new JLabel("Name");
        name.setBounds(50, 100, 150, 30);
        name.setFont(new Font("serif", Font.BOLD, 20));
        add(name);
        tfname = new JTextField();
        tfname.setBounds(200, 100, 150, 30);
        tfname.setBackground(new Color(255,255,204));
        add(tfname);

        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(450, 100, 200, 30);
        fname.setFont(new Font("serif", Font.BOLD, 20));
        add(fname);
        tffname = new JTextField();
        tffname.setBounds(650, 100, 150, 30);
        tffname.setBackground(new Color(255,255,204));
        add(tffname);

        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(50, 150, 150, 30);
        dob.setFont(new Font("serif", Font.BOLD, 20));
        add(dob);
        dcdob = new JDateChooser();
        dcdob.setBounds(200, 150, 150, 30);
        dcdob.setBackground(new Color(255,255,204));
        add(dcdob);

        JLabel address = new JLabel("Address");
        address.setBounds(450, 150, 150, 30);   
        address.setFont(new Font("serif", Font.BOLD, 20));
        add(address);
        tfaddress = new JTextField();   
        tfaddress.setBounds(650, 150, 150, 30);
        tfaddress.setBackground(new Color(255,255,204));
        add(tfaddress);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(50, 200, 150, 30);
        phone.setFont(new Font("serif", Font.BOLD, 20));
        add(phone);
        tfphone = new JTextField();
        tfphone.setBounds(200, 200, 150, 30);
        tfphone.setBackground(new Color(255,255,204));
        add(tfphone);

        JLabel email = new JLabel("Email");
        email.setBounds(450, 200, 150, 30);
        email.setFont(new Font("serif", Font.BOLD, 20));
        add(email);
        tfemail = new JTextField();
        tfemail.setBounds(650, 200, 150, 30);
        tfemail.setBackground(new Color(255,255,204));
        add(tfemail);

        JLabel education = new JLabel("Education");
        education.setBounds(50, 250, 150, 30);
        education.setFont(new Font("serif", Font.BOLD, 20));
        add(education);

        String courses[] = {"B.Tech", "M.Tech", "BBA", "MBA", "BSc", "MSc", "BCom", "MCom", "BA", "MA"};
        Boxeducation = new JComboBox<>(courses);
        Boxeducation.setBackground(new Color(255,255,204));
        Boxeducation.setBounds(200, 250, 150, 30);
        add(Boxeducation);
    
        //education
        tfeducation = new JTextField();
        tfeducation.setBounds(360, 250, 150, 30);
        tfeducation.setBackground(new Color(255,255,204));
        tfeducation.setVisible(false);
        add(tfeducation);

        //designation
        JLabel designation = new JLabel("Designation");
        designation.setBounds(450, 250, 150, 30);
        designation.setFont(new Font("serif", Font.BOLD, 20));
        add(designation);
        tfdesignation = new JTextField();
        tfdesignation.setBounds(650, 250, 150, 30);
        tfdesignation.setBackground(new Color(255,255,204));
        add(tfdesignation);
        //salary

        JLabel salary = new JLabel("Salary");
        salary.setBounds(50, 300, 150, 30);
        salary.setFont(new Font("serif", Font.BOLD, 20));
        add(salary);
        tfsalary = new JTextField();        
        tfsalary.setBounds(200, 300, 150, 30);
        tfsalary.setBackground(new Color(255,255,204));
        add(tfsalary);

        //gender
        JLabel gender = new JLabel("Gender");
        gender.setBounds(450, 300, 150, 30);
        gender.setFont(new Font("serif", Font.BOLD, 20));
        add(gender);
        rbmale = new JRadioButton("Male");
        rbmale.setBounds(650, 300, 70, 30);     
        rbmale.setBackground(new Color(163,255,188));
        add(rbmale);
        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(730, 300, 100, 30);
        rbfemale.setBackground(new Color(163,255,188));
        add(rbfemale);
        ButtonGroup bggender = new ButtonGroup();
        bggender.add(rbmale);
        bggender.add(rbfemale);

        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(50, 350, 150, 30);
        empid.setFont(new Font("serif", Font.BOLD, 20));
        add(empid);
        tfempid = new JTextField("EMP"+(int)(Math.random()*10000));
        tfempid.setBounds(200, 350, 150, 30);
        tfempid.setBackground(new Color(255,255,204));
        add(tfempid);

        submit = new JButton("Submit");
        submit.setBounds(250, 400, 120, 40);
        submit.setBackground(new Color(10,90,90));
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 400, 120, 40);    
        cancel.setBackground(new Color(10,90,90));
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        add(cancel);



        setLayout(null);
        setSize(900,700);
        setLocation(300, 50);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        if(e.getSource() == submit) {
            String name = tfname.getText();
            String fname = tffname.getText();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dob = sdf.format(dcdob.getDate());String address = tfaddress.getText();

            String phone = tfphone.getText();
            String email = tfemail.getText();
            String education;
            if(Boxeducation.getSelectedItem().equals("Other")) {
                education = tfeducation.getText();
            } else {
            education = (String) Boxeducation.getSelectedItem();
            }
            String designation = tfdesignation.getText();
            int salary = Integer.parseInt(tfsalary.getText());
            String gender = null;
            if(rbmale.isSelected())
                gender = "Male";
            else if(rbfemale.isSelected())
                gender = "Female";
            String empid = tfempid.getText();

            try{
                conn c = new conn();
                String query = "INSERT INTO employee "
    + "(name, fname, dob, address, phone, email, education, designation, salary, gender, empid) "
    + "VALUES ('" + name + "', '" + fname + "', '" + dob + "', '" + address + "', '" + phone + "', '" + email + "', '" + education + "', '" + designation + "', " 
    + salary + ", '" + gender + "', '" + empid + "')";

                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee Added Successfully");
                setVisible(false);
                new Main_class();

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else if(e.getSource() == cancel) {
            setVisible(false);
            new Main_class();
        }

    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}

package employee.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;   
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
public class Remove_Employee extends JFrame implements ActionListener {
    Choice c1;
    JButton delete, back;
    Remove_Employee(){

        JLabel label = new JLabel("Employee ID");
        label.setFont(new Font("Tahoma",Font.BOLD,25));
        label.setBounds(300,30,400,30);
        add(label);

        c1 = new Choice();
        c1.setBounds(500,30,200,30);
        add(c1);                            

        try{
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from employee");

            while(rs.next()){
                c1.add(rs.getString("empid"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel labelName = new JLabel("Name");
        labelName.setFont(new Font("Tahoma",Font.BOLD,25));
        labelName.setBounds(50,100,100,30);
        add(labelName);

        JLabel textName = new JLabel();
        textName.setFont(new Font("Tahoma",Font.BOLD,25));
        textName.setBounds(200,100,200,30);
        add(textName);

        JLabel labelPhone = new JLabel("Phone");
        labelPhone.setFont(new Font("Tahoma",Font.BOLD,25));
        labelPhone.setBounds(500,100,200,30);
        add(labelPhone);

        JLabel textPhone = new JLabel();
        textPhone.setFont(new Font("Tahoma",Font.BOLD,25));
        textPhone.setBounds(700,100,200,30);
        add(textPhone);
        JLabel labelEmail = new JLabel("Email");
        labelEmail.setFont(new Font("Tahoma",Font.BOLD,25));
        labelEmail.setBounds(50,150,200,30);
        add(labelEmail);
        JLabel textEmail = new JLabel();
        textEmail.setFont(new Font("Tahoma",Font.BOLD,25));
        textEmail.setBounds(200,150,300,30);
        add(textEmail);
        try{
            conn c = new conn();
            String id = c1.getSelectedItem();
            ResultSet rs = c.statement.executeQuery("select * from employee where empid = '"+id+"'");

            while(rs.next()){
                textName.setText(rs.getString("name"));
                textPhone.setText(rs.getString("phone"));
                textEmail.setText(rs.getString("email"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        c1.addItemListener(new java.awt.event.ItemListener() {
            @Override
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                try{
                    conn c = new conn();
                    String id = c1.getSelectedItem();
                    ResultSet rs = c.statement.executeQuery("select * from employee where empid = '"+id+"'");

                    while(rs.next()){
                        textName.setText(rs.getString("name"));
                        textPhone.setText(rs.getString("phone"));
                        textEmail.setText(rs.getString("email"));
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });

        delete = new JButton("Delete");
        delete.setBounds(250,250,150,40);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);
        
        back = new JButton("Back");
        back.setBounds(450,250,150,40);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(1000,400);
        setLocation(300,200);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == delete){
            String id = c1.getSelectedItem();
            try{
                conn c = new conn();
                c.statement.executeUpdate("delete from employee where empid = '"+id+"'");
                JOptionPane.showMessageDialog(null, "Employee Deleted Successfully");
                setVisible(false);
                new Main_class();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else{
            setVisible(false);
            new Main_class();
        }
    }                                          

    public static void main(String[] args) {
        new Remove_Employee();
    }
}

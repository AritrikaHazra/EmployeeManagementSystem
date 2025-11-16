package employee.management.system;
import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;
public class Login extends JFrame implements ActionListener{

    JTextField tusername;
    JPasswordField tpassword;
    JButton login, cancel;

    Login(){

        JLabel username = new JLabel("Username");
        username.setBounds(40,20,100,30);
        add(username);

        tusername = new JTextField();
        tusername.setBounds(150,20,150,30);
        add(tusername);
        
        JLabel password = new JLabel("Password");
        password.setBounds(40,70,100,30);
        add(password);

        tpassword = new JPasswordField();
        tpassword.setBounds(150,70,150,30);
        add(tpassword);

        login = new JButton("Login");
        login.setBounds(150,140,150,30);
        login.setBackground(Color.black);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        cancel = new JButton("Cancel");
        cancel.setBounds(150,180,150,30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);



        setSize(600,300);
        setLocation(450,200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        // TODO Auto-generated method stub
        if(e.getSource() == login){
            try {
                String username = tusername.getText();
                String password = tpassword.getPassword().toString();
                conn c= new conn();
                String query = "select * from login where username = '"+username+"' and password = '"+password+"'";
                java.sql.ResultSet rs = c.statement.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Main_class();
                }else{
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                    setVisible(false);
                }


            } catch (Exception E) {
                // TODO: handle exception
                E.printStackTrace();
            }
        }else if(e.getSource() == cancel){
            System.exit(90);
        }
    }
    public static void main(String[] args) {
        new Login();
    }
}

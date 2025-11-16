package employee.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main_class extends JFrame {
    Main_class(){

        getContentPane().setBackground(Color.WHITE);
        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        heading.setBounds(340,155,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JButton add = new JButton("Add Employee");
        add.setBounds(335, 270, 150, 40);
        add.setForeground(Color.WHITE);
        add.setBackground(Color.BLACK);
        add.setFont(new Font("Raleway",Font.BOLD,16));
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
                // TODO Auto-generated method stub
                setVisible(false);

            }
        });
        add(add);

        JButton view = new JButton("View Employee");
        view.setBounds(335, 340, 150, 40);
        view.setForeground(Color.WHITE);
        view.setBackground(Color.BLACK);
        view.setFont(new Font("Raleway",Font.BOLD,16));
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                new View_Employee();
                setVisible(false);
                
            }
        });
        add(view);

        JButton remove = new JButton("Remove Employee");
        remove.setBounds(335, 410, 150, 40);
        remove.setForeground(Color.WHITE);
        remove.setBackground(Color.BLACK);
        remove.setFont(new Font("Raleway",Font.BOLD,16));
        remove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Remove_Employee();
                // TODO Auto-generated method stub
                setVisible(false);
                
            }
        });
        add(remove);

        setSize(1120, 630);
        setLocation(250,100);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Main_class();
    }
    
}

package employee.management.system;
import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame{
    public static void main(String[] args) {
        new Splash();
        
    }
    Splash(){
        getContentPane().setBackground(Color.WHITE);
    

        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        heading.setBounds(290,155,700,40);
        heading.setFont(new Font("Raleway",Font.BOLD,40));
        heading.setForeground(Color.RED);
        add(heading);
        
        setSize(1170,650);
        setLocation(200, 50);
        setLayout(null);
        setVisible(true);


        try{
            Thread.sleep(5000);
            setVisible(false);
            new Login();    
        }catch(Exception e){
            e.printStackTrace();    
        }
    }
}

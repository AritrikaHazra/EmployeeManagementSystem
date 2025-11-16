package employee.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.ActionListener;


public class View_Employee extends JFrame implements ActionListener {
    Choice choiceempid;
    JTable table;
    JButton searchbtn, print, update, back;

    View_Employee() {

        getContentPane().setBackground(new Color(255,255,255));
        JLabel search = new JLabel("Search Employee id");
        search.setBounds(50, 50, 300, 30);
        search.setLocation(50, 20);
        search.setFont(new Font("serif", Font.BOLD, 20));
        add(search);

        choiceempid = new Choice();
        choiceempid.setBounds(50, 50, 300, 30);
        choiceempid.setLocation(400, 20);
        choiceempid.setBackground(new Color(255,255,204));
        add(choiceempid);

        try {
            conn c = new conn();
            ResultSet rs =c.statement.executeQuery("select*from employee");
            while (rs.next()) {
                choiceempid.add(rs.getString("empid"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();

        try {
            conn c = new conn();
            ResultSet rs =c.statement.executeQuery("select*from employee where empid = '"+choiceempid.getSelectedItem()+"'");
            table.setModel( DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(20, 100, 850, 600);
        add(jsp);

        choiceempid.addItemListener(e -> {
            try {
                conn c = new conn();
                ResultSet rs =c.statement.executeQuery("select*from employee where empid = '"+choiceempid.getSelectedItem()+"'");
                table.setModel( DbUtils.resultSetToTableModel(rs));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        searchbtn = new JButton("Search");
        searchbtn.setBounds(20, 70, 80, 20);
        searchbtn.setBackground(new Color(10,90,90));
        searchbtn.setForeground(Color.white);
        searchbtn.addActionListener(this);
        add(searchbtn);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.setBackground(new Color(10,90,90));
        print.setForeground(Color.white);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.setBackground(new Color(10,90,90));
        update.setForeground(Color.white);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(320, 70, 80, 20);
        back.setBackground(new Color(10,90,90));
        back.setForeground(Color.white);
        back.addActionListener(e -> {
            setVisible(false);
            new Main_class();
        });
        add(back);

        setSize(900, 700);
        setLocation(300, 50);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == print) {
            try {
                table.print();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == searchbtn) {
            
            String query = "select*from employee where empid = '"+choiceempid.getSelectedItem()+"'";
            try {
                conn c = new conn();
                ResultSet rs =c.statement.executeQuery(query);
                table.setModel( DbUtils.resultSetToTableModel(rs));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == update) {
            setVisible(false);
            new Update_Employee(choiceempid.getSelectedItem());
        } else if (e.getSource() == back) {
            setVisible(false);
            new Main_class();
        }
    }

    public static void main(String[] args) {
        new View_Employee();
    }
}

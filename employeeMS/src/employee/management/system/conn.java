package employee.management.system;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {
    Connection connection;
    Statement statement;
    public conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/epmloyee_m_s","root","@RZAH2002r");

    

            statement = connection.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    // public static void main(String[] args) {
    //     final String DB_URL = "jdbc:mysql://localhost:3306/epmloyee_m_s";
    //     final String USER = "root";
    //     final String PASS = "@RZAH2002r";
    //     Connection conn = null;
    //     Statement statement = null;

    //     try{
    //         conn = DriverManager.getConnection(DB_URL, USER, PASS);
    //         System.out.println("Connected to the database successfully.");
    //         statement = conn.createStatement();
    //         String sql = "use epmloyee_m_s";
    //         statement.executeUpdate(sql);
    //         System.out.println("Database selected successfully.");
        
    //     }catch(Exception e){
    //         e.printStackTrace();
    //     }

    //     try{
    //         if(statement != null){
    //             statement.close();
    //         }
    //         if(conn != null){
    //             conn.close();
    //         }
    //     }catch(Exception e){
    //         e.printStackTrace();
    //     }
    // }
}

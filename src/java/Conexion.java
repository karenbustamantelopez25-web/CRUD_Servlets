import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    
    Connection con;
    
    public Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/libreriadb",
                "root",
                ""
            );
            
            System.out.println("Conexión exitosa");
            
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        
        return con;
    }
}
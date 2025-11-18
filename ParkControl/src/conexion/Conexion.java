package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/bd_vehiculos?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "";

            Connection cn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Conexión exitosa a la base de datos.");
            return cn;
        } catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver de MySQL: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Error SQL al conectar: " + e.getMessage());
        }

        return null;
    }
}
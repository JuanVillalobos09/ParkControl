package test;

import conexion.Conexion;
import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        Connection cn = Conexion.conectar();

        if (cn != null) {
            System.out.println("🎉 Conexión establecida correctamente con MySQL (XAMPP)");
        } else {
            System.out.println("🚨 Error al conectar con la base de datos");
        }
    }
}

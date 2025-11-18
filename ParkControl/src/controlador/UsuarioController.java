package controlador;

import conexion.Conexion;
import modelo.Usuario;
import java.sql.*;
import javax.swing.JOptionPane;

public class UsuarioController {

    // Método para iniciar sesión
    public boolean login(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();

        // Validar que la conexión no sea nula
        if (cn == null) {
            JOptionPane.showMessageDialog(null, "❌ No hay conexión con la base de datos.");
            return false;
        }

        String sql = "SELECT usuario, contraseña FROM tb_usuario WHERE usuario = ? AND contraseña = ?";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {
            pst.setString(1, objeto.getUsuario());
            pst.setString(2, objeto.getContraseña());

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    respuesta = true;
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al iniciar sesión: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al iniciar sesión: " + e.getMessage());
        }

        return respuesta;
    }
}

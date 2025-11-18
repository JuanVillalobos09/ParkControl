package controlador;

import conexion.Conexion;
import modelo.Vehiculo;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class VehiculoController {

    // ✅ Método para registrar un vehículo
    public boolean guardar(Vehiculo objeto) {
        boolean respuesta = false;

        try (Connection cn = Conexion.conectar()) {
            if (cn == null) {
                System.out.println("❌ Error: No se pudo establecer conexión con la base de datos.");
                return false;
            }

            String sql = "INSERT INTO tb_vehiculo (placa, propietario, tipo_vehiculo, hora_entrada, hora_salida, valor_pagado, estado) "
                    + "VALUES (?,?,?,?,?,?,?)";

            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, objeto.getPlaca());
            consulta.setString(2, objeto.getPropietario());
            consulta.setString(3, objeto.getTipoVehiculo());
            consulta.setString(4, objeto.getHoraEntrada());
            consulta.setString(5, objeto.getHoraSalida());
            consulta.setDouble(6, objeto.getValorPagado());
            consulta.setString(7, objeto.getEstado());

            int filasAfectadas = consulta.executeUpdate();
            if (filasAfectadas > 0) {
                respuesta = true;
                System.out.println("✅ Vehículo registrado correctamente en la base de datos.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al registrar vehículo: " + e.getMessage());
        }

        return respuesta;
    }

    // Lista de vehículos
    public ArrayList<Vehiculo> listaVehiculo = new ArrayList<>();

    public ArrayList<Vehiculo> buscarVehiculosPlacaFecha(String placaPropietario, String fecha) {
        listaVehiculo.clear(); // ⚠️ importante limpiar antes de llenar
        String sql = "";
        fecha = fecha.replace("/", "-");

        if (!placaPropietario.isEmpty() && !fecha.isEmpty()) {
            sql = "SELECT * FROM tb_vehiculo WHERE (placa LIKE ? OR propietario LIKE ?) AND hora_entrada LIKE ?";
        } else if (!placaPropietario.isEmpty()) {
            sql = "SELECT * FROM tb_vehiculo WHERE placa LIKE ? OR propietario LIKE ?";
        } else if (!fecha.isEmpty()) {
            sql = "SELECT * FROM tb_vehiculo WHERE hora_entrada LIKE ?";
        }

        try (Connection cn = Conexion.conectar();
             PreparedStatement pst = cn.prepareStatement(sql)) {

            if (!placaPropietario.isEmpty() && !fecha.isEmpty()) {
                pst.setString(1, "%" + placaPropietario + "%");
                pst.setString(2, "%" + placaPropietario + "%");
                pst.setString(3, fecha + "%");
            } else if (!placaPropietario.isEmpty()) {
                pst.setString(1, "%" + placaPropietario + "%");
                pst.setString(2, "%" + placaPropietario + "%");
            } else if (!fecha.isEmpty()) {
                pst.setString(1, fecha + "%");
            }

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Vehiculo vehiculo = new Vehiculo();
                vehiculo.setIdVehiculo(rs.getInt("id_vehiculo"));
                vehiculo.setPlaca(rs.getString("placa"));
                vehiculo.setPropietario(rs.getString("propietario"));
                vehiculo.setTipoVehiculo(rs.getString("tipo_vehiculo"));
                vehiculo.setHoraEntrada(rs.getString("hora_entrada"));
                vehiculo.setHoraSalida(rs.getString("hora_salida"));
                vehiculo.setValorPagado(rs.getDouble("valor_pagado"));
                vehiculo.setEstado(rs.getString("estado"));
                listaVehiculo.add(vehiculo);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al consultar vehículos: " + e.getMessage());
        }

        return listaVehiculo;
    }
}

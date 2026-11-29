package es.studium.hotelmtn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClientePersistenciaMTN {

    private static final String URL = "jdbc:mysql://localhost:3306/hotelMTN";
    private static final String USUARIO = "root";
    private static final String CLAVE_BD = "Studium2025;";

    public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave) {
        int idGenerado = -1;
        String sql = "INSERT INTO clienteMTN (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CLAVE_BD);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, email);
            ps.setString(4, dni);
            ps.setString(5, clave);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGenerado = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en crearCliente: " + e.getMessage());
        }

        return idGenerado;
    }

    public static String leerCliente(int idCliente, String campo) {
        String valor = null;
        String sql = "SELECT " + campo + " FROM clienteMTN WHERE idCliente = ?";

        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CLAVE_BD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    valor = rs.getString(campo);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en leerCliente: " + e.getMessage());
        }

        return valor;
    }

    public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {
        boolean actualizado = false;
        String sql = "UPDATE clienteMTN SET " + campo + " = ? WHERE idCliente = ?";

        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CLAVE_BD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuevoValor);
            ps.setInt(2, idCliente);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                actualizado = true;
            }
        } catch (SQLException e) {
            System.err.println("Error en actualizarCliente: " + e.getMessage());
        }

        return actualizado;
    }

    public static boolean eliminarCliente(int idCliente) {
        boolean eliminado = false;
        String sql = "DELETE FROM clienteMTN WHERE idCliente = ?";

        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CLAVE_BD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                eliminado = true;
            }
        } catch (SQLException e) {
            System.err.println("Error en eliminarCliente: " + e.getMessage());
        }

        return eliminado;
    }
}
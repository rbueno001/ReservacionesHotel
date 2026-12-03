package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.bl.entities.Habitacion;
import cr.ac.ucenfotec.bl.entities.Hotel;
import cr.ac.ucenfotec.bl.entities.Huesped;
import cr.ac.ucenfotec.bl.entities.Reservacion;
import cr.ac.ucenfotec.dl.Connector;
import cr.ac.ucenfotec.dl.DBAccess;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DAOReservacion {
    public void insertarReservacion(Reservacion reservacion, Hotel hotel)
            throws SQLException {
        String sql = """
                INSERT INTO t_reservaciones
                (numero_habitacion, nombre_huesped, identificacion_huesped,
                 telefono_huesped, correo_huesped, fecha_ingreso, fecha_salida)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (DBAccess conexion = Connector.getConnection()) {
            bloquearRegistro(conexion);
            hotel.validarReservacion(reservacion, listarReservaciones(conexion, hotel));

            try (PreparedStatement instruccion = conexion.prepararStatement(sql)) {
                Huesped huesped = reservacion.getHuesped();

                instruccion.setInt(1, reservacion.getHabitacion().getNumeroHabitacion());
                instruccion.setString(2, huesped.getNombreCompleto());
                instruccion.setString(3, huesped.getNumeroIdentificacion());
                instruccion.setString(4, huesped.getTelefono());
                instruccion.setString(5, huesped.getCorreoElectronico());
                instruccion.setObject(6, reservacion.getFechaIngreso());
                instruccion.setObject(7, reservacion.getFechaSalida());
                instruccion.executeUpdate();

                try (ResultSet resultado = instruccion.getGeneratedKeys()) {
                    if (!resultado.next()) {
                        throw new SQLException("No se obtuvo el número de reservación.");
                    }

                    reservacion.setNumeroReservacion(resultado.getInt(1));
                }
            }
        }
    }

    public ArrayList<Reservacion> listarReservaciones(Hotel hotel) throws SQLException {
        try (DBAccess conexion = Connector.getConnection()) {
            return listarReservaciones(conexion, hotel);
        }
    }

    public boolean eliminarReservacion(int numeroReservacion) throws SQLException {
        String sql = "DELETE FROM t_reservaciones WHERE id = ?";

        try (DBAccess conexion = Connector.getConnection();
             PreparedStatement instruccion = conexion.prepararStatement(sql)) {
            instruccion.setInt(1, numeroReservacion);
            return instruccion.executeUpdate() == 1;
        }
    }

    private void bloquearRegistro(DBAccess conexion) throws SQLException {
        String sql = "SELECT GET_LOCK(CONCAT(DATABASE(), '.registro_reservaciones'), 5)";

        try (ResultSet resultado = conexion.ejecutarQuery(sql)) {
            if (!resultado.next() || resultado.getInt(1) != 1) {
                throw new SQLException(
                        "No se pudo acceder al registro de reservaciones. Intente de nuevo.");
            }
        }
    }

    private ArrayList<Reservacion> listarReservaciones(DBAccess conexion, Hotel hotel)
            throws SQLException {
        String sql = """
                SELECT id, numero_habitacion, nombre_huesped, identificacion_huesped,
                       telefono_huesped, correo_huesped, fecha_ingreso, fecha_salida
                FROM t_reservaciones
                ORDER BY id
                """;

        ArrayList<Reservacion> reservaciones = new ArrayList<>();

        try (ResultSet resultado = conexion.ejecutarQuery(sql)) {
            while (resultado.next()) {
                Huesped huesped = new Huesped(
                        resultado.getString("nombre_huesped"),
                        resultado.getString("identificacion_huesped"),
                        resultado.getString("telefono_huesped"),
                        resultado.getString("correo_huesped"));

                Habitacion habitacion =
                        hotel.buscarHabitacion(resultado.getInt("numero_habitacion"));

                reservaciones.add(new Reservacion(
                        resultado.getInt("id"),
                        huesped,
                        habitacion,
                        resultado.getObject("fecha_ingreso", LocalDate.class),
                        resultado.getObject("fecha_salida", LocalDate.class)));
            }
        }

        return reservaciones;
    }
}
package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Habitacion;
import cr.ac.ucenfotec.bl.entities.Hotel;
import cr.ac.ucenfotec.bl.entities.Huesped;
import cr.ac.ucenfotec.bl.entities.Reservacion;
import cr.ac.ucenfotec.dl.daos.DAOReservacion;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class GestorReservacion {
    private final Hotel hotel = new Hotel();
    private final DAOReservacion daoReservacion = new DAOReservacion();

    public ArrayList<Habitacion> listarHabitaciones() {
        return hotel.getHabitaciones();
    }

    public Reservacion registrarReservacion(String nombre, String identificacion,
                                            String telefono, String correo,
                                            int numeroHabitacion,
                                            LocalDate fechaIngreso, LocalDate fechaSalida)
            throws SQLException {
        if (nombre.isBlank() || identificacion.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre y la identificación del huésped son obligatorios.");
        }

        Huesped huesped = new Huesped(nombre, identificacion, telefono, correo);
        Habitacion habitacion = hotel.buscarHabitacion(numeroHabitacion);
        Reservacion reservacion = new Reservacion(
                0, huesped, habitacion, fechaIngreso, fechaSalida);

        daoReservacion.insertarReservacion(reservacion, hotel);
        return reservacion;
    }

    public ArrayList<Reservacion> listarReservaciones() throws SQLException {
        return daoReservacion.listarReservaciones(hotel);
    }

    public boolean eliminarReservacion(int numeroReservacion) throws SQLException {
        if (numeroReservacion <= 0) {
            throw new IllegalArgumentException(
                    "El número de reservación debe ser mayor que cero.");
        }

        return daoReservacion.eliminarReservacion(numeroReservacion);
    }
}
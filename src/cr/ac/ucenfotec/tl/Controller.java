package cr.ac.ucenfotec.tl;

import cr.ac.ucenfotec.bl.entities.Habitacion;
import cr.ac.ucenfotec.bl.entities.Reservacion;
import cr.ac.ucenfotec.bl.logic.GestorReservacion;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    private final GestorReservacion gestorReservacion = new GestorReservacion();

    public ArrayList<Habitacion> listarHabitaciones() {
        return gestorReservacion.listarHabitaciones();
    }

    public Reservacion registrarReservacion(String nombre, String identificacion,
                                            String telefono, String correo,
                                            int numeroHabitacion,
                                            LocalDate fechaIngreso, LocalDate fechaSalida)
            throws SQLException {
        return gestorReservacion.registrarReservacion(
                nombre, identificacion, telefono, correo,
                numeroHabitacion, fechaIngreso, fechaSalida);
    }

    public ArrayList<Reservacion> listarReservaciones() throws SQLException {
        return gestorReservacion.listarReservaciones();
    }

    public boolean eliminarReservacion(int numeroReservacion) throws SQLException {
        return gestorReservacion.eliminarReservacion(numeroReservacion);
    }
}
package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;
import java.util.ArrayList;

public class Hotel {
    // Atributos
    private final ArrayList<Habitacion> habitaciones;
    private final ArrayList<Reservacion> reservaciones;

    // Constructor
    public Hotel() {
        habitaciones = new ArrayList<>();
        reservaciones = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            habitaciones.add(new HabitacionSencilla(i, true));
        }

        for (int i = 21; i <= 40; i++) {
            habitaciones.add(new HabitacionDoble(i, true));
        }

        for (int i = 41; i <= 50; i++) {
            habitaciones.add(new HabitacionSuite(i, true));
        }
    }

    // Getters
    public ArrayList<Habitacion> getHabitaciones() {
        return new ArrayList<>(habitaciones);
    }

    public ArrayList<Reservacion> getReservaciones() {
        return new ArrayList<>(reservaciones);
    }

    // Metodos
    public void mostrarHabitaciones() {
        for (Habitacion habitacion : habitaciones) {
            System.out.println(habitacion);
        }
    }

    public void registrarReservacion(Reservacion reservacion) {
        validarReservacion(reservacion, reservaciones);
        reservaciones.add(reservacion);
    }

    public Habitacion buscarHabitacion(int numeroHabitacion) {
        for (Habitacion habitacion : habitaciones) {
            if (habitacion.getNumeroHabitacion() == numeroHabitacion) {
                return habitacion;
            }
        }

        throw new IllegalArgumentException("La habitación no existe.");
    }

    public void validarReservacion(Reservacion reservacion,
                                   Iterable<Reservacion> reservacionesRegistradas) {
        if (reservacion == null) {
            throw new IllegalArgumentException("La reservación es obligatoria.");
        }

        if (reservacion.getFechaIngreso().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La fecha de ingreso no puede estar en el pasado.");
        }

        if (!reservacion.getHabitacion().isDisponible()) {
            throw new IllegalArgumentException(
                    "La habitación no está habilitada para reservar.");
        }

        for (Reservacion reservacionRegistrada : reservacionesRegistradas) {
            if (reservacionRegistrada.getHabitacion().getNumeroHabitacion()
                    == reservacion.getHabitacion().getNumeroHabitacion()
                    && reservacion.getFechaIngreso().isBefore(reservacionRegistrada.getFechaSalida())
                    && reservacion.getFechaSalida().isAfter(reservacionRegistrada.getFechaIngreso())) {
                throw new IllegalArgumentException(
                        "La habitación ya está reservada para esas fechas.");
            }
        }
    }
}
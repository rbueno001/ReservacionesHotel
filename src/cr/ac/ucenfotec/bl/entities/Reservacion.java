package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservacion {
    // Atributos
    private int numeroReservacion;
    private Huesped huesped;
    private Habitacion habitacion;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;

    // Constructor
    public Reservacion(int numeroReservacion, Huesped huesped, Habitacion habitacion,
                       LocalDate fechaIngreso, LocalDate fechaSalida) {
        this.numeroReservacion = numeroReservacion;
        setHuesped(huesped);
        setHabitacion(habitacion);
        setFechaIngreso(fechaIngreso);
        setFechaSalida(fechaSalida);
    }

    // Getters
    public int getNumeroReservacion() {
        return numeroReservacion;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    // Setters
    public void setNumeroReservacion(int numeroReservacion) {
        this.numeroReservacion = numeroReservacion;
    }

    public void setHuesped(Huesped huesped) {
        if (huesped == null) {
            throw new IllegalArgumentException("El huésped es obligatorio.");
        }

        this.huesped = huesped;
    }

    public void setHabitacion(Habitacion habitacion) {
        if (habitacion == null) {
            throw new IllegalArgumentException("La habitación es obligatoria.");
        }

        this.habitacion = habitacion;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("La fecha de ingreso es obligatoria.");
        }

        if (fechaSalida != null && !fechaIngreso.isBefore(fechaSalida)) {
            throw new IllegalArgumentException(
                    "La fecha de salida debe ser posterior a la fecha de ingreso.");
        }

        this.fechaIngreso = fechaIngreso;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        if (fechaSalida == null) {
            throw new IllegalArgumentException("La fecha de salida es obligatoria.");
        }

        if (!fechaSalida.isAfter(fechaIngreso)) {
            throw new IllegalArgumentException(
                    "La fecha de salida debe ser posterior a la fecha de ingreso.");
        }

        this.fechaSalida = fechaSalida;
    }

    // Metodos
    public long calcularNoches() {
        return ChronoUnit.DAYS.between(fechaIngreso, fechaSalida);
    }

    public double calcularCosto() {
        return habitacion.getPrecioPorNoche() * calcularNoches();
    }

    // toString()
    @Override
    public String toString() {
        return "cr.ac.ucenfotec.bl.entities.Reservacion{" +
                "numeroReservacion=" + numeroReservacion +
                ", huesped=" + huesped +
                ", habitacion=" + habitacion +
                ", fechaIngreso=" + fechaIngreso +
                ", fechaSalida=" + fechaSalida +
                '}';
    }
}
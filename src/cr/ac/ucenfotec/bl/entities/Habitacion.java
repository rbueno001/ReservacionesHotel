package cr.ac.ucenfotec.bl.entities;

public abstract class Habitacion {
    // Atributos
    private int numeroHabitacion;
    private boolean disponible;

    // Constructor
    public Habitacion(int numeroHabitacion, boolean disponible) {
        setNumeroHabitacion(numeroHabitacion);
        this.disponible = disponible;
    }

    // Getters
    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public abstract String getTipoHabitacion();

    public abstract double getPrecioPorNoche();

    public boolean isDisponible() {
        return disponible;
    }

    // Setters
    public void setNumeroHabitacion(int numeroHabitacion) {
        if (numeroHabitacion <= 0) {
            throw new IllegalArgumentException("El número de habitación debe ser mayor que cero.");
        }
        this.numeroHabitacion = numeroHabitacion;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // toString()
    @Override
    public String toString() {
        return "Habitación " + numeroHabitacion +
                " | Tipo: " + getTipoHabitacion() +
                " | Precio por noche: $" + getPrecioPorNoche() +
                " | Habilitada: " + (disponible ? "Sí" : "No");
    }
}
package cr.ac.ucenfotec.bl.entities;

public class HabitacionDoble extends Habitacion {
    public HabitacionDoble(int numeroHabitacion, boolean disponible) {
        super(numeroHabitacion, disponible);
    }

    @Override
    public String getTipoHabitacion() {
        return "Doble";
    }

    @Override
    public double getPrecioPorNoche() {
        return 100;
    }
}
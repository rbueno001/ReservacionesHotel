package cr.ac.ucenfotec.bl.entities;

public class HabitacionSencilla extends Habitacion {
    public HabitacionSencilla(int numeroHabitacion, boolean disponible) {
        super(numeroHabitacion, disponible);
    }

    @Override
    public String getTipoHabitacion() {
        return "Sencilla";
    }

    @Override
    public double getPrecioPorNoche() {
        return 75;
    }
}
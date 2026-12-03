package cr.ac.ucenfotec.bl.entities;

public class HabitacionSuite extends Habitacion {
    public HabitacionSuite(int numeroHabitacion, boolean disponible) {
        super(numeroHabitacion, disponible);
    }

    @Override
    public String getTipoHabitacion() {
        return "Suite";
    }

    @Override
    public double getPrecioPorNoche() {
        return 150;
    }
}
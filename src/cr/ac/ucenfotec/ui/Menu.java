package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.bl.entities.Habitacion;
import cr.ac.ucenfotec.bl.entities.Reservacion;
import cr.ac.ucenfotec.tl.Controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void menuPrincipal() {
        Controller controller = new Controller();

        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n--- Sistema de reservaciones de hotel ---");
                System.out.println("1) Listar habitaciones");
                System.out.println("2) Registrar reservación");
                System.out.println("3) Listar reservaciones");
                System.out.println("4) Eliminar reservación");
                System.out.println("0) Salir");
                System.out.print("Seleccione una opción: ");

                if (!entrada.hasNextLine()) {
                    return;
                }

                String opcion = entrada.nextLine().trim();

                try {
                    switch (opcion) {
                        case "1":
                            for (Habitacion habitacion : controller.listarHabitaciones()) {
                                System.out.println(habitacion);
                            }
                            break;
                        case "2":
                            registrarReservacion(entrada, controller);
                            break;
                        case "3":
                            listarReservaciones(controller);
                            break;
                        case "4":
                            eliminarReservacion(entrada, controller);
                            break;
                        case "0":
                            return;
                        default:
                            System.out.println("La opción no es válida.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                } catch (SQLException e) {
                    System.out.println("Error de base de datos: " + e.getMessage());
                }
            }
        }
    }

    private static void registrarReservacion(Scanner entrada, Controller controller)
            throws SQLException {
        String nombre = leerDatoObligatorio(
                entrada, "Nombre del huésped: ", "El nombre del huésped es obligatorio.");
        String identificacion = leerDatoObligatorio(
                entrada, "Número de identificación: ", "La identificación del huésped es obligatoria.");
        String telefono = leerDato(entrada, "Teléfono: ");
        String correo = leerDato(entrada, "Correo electrónico: ");
        int habitacion = leerNumeroHabitacion(entrada);

        LocalDate ingreso;
        LocalDate salida;

        while (true) {
            try {
                ingreso = LocalDate.parse(
                        leerDato(entrada, "Fecha de ingreso (AAAA-MM-DD): "));

                if (ingreso.isBefore(LocalDate.now())) {
                    System.out.println("La fecha de ingreso no puede estar en el pasado.");
                    continue;
                }

                salida = LocalDate.parse(
                        leerDato(entrada, "Fecha de salida (AAAA-MM-DD): "));

                if (!salida.isAfter(ingreso)) {
                    System.out.println("La fecha de salida debe ser posterior a la fecha de ingreso.");
                    continue;
                }

                break;
            } catch (DateTimeParseException e) {
                System.out.println("Ingrese una fecha válida en el formato AAAA-MM-DD.");
            }
        }

        Reservacion reservacion = controller.registrarReservacion(
                nombre, identificacion, telefono, correo, habitacion, ingreso, salida);

        System.out.println("La reservación fue registrada.");
        mostrarReservacion(reservacion);
    }

    private static void listarReservaciones(Controller controller) throws SQLException {
        ArrayList<Reservacion> reservaciones = controller.listarReservaciones();

        if (reservaciones.isEmpty()) {
            System.out.println("No hay reservaciones registradas.");
            return;
        }

        for (Reservacion reservacion : reservaciones) {
            mostrarReservacion(reservacion);
        }
    }

    private static void eliminarReservacion(Scanner entrada, Controller controller)
            throws SQLException {
        int numeroReservacion;

        while (true) {
            String dato = leerDato(
                    entrada, "Número de reservación que desea eliminar (Presione 0 para cancelar): ");

            try {
                numeroReservacion = Integer.parseInt(dato);

                if (numeroReservacion == 0) {
                    return;
                }

                if (numeroReservacion > 0) {
                    break;
                }

                System.out.println("El número de reservación debe ser mayor que cero.");
            } catch (NumberFormatException e) {
                System.out.println("El número de reservación debe ser un entero.");
            }
        }

        String mensaje = "¿Confirma que desea eliminar la reservación "
                + numeroReservacion + "? (S/N): ";
        String confirmacion = leerDato(entrada, mensaje);

        while (!confirmacion.equalsIgnoreCase("S") && !confirmacion.equalsIgnoreCase("N")) {
            System.out.println("Ingrese S para confirmar o N para cancelar.");
            confirmacion = leerDato(entrada, mensaje);
        }

        if (confirmacion.equalsIgnoreCase("N")) {
            System.out.println("Se canceló la eliminación.");
            return;
        }

        if (controller.eliminarReservacion(numeroReservacion)) {
            System.out.println("La reservación fue eliminada.");
        } else {
            System.out.println("No existe una reservación con ese número.");
        }
    }

    private static void mostrarReservacion(Reservacion reservacion) {
        Habitacion habitacion = reservacion.getHabitacion();

        System.out.println("\nNúmero de reservación: " + reservacion.getNumeroReservacion());
        System.out.println("Huésped: " + reservacion.getHuesped().getNombreCompleto());
        System.out.println("Habitación: " + habitacion.getNumeroHabitacion()
                + " (" + habitacion.getTipoHabitacion() + ")");
        System.out.println("Fecha de ingreso: " + reservacion.getFechaIngreso());
        System.out.println("Fecha de salida: " + reservacion.getFechaSalida());
        System.out.println("Cantidad de noches: " + reservacion.calcularNoches());
        System.out.printf("Costo total: $%.2f%n", reservacion.calcularCosto());
    }

    private static int leerNumeroHabitacion(Scanner entrada) {
        while (true) {
            try {
                int numero = Integer.parseInt(leerDato(entrada, "Número de habitación: "));

                if (numero >= 1 && numero <= 50) {
                    return numero;
                }

                System.out.println("El número de habitación debe estar entre 1 y 50.");
            } catch (NumberFormatException e) {
                System.out.println("El número de habitación debe ser un entero.");
            }
        }
    }

    private static String leerDatoObligatorio(Scanner entrada, String mensaje, String error) {
        String dato = leerDato(entrada, mensaje);

        while (dato.isBlank()) {
            System.out.println(error);
            dato = leerDato(entrada, mensaje);
        }

        return dato;
    }

    private static String leerDato(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }
}
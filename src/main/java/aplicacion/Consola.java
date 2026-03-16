package aplicacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;
import dao.CardioDAOImpl;
import dao.FuerzaDAOImpl;
import dao.ICardioDAO;
import dao.IFuerzaDAO;
import dao.IRelajacionDAO;
import dao.RelajacionDAOImpl;
import model.Cardio;
import model.Fuerza;
import model.Puntos;
import model.Relajacion;

public class Consola {
    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();
    static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // DAOs — única fuente de verdad para los datos
    static ICardioDAO cardioDAO = new CardioDAOImpl();
    static IFuerzaDAO fuerzaDAO = new FuerzaDAOImpl();
    static IRelajacionDAO relajacionDAO = new RelajacionDAOImpl();

    // Puntos sigue acumulando las sesiones para calcular el total
    static Puntos puntos = new Puntos();

    public static void main(String[] args) {
        int opcion = 0;

        do {
            System.out.println("\n     APP DE ENTRENAMIENTO    ");
            System.out.println("1. Cardio");
            System.out.println("2. Fuerza");
            System.out.println("3. Relajación");
            System.out.println("4. Puntos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
                continue;
            }

            switch (opcion) {
                case 1: menuCardio(); break;
                case 2: menuFuerza(); break;
                case 3: menuRelajacion(); break;
                case 4: menuPuntos(); break;
                case 5: System.out.println("\n¡Hasta pronto!"); break;
                default: System.out.println("Opción no válida. Elige entre 1 y 5.");
            }

        } while (opcion != 5);
    }

    // ─── CARDIO ───────────────────────────────────────────
    static void menuCardio() {
        int op = 0;
        do {
            System.out.println("\n--- CARDIO ---");
            System.out.println("1. Iniciar carrera");
            System.out.println("2. Ver registro");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try { op = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Número no válido."); continue; }

            switch (op) {
                case 1: iniciarCarrera(); break;
                case 2:
                    if (cardioDAO.listarTodos().isEmpty()) {
                        System.out.println("No hay registros.");
                    } else {
                        cardioDAO.listarTodos().forEach(c -> System.out.println(c));
                    }
                    break;
                case 3: break;
                default: System.out.println("Opción no válida.");
            }
        } while (op != 3);
    }

    static void iniciarCarrera() {
        double distanciaTotal = 0.0;
        int segundos = 0;

        System.out.println("\n--- CARRERA EN CURSO ---");
        System.out.println("Escriba 0 y presione Enter para detenerse.");

        try {
            while (true) {
                distanciaTotal += 0.002 + (0.003 * rnd.nextDouble());
                segundos++;
                System.out.printf("\rDistancia: %.3f km | Tiempo: %d seg", distanciaTotal, segundos);

                if (System.in.available() > 0) {
                    String entrada = sc.nextLine();
                    if (entrada.equals("0")) {
                        System.out.println("\n\n--- ENTRENAMIENTO FINALIZADO ---");
                        break;
                    }
                }
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }

        String fecha = LocalDateTime.now().format(formato);
        int nota = rnd.nextInt(10) + 1;

        Cardio sesion = new Cardio(fecha, distanciaTotal, segundos, nota);
        cardioDAO.agregar(sesion);   // ← usa el DAO
        puntos.agregarCardio(sesion);

        System.out.println("Sesión guardada: " + sesion);
    }

    // ─── FUERZA ───────────────────────────────────────────
    static void menuFuerza() {
        int op = 0;
        do {
            System.out.println("\n--- FUERZA ---");
            System.out.println("1. Registrar ejercicio");
            System.out.println("2. Ver registro");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try { op = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Número no válido."); continue; }

            switch (op) {
                case 1:
                    System.out.print("Nombre del ejercicio: ");
                    String ejercicio = sc.nextLine();
                    int nota = rnd.nextInt(10) + 1;

                    Fuerza sesion = new Fuerza(ejercicio, nota);
                    fuerzaDAO.agregar(sesion);   // ← usa el DAO
                    puntos.agregarFuerza(sesion);

                    System.out.println("Guardado: " + sesion);
                    break;
                case 2:
                    if (fuerzaDAO.listarTodos().isEmpty()) {
                        System.out.println("No hay registros.");
                    } else {
                        fuerzaDAO.listarTodos().forEach(f -> System.out.println(f));
                    }
                    break;
                case 3: break;
                default: System.out.println("Opción no válida.");
            }
        } while (op != 3);
    }

    // ─── RELAJACIÓN ───────────────────────────────────────
    static void menuRelajacion() {
        int op = 0;
        do {
            System.out.println("\n--- RELAJACIÓN ---");
            System.out.println("1. Registrar ejercicio");
            System.out.println("2. Ver registro");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try { op = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Número no válido."); continue; }

            switch (op) {
                case 1:
                    System.out.print("Nombre del ejercicio: ");
                    String ejercicio = sc.nextLine();

                    Relajacion sesion = new Relajacion(ejercicio);
                    relajacionDAO.agregar(sesion);   // ← usa el DAO
                    puntos.agregarRelajacion(sesion);

                    System.out.println("Guardado: " + sesion);
                    break;
                case 2:
                    if (relajacionDAO.listarTodos().isEmpty()) {
                        System.out.println("No hay registros.");
                    } else {
                        relajacionDAO.listarTodos().forEach(r -> System.out.println(r));
                    }
                    break;
                case 3: break;
                default: System.out.println("Opción no válida.");
            }
        } while (op != 3);
    }

    // ─── PUNTOS ───────────────────────────────────────────
    static void menuPuntos() {
        System.out.println("\n--- PUNTOS ---");
        System.out.println(puntos);
    }
}
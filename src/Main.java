import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Selecciona almacenamiento:");
        System.out.println("1. Archivo de texto");
        System.out.println("2. MySQL");
        System.out.print("Opción: ");

        ReservaRepository repo = sc.nextLine().equals("1")
                ? new ReservaRepositoryFile()
                : new ReservaRepositoryMySQL();

        int opcion;
        do {
            System.out.println("\n--- MENÚ HOTEL ---");
            System.out.println("1. Agregar   2. Listar   3. Modificar   4. Eliminar   5. Sincronizar   0. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> {
                    System.out.print("ID: ");             int id  = Integer.parseInt(sc.nextLine());
                    System.out.print("Cliente: ");        String n  = sc.nextLine();
                    System.out.print("Fecha ingreso: ");  String fi = sc.nextLine();
                    System.out.print("Fecha salida: ");   String fs = sc.nextLine();
                    System.out.print("Habitación: ");     int hab = Integer.parseInt(sc.nextLine());
                    repo.guardar(new Reserva(id, n, fi, fs, hab));
                    System.out.println("✔ Reserva agregada.");
                }
                case 2 -> repo.buscarTodos().forEach(System.out::println);
                case 3 -> {
                    System.out.print("ID a modificar: "); int id  = Integer.parseInt(sc.nextLine());
                    System.out.print("Nuevo cliente: ");  String n  = sc.nextLine();
                    System.out.print("Nueva f.ingreso: ");String fi = sc.nextLine();
                    System.out.print("Nueva f.salida: "); String fs = sc.nextLine();
                    System.out.print("Nueva hab: ");      int hab = Integer.parseInt(sc.nextLine());
                    repo.actualizar(new Reserva(id, n, fi, fs, hab));
                    System.out.println("✔ Reserva modificada.");
                }
                case 4 -> {
                    System.out.print("ID a eliminar: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Reserva r = repo.buscarPorId(id);
                    if (r != null) { repo.eliminar(r); System.out.println("✔ Eliminada."); }
                    else System.out.println("No encontrada.");
                }
                case 5 -> {
                    System.out.println("Sincronizar:");
                    System.out.println("1. Archivo → MySQL");
                    System.out.println("2. MySQL → Archivo");
                    System.out.print("Opción: ");
                    String op = sc.nextLine();
                    ReservaRepositoryFile archivo = new ReservaRepositoryFile();
                    ReservaRepositoryMySQL mysql = new ReservaRepositoryMySQL();
                    List<Reserva> reservas;
                    if (op.equals("1")) {
                        reservas = archivo.buscarTodos();
                        reservas.forEach(mysql::guardar);
                    } else {
                        reservas = mysql.buscarTodos();
                        reservas.forEach(archivo::guardar);
                    }
                    System.out.println("Sincronizado (" + reservas.size() + " reservas)");
                }
            }
        } while (opcion != 0);

        System.out.println("Hasta luego.");
    }
}
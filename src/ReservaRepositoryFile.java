import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class ReservaRepositoryFile implements ReservaRepository {

    private final Path archivo = Path.of("reservas.txt");

    private void asegurarArchivo() {
        try {
            if (!Files.exists(archivo)) Files.createFile(archivo);
        } catch (IOException e) { e.printStackTrace(); }
    }

    private Reserva deLinea(String linea) {
        String[] p = linea.split(";");
        return new Reserva(Integer.parseInt(p[0]), p[1], p[2], p[3], Integer.parseInt(p[4]));
    }

    private String aLinea(Reserva r) {
        return r.getId() + ";" + r.getNombreCliente() + ";" + r.getFechaIngreso() + ";" + r.getFechaSalida() + ";" + r.getHabitacion();
    }

    @Override
    public Reserva buscarPorId(int id) {
        asegurarArchivo();
        try {
            return Files.lines(archivo).map(this::deLinea)
                    .filter(r -> r.getId() == id).findFirst().orElse(null);
        } catch (IOException e) { e.printStackTrace(); return null; }
    }

    @Override
    public List<Reserva> buscarTodos() {
        asegurarArchivo();
        try {
            return Files.lines(archivo).map(this::deLinea).toList();
        } catch (IOException e) { e.printStackTrace(); return List.of(); }
    }

    @Override
    public void guardar(Reserva reserva) {
        asegurarArchivo();
        try {
            Files.writeString(archivo, aLinea(reserva) + System.lineSeparator(), StandardOpenOption.APPEND);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @Override
    public void actualizar(Reserva reserva) {
        asegurarArchivo();
        try {
            List<String> lineas = Files.readAllLines(archivo);
            List<String> actualizadas = new ArrayList<>();
            for (String linea : lineas) {
                Reserva r = deLinea(linea);
                actualizadas.add(r.getId() == reserva.getId() ? aLinea(reserva) : linea);
            }
            Files.write(archivo, actualizadas);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @Override
    public void eliminar(Reserva reserva) {
        asegurarArchivo();
        try {
            List<String> lineas = Files.readAllLines(archivo);
            List<String> filtradas = new ArrayList<>();
            for (String linea : lineas) {
                if (deLinea(linea).getId() != reserva.getId()) filtradas.add(linea);
            }
            Files.write(archivo, filtradas);
        } catch (IOException e) { e.printStackTrace(); }
    }
}
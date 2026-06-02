import java.util.List;

public interface ReservaRepository {
    Reserva buscarPorId(int id);
    List<Reserva> buscarTodos();
    void guardar(Reserva reserva);
    void actualizar(Reserva reserva);
    void eliminar(Reserva reserva);
}
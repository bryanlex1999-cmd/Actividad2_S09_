import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaRepositoryMySQL implements ReservaRepository {

    private static final String URL  = "jdbc:mysql://127.0.0.1:3306/hotel_db";
    private static final String USER = "root";
    private static final String PASS = "root123";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    @Override
    public Reserva buscarPorId(int id) {
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM reservas WHERE id=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new Reserva(rs.getInt("id"), rs.getString("nombreCliente"),
                        rs.getString("fechaIngreso"), rs.getString("fechaSalida"), rs.getInt("habitacion"));
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Reserva> buscarTodos() {
        List<Reserva> lista = new ArrayList<>();
        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM reservas")) {
            while (rs.next())
                lista.add(new Reserva(rs.getInt("id"), rs.getString("nombreCliente"),
                        rs.getString("fechaIngreso"), rs.getString("fechaSalida"), rs.getInt("habitacion")));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    @Override
    public void guardar(Reserva r) {
        try (Connection con = conectar()) {
            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO reservas(id,nombreCliente,fechaIngreso,fechaSalida,habitacion) VALUES(?,?,?,?,?) ON DUPLICATE KEY UPDATE nombreCliente=?, fechaIngreso=?, fechaSalida=?, habitacion=?")) {
                ps.setInt(1, r.getId());
                ps.setString(2, r.getNombreCliente());
                ps.setString(3, r.getFechaIngreso());
                ps.setString(4, r.getFechaSalida());
                ps.setInt(5, r.getHabitacion());
                ps.setString(6, r.getNombreCliente());
                ps.setString(7, r.getFechaIngreso());
                ps.setString(8, r.getFechaSalida());
                ps.setInt(9, r.getHabitacion());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(Reserva r) {
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE reservas SET nombreCliente=?, fechaIngreso=?, fechaSalida=?, habitacion=? WHERE id=?")) {
            ps.setString(1, r.getNombreCliente());
            ps.setString(2, r.getFechaIngreso());
            ps.setString(3, r.getFechaSalida());
            ps.setInt(4, r.getHabitacion());
            ps.setInt(5, r.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void eliminar(Reserva r) {
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement("DELETE FROM reservas WHERE id=?")) {
            ps.setInt(1, r.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
public class Reserva {
    private int id;
    private String nombreCliente;
    private String fechaIngreso;
    private String fechaSalida;
    private int habitacion;

    Reserva(int id, String nombreCliente, String fechaIngreso, String fechaSalida, int habitacion) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.habitacion = habitacion;
    }

    public int getId() { return id; }
    public String getNombreCliente() { return nombreCliente; }
    public String getFechaIngreso() { return fechaIngreso; }
    public String getFechaSalida() { return fechaSalida; }
    public int getHabitacion() { return habitacion; }

    @Override
    public String toString() {
        return id + " | " + nombreCliente + " | " + fechaIngreso + " | " + fechaSalida + " | Hab:" + habitacion;
    }
}
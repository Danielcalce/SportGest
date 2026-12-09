package centrodeportivo;

import java.time.LocalDate;


public class CentroDeportivo {

    private String cliente;
    private String instalacion;
    private LocalDate fechaReserva;
    private int horaInicio;
    private int duracion;
    private double precio;
    

    public String getCliente() {
        return cliente;
    }

    public String getInstalacion() {
        return instalacion;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setInstalacion(String instalacion) {
        this.instalacion = instalacion;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "CentroDeportivo \t" + "Cliente = " + cliente + ", Instalacion = " + instalacion + ", Fecha Reserva = " + fechaReserva + ", Hora Inicio = " + horaInicio + ", Duracion = " + duracion + ", Precio = " + precio;
    }
    
    
}

package centrodeportivo;

public class Instalacion {

    private String nombre ; 
    private String tipoIns;
    private double precioHora;
    private boolean disponible;

    public String getNombre() {
        return nombre;
    }

    public String getTipoIns() {
        return tipoIns;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipoIns(String tipoIns) {
        this.tipoIns = tipoIns;
    }

    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String mostrarInformacion() {
        return "Instalacion:\t" + "Nombre = " + nombre + ", Tipo Instalacion = " + tipoIns + ", Precio por Hora = " + precioHora + ", Disponible = " + disponible;
    }

    public double calcularPrecio(int horas) {
        double precio = precioHora * horas;
        return precio;
        
    }

    public boolean cambiarDisponibilidad(boolean disponible) {
        if (disponible == true) {
            return false;
        } else {
            return true;
        }

    }

}

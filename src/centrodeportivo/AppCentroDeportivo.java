/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;

/**
 *
 * @author usumaniana
 */
public class AppCentroDeportivo {
    public static void main(String[] args){
        Instalacion i1 = new Instalacion();
        i1.setNombre("Futbol");
        i1.setTipoIns("Futbol");
        i1.setPrecioHora(10);
        i1.setDisponible(true);
        i1.mostrarInformacion();
        i1.cambiarDisponibilidad(false);
        
        
//        Instalacion i2 = new Instalacion();
//        i2.setNombre("Tenis");
//        i2.setTipoIns("Tenis");
//        i2.setPrecioHora(30);
//        i2.setDisponible(true);
//        System.out.println(i2);
//        
//        Instalacion i3 = new Instalacion();
//        i3.setNombre("Pàdel");
//        i3.setTipoIns("Pádel");
//        i3.setPrecioHora(25);
//        i3.setDisponible(true);
//        System.out.println(i3);
        
    }
}

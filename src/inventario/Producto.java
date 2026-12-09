/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/
package inventario;
//Clase Producto, en la que se tienen como atributos un nombre, una existencia, y un precio
public class Producto implements java.io.Serializable {
    private String nombre;
    private int existencia;
    private double precio;
    private String imagen;

    public Producto(String nombre, int existencia, double precio, String imagen) {
        this.nombre = nombre;
        this.existencia = existencia;
        this.precio = precio;
        this.imagen = imagen;
    }
    public Producto(){
    
    };

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
    
    
    
    
}

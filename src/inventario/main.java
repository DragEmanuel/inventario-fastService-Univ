/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/
package inventario;

import javax.swing.SwingUtilities;

//Clase main o principal, muestra la primera intefaz la cual es la de escojer entre admin o usuario
public class main {
    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Metodos().gestionarCarritoAlIniciar();
                InterfazAdmiUsu menu = new InterfazAdmiUsu();
                menu.setVisible(true);
            }
        });
    }
    
}

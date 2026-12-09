/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz en la que se escoge entre "Administrador" o "Usuario"
package inventario;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

public class InterfazAdmiUsu extends JFrame {
    public JPanel panel;
    public Image imagen;
    public URL fondo;
    public JLabel usuario;
    public JLabel admi;
    private JButton opcion;
    private JButton opcion2;
    private ActionListener oyente;
    public Metodos metodo = new Metodos();
    public URL iconoUser;
    public URL iconoAdmin;
    
    //Constructor de la interfaz
    public InterfazAdmiUsu (){
        //Se establecen los atributos de la ventana 
       this.setSize(850,650);   //Tamañaño de la ventana 
       this.setMinimumSize(new Dimension(700,520));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       setTitle("INGRESAR");    //Titulo de la ventana
       inicializar();       //Inicializar los complementos de la ventana
       setDefaultCloseOperation(EXIT_ON_CLOSE); //Al salir de la ventana el programa se cierra
       //Se establece el fondo de de la ventna
       fondo=ResourceLoader.resource("fondo.jpg"); 
       imagen=new ImageIcon(fondo).getImage();
       Container contenedor=getContentPane();
       contenedor.add(panel);
       ajustarDiseno();
       this.addComponentListener(new ComponentAdapter() {
           @Override
           public void componentResized(ComponentEvent event) {
               ajustarDiseno();
           }
       });
    }
    
    //Metodo que inicializa los componentes de la ventana
    public void inicializar(){
        iniciaPanel();
        Etiqueta();
        Boton();
    }
    
    //Metodo que inicializa el panel de la ventana
    private void iniciaPanel(){
        //Se crea un metodo abstracto para añadir la imagen de fondo al panel
        panel = new JPanel(){
             @Override
             public void paintComponent(Graphics g){
                g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
             }
        };
        this.getContentPane().add(panel);
        panel.setLayout(null);
    }
    
    //Metodo que inicializa las etiquetas de texto
    public void Etiqueta(){
        //Se crea la Etiqueta "Usuario" con sus atributos (posicion, tamaño, color, fuente)
        usuario= new JLabel("Usuario");
        usuario.setBounds(495, 365, 250, 100); // para mover el lugar donde aparezca la etiqueta
        usuario.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        usuario.setFont(new Font("Tw Cen MT",Font.BOLD,20)); //tipo de letra y tamaño
        panel.add(usuario);
     //Se crea la Etiqueta "Administrador" con sus atributos (posicion, tamaño, color, fuente)
        admi= new JLabel("Administrador",SwingConstants.LEFT);
        admi.setBounds(210, 365, 250, 100); // para mover el lugar donde aparezca la etiqueta
        admi.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        admi.setFont(new Font("Tw Cen MT",Font.BOLD,20)); //tipo de letra y tamaño
        panel.add(admi);
    }
    
    //Metodo que inicializa los botones de la interfaz
    private void Boton(){
        //Se crea el boton con la imagen del administrador, con sus atributos (tamaño, posicion, imagen) 
        opcion = new JButton();
        opcion.setBounds(200, 250, 140, 140);
//-----------------------------------------        
        iconoAdmin = ResourceLoader.resource("usuario.jpg");
        ImageIcon ventana10 = new ImageIcon(iconoAdmin);
        
        /*ImageIcon ventana10 = new ImageIcon("/imagenes/admin.jpg");
        */
//----------------------------------------------        
        opcion.setIcon(new ImageIcon(ventana10.getImage().getScaledInstance(opcion.getWidth(), opcion.getHeight(),Image.SCALE_SMOOTH)));
        panel.add(opcion);
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                //Al clickear el boton se abre la interfaz del administrador, es decir
                //la intefaz en la que se tiene que poner el nombre de administrador y su contraseña
                InterfazAdministrador k1= new InterfazAdministrador();
                k1.setVisible(true);
                dispose();
            }
        };
        opcion.addActionListener(oyente);
        //Se crea el boton con la imagen del usuario, con sus atributos (tamaño, posicion, imagen) 
        opcion2 = new JButton();
        opcion2.setBounds(450, 250, 140, 140);
//---------------------------        
        iconoUser = ResourceLoader.resource("usuario.jpg");
        ImageIcon ventana12 = new ImageIcon(iconoUser);
//----------------------------        
        opcion2.setIcon(new ImageIcon(ventana12.getImage().getScaledInstance(opcion2.getWidth(), opcion2.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(opcion2);
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                //Al clickear el botón se abre la interfaz del usuario, es decir
                //la interfaz del menú de la tienda
                InterfazMenuUsuario k2= new InterfazMenuUsuario();
                k2.setVisible(true);
                dispose();
            }
        };
        opcion2.addActionListener(oyente);
    }

    private void ajustarDiseno() {
        int width = getWidth();
        int height = getHeight();
        int centerX = width / 2;
        int top = Math.max(170, height / 3);
        int distance = Math.min(220, width / 4);
        opcion.setBounds(centerX - distance - 70, top, 140, 140);
        opcion2.setBounds(centerX + distance - 70, top, 140, 140);
        admi.setBounds(centerX - distance - 70, top + 145, 170, 35);
        admi.setHorizontalAlignment(SwingConstants.CENTER);
        usuario.setBounds(centerX + distance - 70, top + 145, 140, 35);
        usuario.setHorizontalAlignment(SwingConstants.CENTER);
        panel.revalidate();
        panel.repaint();
    }
}

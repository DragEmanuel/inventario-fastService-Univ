/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz que muestra el menu de la tienda al usuario
package inventario;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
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


public class InterfazMenuUsuario extends JFrame{
    public JPanel panel;
    public Image imagen;
    public URL fondo;
    public JLabel tienda;    
    public JLabel salir;
    public JLabel regresar;
    public JLabel mensaje;
    public JLabel presentacion;
    private JButton ventana2;
    private JButton ventana5;
    private JButton ventana6;
    private ActionListener oyente;
    
    //Constructor de la interfaz
    public InterfazMenuUsuario (){
        //Se establecen los atributos de la ventana 
       this.setSize(825,540);//Tamañaño de la ventana 
       this.setMinimumSize(new Dimension(700,520));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       setTitle("Menu de Tienda"); //Titulo de la ventana
       inicializar();//Se inicializan los componentes
       setDefaultCloseOperation(EXIT_ON_CLOSE); //Al cerrar la ventna se cierra el programa
       //Se establece la imagen de fondo de la interfaz
       fondo=ResourceLoader.resource("fondoprincipal.jpg");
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
        //Se crea las Etiquetas con sus atributos (posicion, tamaño, color, fuente)
        //Y se añaden al panel
        presentacion= new JLabel("Fast Service. ®");
        presentacion.setBounds(170, 30, 1500, 100); // para mover el lugar donde aparezca la etiqueta
        presentacion.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        presentacion.setFont(new Font("Tw Cen MT",Font.BOLD,65)); //tipo de letra y tamaño
        panel.add(presentacion);
        
        tienda= new JLabel("Entrar a la Tienda",SwingConstants.LEFT);
        tienda.setBounds(100, 280, 250, 100); // para mover el lugar donde aparezca la etiqueta
        tienda.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        tienda.setFont(new Font("Tw Cen MT",Font.BOLD,20)); //tipo de letra y tamaño
        panel.add(tienda);
        
        salir= new JLabel("Salir",SwingConstants.LEFT);
        salir.setBounds(400, 280, 250, 100); // para mover el lugar donde aparezca la etiqueta
        salir.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        salir.setFont(new Font("Tw Cen MT",Font.BOLD,20)); //tipo de letra y tamaño
        panel.add(salir);

        regresar= new JLabel("Regresar",SwingConstants.LEFT);
        regresar.setBounds(650, 280, 250, 100);
        regresar.setForeground(Color.GRAY);
        regresar.setFont(new Font("Tw Cen MT",Font.BOLD,20));
        panel.add(regresar);
        
        mensaje= new JLabel("#QUEDATE EN CASA",SwingConstants.LEFT);
        mensaje.setBounds(1130, 620, 250, 100); // para mover el lugar donde aparezca la etiqueta
        mensaje.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        mensaje.setFont(new Font("Tw Cen MT",Font.BOLD,20)); //tipo de letra y tamaño
        panel.add(mensaje);
        
    }
    //Metodo que inicializa los botones de la interfaz
    private void Boton(){
        //Se crean los botones con sus atributos (tamaño, posicion, imagen) 
        //Y se añaden al panel
        ventana2 = new JButton();
        ventana2.setBounds(100, 170, 140, 140);
        ImageIcon ventana12 = ResourceLoader.icon("icono22.jpg");
        ventana2.setIcon(new ImageIcon(ventana12.getImage().getScaledInstance(ventana2.getWidth(), ventana2.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(ventana2);
         
        ventana5 = new JButton();
        ventana5.setBounds(350, 170, 140, 140);
        ImageIcon ventana15 = ResourceLoader.icon("salir.jpg");
        ventana5.setIcon(new ImageIcon(ventana15.getImage().getScaledInstance(ventana5.getWidth(), ventana5.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(ventana5);

        ventana6 = new JButton();
        ventana6.setBounds(600, 170, 140, 140);
        ImageIcon ventana16 = ResourceLoader.icon("regresar.png");
        ventana6.setIcon(new ImageIcon(ventana16.getImage().getScaledInstance(ventana6.getWidth(), ventana6.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(ventana6);
        
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                //Segun sea el botón cliickeado realiza diferentes acciones
                if (e.getSource() == ventana2){
                    //Se muestra la interfaz de Compras
                    InterfazTienda tienda=new InterfazTienda();
                    tienda.setVisible(true);
                    dispose();
                }
                if (e.getSource() == ventana5){
                    //Cierra la ventana
                    dispose();
                }
                if (e.getSource() == ventana6){
                    //Regresa a la pantalla de eleccion entre administrador y usuario
                    InterfazAdmiUsu inicio = new InterfazAdmiUsu();
                    inicio.setVisible(true);
                    dispose();
                }
                        
            }
        };
        ventana2.addActionListener(oyente);
        ventana5.addActionListener(oyente);
        ventana6.addActionListener(oyente);
    }

    private void ajustarDiseno() {
        int width = getWidth();
        int height = getHeight();
        int top = Math.max(150, height / 3);
        int spacing = Math.min(190, width / 4);
        int centerX = width / 2;

        if (presentacion != null) {
            presentacion.setBounds(40, 20, Math.max(400, width - 80), 90);
            presentacion.setHorizontalAlignment(SwingConstants.CENTER);
        }
        if (ventana2 != null) {
            ventana2.setBounds(centerX - spacing - 70, top, 140, 140);
        }
        if (ventana5 != null) {
            ventana5.setBounds(centerX - 70, top, 140, 140);
        }
        if (ventana6 != null) {
            ventana6.setBounds(centerX + spacing - 70, top, 140, 140);
        }
        if (tienda != null) {
            tienda.setBounds(centerX - spacing - 70, top + 145, 180, 35);
            tienda.setHorizontalAlignment(SwingConstants.CENTER);
        }
        if (salir != null) {
            salir.setBounds(centerX - 70, top + 145, 140, 35);
            salir.setHorizontalAlignment(SwingConstants.CENTER);
        }
        if (regresar != null) {
            regresar.setBounds(centerX + spacing - 70, top + 145, 140, 35);
            regresar.setHorizontalAlignment(SwingConstants.CENTER);
        }
        if (mensaje != null) {
            mensaje.setBounds(Math.max(width - 260, 500), Math.max(height - 120, 400), 250, 50);
        }
        panel.revalidate();
        panel.repaint();
    }
    
}

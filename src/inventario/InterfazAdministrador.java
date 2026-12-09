/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz del Administrador, en la que se pide el nombre del administrador y la contraseñas del mismo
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.util.Properties;



public final class InterfazAdministrador extends JFrame {
    public JPanel panel;
    public Image imagen;
    public URL fondo;
    public JLabel etiqueta2;
    public JLabel presentacion;
    public JLabel presentacion2;
    private JTextField usuario;
    private JPasswordField contra;
    private JButton ventana;
    private JButton ventana1;
    private JButton mostrarContrasena;
    private char caracterOculto;
    private ActionListener oyente;
    
    //Constructor de la interfaz
    public InterfazAdministrador(){
        //Se establecen los atributos de la ventana 
       this.setSize(440,600);   //Tamañaño de la ventana 
       this.setMinimumSize(new Dimension(440,560));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       setTitle("Administrador"); //Titulo de la ventana
       inicializar();       //Inicializar los complementos de la ventana
       setDefaultCloseOperation(EXIT_ON_CLOSE);//Al salir de la ventana el programa se cierra
       //Se establece el fondo de de la ventna
       fondo=ResourceLoader.resource("fondoelegir.jpg");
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
        Cajas();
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
    
    public void Etiqueta(){
        //Se crean las etiquetas con sus atributos (posicion, tamaño, color, fuente)
        presentacion= new JLabel("USUARIO");
        presentacion.setBounds(60, 210, 100, 100); // para mover el lugar donde aparezca la etiqueta
        presentacion.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        presentacion.setFont(new Font("Tw Cen MT",Font.BOLD,13)); //tipo de letra y tamaño
        panel.add(presentacion);
        
        presentacion2= new JLabel("CONTRASEÑA");
        presentacion2.setBounds(40, 250, 200, 100); // para mover el lugar donde aparezca la etiqueta
        presentacion2.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        presentacion2.setFont(new Font("Tw Cen MT",Font.BOLD,13)); //tipo de letra y tamaño
        panel.add(presentacion2);
        
        ImageIcon mapa2 = ResourceLoader.icon("admin.jpg");
        etiqueta2 = new JLabel(mapa2);
        etiqueta2.setBounds(160, 100, 100, 100);
        etiqueta2.setIcon(new ImageIcon(mapa2.getImage().getScaledInstance(etiqueta2.getWidth(),etiqueta2.getHeight(),Image.SCALE_SMOOTH)));
        panel.add(etiqueta2); 
    }
    
    //Metodo que inicializa las cajas de texto
    public void  Cajas(){
        //Se crean las cajas de texto con su tamaño,posicion y se añaden al pane        
        usuario=new JTextField();
        usuario.setBounds(150, 252, 125, 18);
        contra=new JPasswordField();
        caracterOculto = '*';
        contra.setEchoChar(caracterOculto);
        contra.setBounds(150, 290, 125, 18);
        //Las cajas de texto se añaden al penel
        panel.add(contra);
        panel.add(usuario);
    
    }
    
    //Metodo que inicializa los botones de la interfaz
    private void Boton(){
        //Se crean los botones con sus atributos como tamaño, posición o el texto que traen
        ventana = new JButton();
        ventana.setBounds(140, 350, 120, 30);
        ventana.setText("Ingresar");
        panel.add(ventana);

        mostrarContrasena = new JButton("Mostrar");
        mostrarContrasena.setFocusable(false);
        panel.add(mostrarContrasena);
        mostrarContrasena.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean visible = contra.getEchoChar() != 0;
                contra.setEchoChar(visible ? (char) 0 : caracterOculto);
                mostrarContrasena.setText(visible ? "Ocultar" : "Mostrar");
            }
        });
        
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                //Al clickear el boton se verifica que el nombre y la contraseña sean validos
                Properties config = AppConfig.load();
                String configuredUser = config.getProperty("admin.username", "admin");
                String configuredPassword = config.getProperty("admin.password", "1234");
                if(usuario.getText().equals(configuredUser)
                        && new String(contra.getPassword()).equals(configuredPassword)){
                    Inventario inventario=new Inventario();
                    inventario.setVisible(true);
                    dispose();
                }
                //Sino se muestra un mensaje de error
                else{
                    JOptionPane.showMessageDialog(null,"USUARIO O CONTRASEÑA INCORRECTA");
                }
                
            }
        };
        ventana.addActionListener(oyente);
        
        //Se crea el botón de "Regresar"
        ventana1 = new JButton();
        ventana1.setBounds(1, 1, 120, 30);
        ventana1.setText("← Regresar");
        ventana1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(ventana1);
        
        
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
                    InterfazAdmiUsu interfaz= new InterfazAdmiUsu();
                    //Se abre la ventna para elegir entre administrador o usuario
                    interfaz.setVisible(true);
                    dispose();
                }
        };
        ventana1.addActionListener(oyente);
    }

    private void ajustarDiseno() {
        int width = getWidth();
        int height = getHeight();
        int centerX = width / 2;
        int top = Math.max(95, height / 6);

        if (etiqueta2 != null) {
            etiqueta2.setBounds(centerX - 55, top, 110, 110);
        }
        if (presentacion != null) {
            presentacion.setBounds(centerX - 150, top + 135, 100, 30);
        }
        if (usuario != null) {
            usuario.setBounds(centerX - 35, top + 140, 215, 28);
        }
        if (presentacion2 != null) {
            presentacion2.setBounds(centerX - 150, top + 175, 100, 30);
        }
        if (contra != null) {
            contra.setBounds(centerX - 35, top + 180, 135, 28);
        }
        if (mostrarContrasena != null) {
            mostrarContrasena.setBounds(centerX + 108, top + 180, 82, 28);
        }
        if (ventana != null) {
            ventana.setBounds(centerX - 60, top + 230, 120, 32);
        }
        if (ventana1 != null) {
            ventana1.setBounds(10, 10, 130, 32);
        }
        panel.revalidate();
        panel.repaint();
    }
    
}

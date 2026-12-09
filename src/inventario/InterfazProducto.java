/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz que muestra el producto a comprar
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
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

public class InterfazProducto extends JFrame {
    public JPanel panel;
    public Image imagen;
    public URL fondo;
     public JLabel presentacion;
    public JLabel mensaje;
    private JLabel eti_pagar;
    private JButton regresar;
    private JButton comprar;
    private JButton pagar;
    private ActionListener oyente;
    private String nombre;   
    public JLabel info;
    public Producto producto;
    public JSpinner lista;
    private JLabel etiquetaProducto;
    private JTextArea area;
    //Se crea un objeto de la clase "Metodos" para usar los metodos de dicha clase
    Metodos metodo = new Metodos();
        
    //Constructor de la interfaz
     public InterfazProducto(String nombre){
         //Se establecen los atributos de la ventana (Tamaño, Titulo)
       this.setSize(1155,756);
       this.setMinimumSize(new Dimension(900,650));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       this.nombre = nombre;
       setTitle("Producto");
       //Se inicializan los elementos de la ventana
       inicializar();
       setDefaultCloseOperation(EXIT_ON_CLOSE);//Al salir de la ventana el programa se cierra
       //Se establece el fondo de de la ventna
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
       //Se guarda la informacion del producto en un objeto de tipo producto
        metodo.leer();
        producto = new Producto();
        producto = metodo.Info(nombre);
        iniciaPanel();
        Etiqueta();
        colocarlistadespegable();
        botones();
        areatexto(); 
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
        presentacion= new JLabel(" Fast Service ");
        presentacion.setBounds(350, 30, 1500, 100); // para mover el lugar donde aparezca la etiqueta
        presentacion.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        presentacion.setFont(new Font("Tw Cen MT",Font.BOLD,65)); //tipo de letra y tamaño
        panel.add(presentacion);
        
        mensaje= new JLabel("#QUEDATE EN CASA",SwingConstants.LEFT);
        mensaje.setBounds(900, 620, 250, 100); // para mover el lugar donde aparezca la etiqueta
        mensaje.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        mensaje.setFont(new Font("Tw Cen MT",Font.BOLD,20)); //tipo de letra y tamaño
        panel.add(mensaje);
        
        eti_pagar= new JLabel("Resumen del carrito");
        eti_pagar.setBounds(990, 250, 180, 30);
        eti_pagar.setForeground(new Color(70,75,80));
        eti_pagar.setHorizontalAlignment(SwingConstants.CENTER);
        eti_pagar.setFont(new Font("Segoe UI",Font.PLAIN,14));
        eti_pagar.setOpaque(false);
        panel.add(eti_pagar);
        
        ImageIcon mapa1 = ResourceLoader.icon(producto.getImagen());
        etiquetaProducto = new JLabel(mapa1);
        etiquetaProducto.setBounds(100, 180, 300, 300);
        etiquetaProducto.setIcon(new ImageIcon(mapa1.getImage().getScaledInstance(etiquetaProducto.getWidth(),etiquetaProducto.getHeight(),Image.SCALE_SMOOTH)));
        panel.add(etiquetaProducto);
     }
     
     //Metodo que inicializa una lista desplegable
     private void colocarlistadespegable(){
         //Se crea la lista con el numero de articulos a comprar
         //con sus atributos (tamaño, posición, color del fondo)
        int stockDisponible = Math.max(0, producto.getExistencia());
        int cantidadInicial = stockDisponible > 0 ? 1 : 0;
        lista = new JSpinner(new SpinnerNumberModel(cantidadInicial, 0, stockDisponible, 1));
        lista.setEnabled(stockDisponible > 0);
        lista.setBounds(100, 500, 300, 30);
        //Se añade al panel
        panel.add(lista);
        
    }
     
     //Metodo que inicializa los botones de la interfaz
     private void botones(){
         //Se crean los botones con sus atributos (tamaño, posicion, imagen) 
        comprar = new JButton();
        comprar.setBounds(400, 500, 220, 42);
        comprar.setText("Añadir al carrito");
        comprar.setFont(new Font("Segoe UI",Font.BOLD,16));
        comprar.setForeground(Color.WHITE);
        comprar.setBackground(new Color(30, 145, 200));
        comprar.setOpaque(true);
        comprar.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
        comprar.setFocusPainted(false);
        comprar.setEnabled(producto.getExistencia() > 0);
        panel.add(comprar);
        
        pagar = new JButton("Ir a pagar");
        pagar.setBounds(1000, 150, 180, 55);
        pagar.setFont(new Font("Segoe UI",Font.BOLD,18));
        pagar.setForeground(Color.WHITE);
        pagar.setBackground(new Color(30,145,200));
        pagar.setOpaque(true);
        pagar.setBorder(BorderFactory.createEmptyBorder(10,18,10,18));
        pagar.setFocusPainted(false);
        pagar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        panel.add(pagar);
        
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Se abre la interfaz del ticket
                 InterfazPagar interfaz= new InterfazPagar();
                    interfaz.setVisible(true);
                    dispose();
                }
            };
        pagar.addActionListener(oyente);
        
        regresar = new JButton("← Regresar");
        regresar.setBounds(1, 1, 180, 70);
        regresar.setFont(new Font("Segoe UI",Font.BOLD,16));
        regresar.setForeground(Color.WHITE);
        regresar.setBackground(new Color(30,145,200));
        regresar.setOpaque(true);
        regresar.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
        regresar.setFocusPainted(false);
        panel.add(regresar);
        
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Segun sea el boton clickeado se realizan las acciones: 
                if(e.getSource() == regresar){
                    //Se abre la interfaz de los productos a comprar
                    InterfazTienda interfaz= new InterfazTienda();
                    interfaz.setVisible(true);
                    dispose();
                }
                if(e.getSource() == comprar){
                    //La cantidad seleccionada se valida con las existencias actuales del producto
                    int cantidad = ((Integer) lista.getValue()).intValue();
                    producto = metodo.Info(nombre);
                    if (producto == null) {
                        JOptionPane.showMessageDialog(InterfazProducto.this, "No se encontró el producto seleccionado.");
                    } else if (cantidad < 1 || cantidad > producto.getExistencia()) {
                        JOptionPane.showMessageDialog(InterfazProducto.this, "Lo sentimos, no hay existencias suficientes.");
                    } else if (metodo.guarda_en_ticket(producto, cantidad)) {
                        JOptionPane.showMessageDialog(
                            InterfazProducto.this,
                            "Se añadieron " + cantidad + " unidades de " + producto.getNombre() + " al carrito."
                        );
                    }
                }
            }
        };
        regresar.addActionListener(oyente);
        comprar.addActionListener(oyente);
     }
    
     //Se inicializa un area de texto
     private void areatexto(){
         //Se lee la informacion del producto
         metodo.leer();
         //Se crea el area de texto con sus atributos
         area = new JTextArea();
         area.setBounds(450, 180, 500, 300);
         area.setBackground(Color.WHITE);
         //Se establece el texto a mostrar
         area.setText("Nombre del Producto:"+producto.getNombre()+"\n\n Existencia en almacen:"+ producto.getExistencia()
            +"\n\n Precio: $" + Metodos.formatMoney(producto.getPrecio()));
         area.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
         area.setFont(new Font("Tw Cen MT",Font.BOLD,25)); //tipo de letra y tamaño
         panel.add(area);
       
     }

     private void ajustarDiseno(){
         if (panel == null) {
             return;
         }
         int width = getWidth();
         int height = getHeight();
         int imageWidth = Math.min(300, Math.max(220, width / 4));
         int imageHeight = Math.min(300, Math.max(220, height / 3));
         int left = Math.max(40, width / 12);
         int contentTop = Math.max(150, height / 5);

         if (presentacion != null) {
             presentacion.setBounds(250, 20, Math.max(400, width - 500), 100);
             presentacion.setHorizontalAlignment(SwingConstants.CENTER);
         }
         if (etiquetaProducto != null) {
             etiquetaProducto.setBounds(left, contentTop, imageWidth, imageHeight);
         }
         if (area != null) {
             int areaLeft = left + imageWidth + 40;
             int areaWidth = Math.max(280, width - areaLeft - 170);
             area.setBounds(areaLeft, contentTop, areaWidth, imageHeight);
         }
         if (lista != null) {
             int controlsTop = contentTop + imageHeight + 25;
             lista.setBounds(left, controlsTop, Math.min(300, width / 4), 32);
         }
         if (comprar != null) {
             int controlsTop = contentTop + imageHeight + 20;
             int buyLeft = left + Math.min(300, width / 4) + 20;
             comprar.setBounds(buyLeft, controlsTop, 220, 42);
         }
         if (pagar != null) {
             pagar.setBounds(Math.max(width - 220, 700), 150, 180, 55);
         }
         if (eti_pagar != null) {
             eti_pagar.setBounds(Math.max(width - 220, 700), 210, 180, 30);
         }
         if (mensaje != null) {
             mensaje.setBounds(Math.max(width - 260, 700), Math.max(height - 130, 520), 250, 50);
         }
         if (regresar != null) {
             regresar.setBounds(1, 1, 180, 70);
         }
         panel.revalidate();
         panel.repaint();
     }
}

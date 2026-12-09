/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz que muestran los productos que se pueden comprar
package inventario;

import java.awt.Color;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.BorderFactory;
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

public class InterfazTienda extends JFrame {
    public JPanel panel;
    public Image imagen;
    public URL fondo;
    public JLabel tienda;
    private JButton producto;
    private JButton producto2;
    private JButton producto3;
    private JButton producto4;
    private JButton producto5;
    private JButton producto6;
    private JButton producto7;
    private JButton producto8;
    private JButton producto9;
    private JButton producto10;
    private JButton comprar;
    private JButton comprar2;
    private JButton comprar3_atun;
    private JButton comprar4_agua;
    private JButton comprar5_arroz;
    private JButton comprar6_pan;
    private JButton comprar7_azucar;
    private JButton comprar8_papel;
    private JButton comprar9_cloro;
    private JButton comprar10_leche;
    private JButton ventana1;
    private JButton botonPagar;
    private JButton salirApp;
    private JButton menu;
    private ActionListener oyente;
    private JLabel eti_pagar;
    
    //Constructor de la interfaz
   public InterfazTienda(){
       //Se establecen los atributos de la ventana (tamaño, titulo)
       this.setSize(1280,720);
       this.setMinimumSize(new Dimension(1000,680));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       setTitle("Compras");
       inicializar();//Se inicializan los atributos de la ventana
       setDefaultCloseOperation(EXIT_ON_CLOSE);
       //Se  establece la imagen de fondo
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
   
   //Metodo que inicializa las componentes de la ventana
    public void inicializar(){
        iniciaPanel();
        Etiqueta();
        Boton();
    }
    
    //Metodo que inicializa el panel
    private void iniciaPanel(){
        //Se crea el panel
        panel = new JPanel(){
            //Se crea un metodo abstracto para añadir la imagen de fondo al panel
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
        //Se crea la etiqueta "tienda" con sus atributos (posicion, tamaño, color, fuente)
        tienda= new JLabel("Tienda",SwingConstants.LEFT);
        tienda.setBounds(50, 25, 400, 100); // para mover el lugar donde aparezca la etiqueta
        tienda.setForeground(Color.GRAY); // le da color al componente en este caso es la letra 
        tienda.setFont(new Font("Tw Cen MT",Font.BOLD,50)); //tipo de letra y tamaño
        eti_pagar= new JLabel("Productos en el carrito");
        eti_pagar.setBounds(1190, 550, 180, 40);
        eti_pagar.setForeground(new Color(70,75,80));
        eti_pagar.setHorizontalAlignment(SwingConstants.CENTER);
        eti_pagar.setFont(new Font("Segoe UI",Font.PLAIN,14));
        eti_pagar.setOpaque(false);
        eti_pagar.setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
        //Se añade al panel
        panel.add(tienda);
        panel.add(eti_pagar);
    }
    
    //Metodo que inicializa los botones de la interfaz
    private void Boton() {       
        //Se crean los botones con sus atributos (tamaño, posicion, imagen) 
        //Y se añaden al panel
        producto = new JButton();
        producto.setBounds(100, 150, 180, 180);
        ImageIcon producto11 = ResourceLoader.icon("frijol1.jpg");
        producto.setIcon(new ImageIcon(producto11.getImage().getScaledInstance(producto.getWidth(),producto.getHeight(),Image.SCALE_SMOOTH)));
        panel.add(producto);
 
        producto2 = new JButton();
        producto2.setBounds(900, 150, 180, 180);
        ImageIcon producto22 = ResourceLoader.icon("arroz.jpg");
        producto2.setIcon(new ImageIcon(producto22.getImage().getScaledInstance(producto2.getWidth(), producto2.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto2);
        
        producto3 = new JButton();
        producto3.setBounds(100, 400, 180, 180);
        ImageIcon producto33 = ResourceLoader.icon("producto3.jpg");
        producto3.setIcon(new ImageIcon(producto33.getImage().getScaledInstance(producto3.getWidth(),producto3.getHeight(),Image.SCALE_SMOOTH)));
        panel.add(producto3);
 
        producto4 = new JButton();
        producto4.setBounds(900, 400, 180, 180);
        ImageIcon producto44 = ResourceLoader.icon("leche.jpg");
        producto4.setIcon(new ImageIcon(producto44.getImage().getScaledInstance(producto4.getWidth(), producto4.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto4);
        
        producto5 = new JButton();
        producto5.setBounds(300, 150, 180, 180);
        ImageIcon producto45 = ResourceLoader.icon("aceite.jpg");
        producto5.setIcon(new ImageIcon(producto45.getImage().getScaledInstance(producto5.getWidth(), producto5.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto5);
        
        producto6 = new JButton();
        producto6.setBounds(300, 400, 180, 180);
        ImageIcon producto46 = ResourceLoader.icon("azucar.jpg");
        producto6.setIcon(new ImageIcon(producto46.getImage().getScaledInstance(producto6.getWidth(), producto6.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto6);
        
        producto7 = new JButton();
        producto7.setBounds(500, 150, 180, 180);
        ImageIcon producto47 = ResourceLoader.icon("atun.jpg");
        producto7.setIcon(new ImageIcon(producto47.getImage().getScaledInstance(producto7.getWidth(), producto7.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto7);
        
        producto8 = new JButton();
        producto8.setBounds(500, 400, 180, 180);
        ImageIcon producto48 = ResourceLoader.icon("rollo.jpg");
        producto8.setIcon(new ImageIcon(producto48.getImage().getScaledInstance(producto8.getWidth(), producto8.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto8);
        
        producto9 = new JButton();
        producto9.setBounds(700, 150, 180, 180);
        ImageIcon producto49 = ResourceLoader.icon("garrafon.jpg");
        producto9.setIcon(new ImageIcon(producto49.getImage().getScaledInstance(producto9.getWidth(), producto9.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto9);
        
        producto10 = new JButton();
        producto10.setBounds(700, 400, 180, 180);
        ImageIcon producto50 = ResourceLoader.icon("cloro.png");
        producto10.setIcon(new ImageIcon(producto50.getImage().getScaledInstance(producto10.getWidth(), producto10.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(producto10);
        
        comprar = new JButton();
        comprar.setBounds(100, 340, 180, 40);
        ImageIcon compra = ResourceLoader.icon("compra.jpg");
        comprar.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar.getWidth(), comprar.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar);
        
        comprar2 = new JButton();
        comprar2.setBounds(300, 340, 180, 40);
        comprar2.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar2.getWidth(), comprar2.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar2);
        
        comprar3_atun = new JButton();
        comprar3_atun.setBounds(500, 340, 180, 40);
        comprar3_atun.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar3_atun.getWidth(), comprar3_atun.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar3_atun);
        
        comprar4_agua = new JButton();
        comprar4_agua.setBounds(700, 340, 180, 40);
        comprar4_agua.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar4_agua.getWidth(), comprar4_agua.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar4_agua);
        
        comprar5_arroz = new JButton();
        comprar5_arroz.setBounds(900, 340, 180, 40);
        comprar5_arroz.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar5_arroz.getWidth(), comprar5_arroz.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar5_arroz);
        
        comprar6_pan = new JButton();
        comprar6_pan.setBounds(100, 590, 180, 40);
        comprar6_pan.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar6_pan.getWidth(), comprar6_pan.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar6_pan);
        
        comprar7_azucar = new JButton();
        comprar7_azucar.setBounds(300, 590, 180, 40);
        comprar7_azucar.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar7_azucar.getWidth(), comprar7_azucar.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar7_azucar);
        
        comprar8_papel = new JButton();
        comprar8_papel.setBounds(500, 590, 180, 40);
        comprar8_papel.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar8_papel.getWidth(), comprar8_papel.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar8_papel);
        
        comprar9_cloro = new JButton();
        comprar9_cloro.setBounds(700, 590, 180, 40);
        comprar9_cloro.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar9_cloro.getWidth(), comprar9_cloro.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar9_cloro);
        
        comprar10_leche = new JButton();
        comprar10_leche.setBounds(900, 590, 180, 40);
        comprar10_leche.setIcon(new ImageIcon(compra.getImage().getScaledInstance(comprar10_leche.getWidth(), comprar10_leche.getHeight(), Image.SCALE_SMOOTH)));
        panel.add(comprar10_leche);
        
        botonPagar = new JButton("Ir a pagar");
        botonPagar.setBounds(1200, 450, 180, 55);
        botonPagar.setFont(new Font("Segoe UI",Font.BOLD,18));
        botonPagar.setForeground(Color.WHITE);
        botonPagar.setBackground(new Color(30,145,200));
        botonPagar.setOpaque(true);
        botonPagar.setBorder(BorderFactory.createEmptyBorder(10,18,10,18));
        botonPagar.setFocusPainted(false);
        botonPagar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(botonPagar);
        
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente=new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = null;
                //Segun sea el botón clickeado
                //Se guarda el nombre del producto a comprar
                 if(e.getSource() == botonPagar){
                    //Se muestra la interfaz de Pagar
                    InterfazPagar paga=new InterfazPagar();
                    paga.setVisible(true);
                    dispose();
                }else{
                if(e.getSource() == comprar)
                    nombre = "Frijol(1 kg)";
                if(e.getSource() == comprar2)
                    nombre = "Aceite(1 L)";
                if(e.getSource() == comprar3_atun)
                    nombre ="Lata de atun(Pza)";
                if(e.getSource() == comprar4_agua)
                    nombre = "Garrafon de Agua(19 L)";
                if(e.getSource()== comprar5_arroz)
                    nombre = "Arroz(1 kg)";
                if(e.getSource()== comprar6_pan)
                    nombre = "Paquete Pan Blanco(G)";
                if(e.getSource()== comprar7_azucar)
                    nombre = "Azucar(1 kg)";
                if(e.getSource()== comprar8_papel)
                    nombre = "Papel Higienico(4 piezas)";
                if(e.getSource()== comprar9_cloro)
                    nombre = "Cloro(1 L)";
                if(e.getSource()== comprar10_leche)
                    nombre = "Leche(1 L)";
                //Se abre la interaz y muestra el producto que se halla elegido, pues se manda el nombre de dicho producto
                InterfazProducto interfaz= new InterfazProducto(nombre);
                interfaz.setVisible(true);
                dispose();
                }
            }
        };
        comprar.addActionListener(oyente);
        comprar2.addActionListener(oyente);
        comprar3_atun.addActionListener(oyente);
        comprar4_agua.addActionListener(oyente);
        comprar5_arroz.addActionListener(oyente);
        comprar6_pan.addActionListener(oyente);
        comprar7_azucar.addActionListener(oyente);
        comprar8_papel.addActionListener(oyente);
        comprar9_cloro.addActionListener(oyente);
        comprar10_leche.addActionListener(oyente);
        botonPagar.addActionListener(oyente);

        JButton[] botonesComprar = {comprar, comprar2, comprar3_atun, comprar4_agua, comprar5_arroz,
            comprar6_pan, comprar7_azucar, comprar8_papel, comprar9_cloro, comprar10_leche};
        for (JButton boton : botonesComprar) {
            boton.setText("Añadir");
            boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            boton.setForeground(Color.WHITE);
            boton.setBackground(new Color(72, 160, 200));
            boton.setOpaque(true);
            boton.setIcon(null);
            boton.setBorder(BorderFactory.createEmptyBorder(6,10,6,10));
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        producto.addActionListener(new ProductoButtonListener("Frijol(1 kg)"));
        producto5.addActionListener(new ProductoButtonListener("Aceite(1 L)"));
        producto7.addActionListener(new ProductoButtonListener("Lata de atun(Pza)"));
        producto9.addActionListener(new ProductoButtonListener("Garrafon de Agua(19 L)"));
        producto2.addActionListener(new ProductoButtonListener("Arroz(1 kg)"));
        producto3.addActionListener(new ProductoButtonListener("Paquete Pan Blanco(G)"));
        producto6.addActionListener(new ProductoButtonListener("Azucar(1 kg)"));
        producto8.addActionListener(new ProductoButtonListener("Papel Higienico(4 piezas)"));
        producto10.addActionListener(new ProductoButtonListener("Cloro(1 L)"));
        producto4.addActionListener(new ProductoButtonListener("Leche(1 L)"));

        JButton[] imagenes = {producto, producto2, producto3, producto4, producto5,
            producto6, producto7, producto8, producto9, producto10};
        for (JButton imagen : imagenes) {
            imagen.setCursor(new Cursor(Cursor.HAND_CURSOR));
            imagen.setToolTipText("Abrir detalles del producto");
        }

        //Se crea el botón de salir
        ventana1= new JButton();
        ventana1.setBounds(10, 10, 150, 36);
        ventana1.setText("← Regresar");
        ventana1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(ventana1);

        salirApp = new JButton("Salir");
        salirApp.setBounds(170, 10, 100, 36);
        salirApp.setFont(new Font("Segoe UI", Font.BOLD, 14));
        salirApp.setForeground(Color.WHITE);
        salirApp.setBackground(new Color(180,70,70));
        salirApp.setOpaque(true);
        salirApp.setBorder(BorderFactory.createEmptyBorder(6,10,6,10));
        salirApp.setFocusPainted(false);
        panel.add(salirApp);
        salirApp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                dispose();
            }
        });
        //Metodo abstracto en que se añade un oyente de acciones, en este caso la accion es clickear el botón
        oyente= new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
                //Se abre la interfaz del menu de la tienda al usuario
                InterfazMenuUsuario interfaz= new InterfazMenuUsuario();
                interfaz.setVisible(true);
                dispose();
            }
        };
        ventana1.addActionListener(oyente);                
    }

    private class ProductoButtonListener implements ActionListener {
        private final String catalogName;

        ProductoButtonListener(String catalogName) {
            this.catalogName = catalogName;
        }

        @Override
        public void actionPerformed(ActionEvent event) {
            InterfazProducto interfaz = new InterfazProducto(catalogName);
            interfaz.setVisible(true);
            dispose();
        }
    }

    private void ajustarDiseno() {
        if (panel == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int availableWidth = Math.max(760, width - 220);
        int gridWidth = Math.min(900, availableWidth);
        int startX = Math.max(35, (width - gridWidth - 170) / 2);
        int columnWidth = gridWidth / 5;
        int imageSize = Math.min(180, Math.max(130, columnWidth - 20));

        JButton[] imagesRowOne = {producto, producto5, producto7, producto9, producto2};
        JButton[] imagesRowTwo = {producto3, producto6, producto8, producto10, producto4};
        JButton[] buyRowOne = {comprar, comprar2, comprar3_atun, comprar4_agua, comprar5_arroz};
        JButton[] buyRowTwo = {comprar6_pan, comprar7_azucar, comprar8_papel, comprar9_cloro, comprar10_leche};

        int topOne = Math.max(130, height / 5);
        int topTwo = topOne + imageSize + 80;
        for (int column = 0; column < 5; column++) {
            int x = startX + column * columnWidth;
            imagesRowOne[column].setBounds(x, topOne, imageSize, imageSize);
            buyRowOne[column].setBounds(x, topOne + imageSize + 10, imageSize, 40);
            imagesRowTwo[column].setBounds(x, topTwo, imageSize, imageSize);
            buyRowTwo[column].setBounds(x, topTwo + imageSize + 10, imageSize, 40);
        }

        if (tienda != null) {
            tienda.setBounds(50, 68, 400, 60);
        }
        if (botonPagar != null) {
            int payLeft = Math.max(width - 205, 780);
            botonPagar.setBounds(payLeft, Math.max(430, height - 270), 180, 55);
        }
        if (eti_pagar != null) {
            eti_pagar.setBounds(Math.max(width - 205, 780), Math.max(490, height - 210), 180, 40);
        }
        if (ventana1 != null) {
            ventana1.setBounds(10, 10, 150, 36);
        }
        if (salirApp != null) {
            salirApp.setBounds(170, 10, 100, 36);
        }
        panel.revalidate();
        panel.repaint();
    }
}

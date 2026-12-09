/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz de Pagar
package inventario;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Dimension;
import java.awt.Cursor;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import static javax.swing.JFrame.EXIT_ON_CLOSE;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class InterfazPagar extends JFrame {
    public JPanel panel;
    public Image imagen;
    public URL fondo;
    private JTextField Pago;
    private JTextField precioProducto;
    private JLabel titulo;
    private Metodos metodo= new Metodos();
    private JLabel ingresaPago;
    private JLabel mensaje;
    private JButton regresar;
    private JButton pagar;
    //Se crea una lista en la cual se muestran los productos que se compraron
    private JList listaNombres;
    private JSpinner cantidad;
    private JButton actualizarCantidad;
    private JButton quitarProducto;
    private JLabel estadoCarrito;
    private JLabel cantidadEtiqueta;
    private ActionListener oyente;
    
    public InterfazPagar(){
        //Se establece el tamaño de la ventana asi como su titulo, fondo y se inicializan los 
        //Componentes de la ventana
       this.setSize(700,520);
       this.setMinimumSize(new Dimension(620,480));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       setTitle("Pagar");
       inicializar();
       setDefaultCloseOperation(EXIT_ON_CLOSE);
       fondo=ResourceLoader.resource("Compras.jpg");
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
        iniciaCaja();
        iniciaLista();
        iniciaEtiqueta();
        iniciaBoton();
    }
    
    //Metodo que inicializa el panel
    private void iniciaPanel(){
        //Se crea un metodo abstracto para poner la imagen de fondo
        panel = new JPanel(){
             @Override
             public void paintComponent(Graphics g){
                super.paintComponent(g);
             }
        };
        panel.setBackground(new Color(247,248,250));
        this.getContentPane().add(panel);
        panel.setLayout(null);
    }
        
    //Metodo que inicia la lista de los productos que se compraran
    private void iniciaLista(){
        listaNombres = new JList();
        DefaultListModel modelo = new DefaultListModel();
        listaNombres.setModel(modelo);
        metodo.Info_Ticket(listaNombres,false);
        listaNombres.setFont(new Font("Consolas", Font.PLAIN, 14));
        listaNombres.setBackground(Color.WHITE);
        listaNombres.setOpaque(true);
        listaNombres.setForeground(new Color(70,70,70));
        JScrollPane scroll = new JScrollPane(listaNombres);
        scroll.setName("ticketScroll");
        scroll.setBorder(BorderFactory.createLineBorder(new Color(210,210,210)));
        scroll.setOpaque(true);
        scroll.getViewport().setOpaque(true);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBounds(30,55,540,180);
        panel.add(scroll);

        estadoCarrito = new JLabel("El carrito esta vacio. Agrega productos antes de pagar.");
        estadoCarrito.setName("estadoCarrito");
        estadoCarrito.setFont(new Font("Segoe UI", Font.PLAIN,15));
        estadoCarrito.setForeground(new Color(100,105,110));
        estadoCarrito.setHorizontalAlignment(SwingConstants.CENTER);
        estadoCarrito.setBounds(35,100,530,80);
        panel.add(estadoCarrito);

        cantidadEtiqueta = new JLabel("Cantidad:");
        cantidadEtiqueta.setName("cantidadEtiqueta");
        cantidadEtiqueta.setFont(new Font("Segoe UI", Font.BOLD,14));
        cantidadEtiqueta.setBounds(30,240,90,30);
        panel.add(cantidadEtiqueta);

        cantidad = new JSpinner(new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1));
        cantidad.setName("cantidad");
        cantidad.setFont(new Font("Segoe UI", Font.PLAIN,14));
        cantidad.setBounds(120,240,70,32);
        panel.add(cantidad);

        actualizarCantidad = new JButton("Actualizar");
        actualizarCantidad.setName("actualizarCantidad");
        actualizarCantidad.setBounds(200,240,150,32);
        actualizarCantidad.setFont(new Font("Segoe UI", Font.BOLD,13));
        actualizarCantidad.setForeground(Color.WHITE);
        actualizarCantidad.setBackground(new Color(72,160,200));
        actualizarCantidad.setOpaque(true);
        actualizarCantidad.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        actualizarCantidad.setFocusPainted(false);
        panel.add(actualizarCantidad);

        quitarProducto = new JButton("Quitar 1 unidad");
        quitarProducto.setName("quitarProducto");
        quitarProducto.setBounds(360,240,150,32);
        quitarProducto.setFont(new Font("Segoe UI", Font.BOLD,13));
        quitarProducto.setForeground(Color.WHITE);
        quitarProducto.setBackground(new Color(180,70,70));
        quitarProducto.setOpaque(true);
        quitarProducto.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        quitarProducto.setFocusPainted(false);
        panel.add(quitarProducto);

        actualizarCantidad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                actualizarProductoSeleccionado();
            }
        });
        quitarProducto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                quitarProductoSeleccionado();
            }
        });

        titulo = new JLabel("Resumen de pago");
        titulo.setFont(new Font("Segoe UI", Font.BOLD,24));
        titulo.setForeground(new Color(60,60,60));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBounds(30,15,540,35);
        panel.add(titulo);
    }
    
    //Metodo que inicia las etiquetas
    private void iniciaEtiqueta(){
        //Se crean las etiquetas con sus atributos(Tamaño, posicion, fuente, color)
        ingresaPago = new JLabel();
        ingresaPago.setBounds(30, 245, 260, 30);
        ingresaPago.setForeground(new Color(60,60,60));
        ingresaPago.setFont(new Font("Segoe UI",Font.BOLD,16));
        ingresaPago.setText("Ingrese su pago por favor:");
        panel.add(ingresaPago);
        mensaje = new JLabel();
        mensaje.setBounds(30, 335, 540, 35);
        mensaje.setForeground(new Color(45,45,45));
        mensaje.setFont(new Font("Segoe UI",Font.BOLD,16));
        mensaje.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(mensaje);
    }
    
    //Metodo que iniciliza los botones de la interfaz
    private void iniciaBoton(){
        //Se crean los botones,se les asignan un tamaño y un texto a estos
        regresar = new JButton();
        pagar = new JButton();        
        regresar.setBounds(30, 390, 180, 42);
        regresar.setText("← Regresar");
        regresar.setFont(new Font("Segoe UI", Font.BOLD,15));
        regresar.setForeground(Color.WHITE);
        regresar.setBackground(new Color(100,110,120));
        regresar.setOpaque(true);
        regresar.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
        regresar.setFocusPainted(false);
        regresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(regresar);
        pagar.setBounds(390, 390, 180, 42);
        pagar.setText("Pagar");
        pagar.setFont(new Font("Segoe UI", Font.BOLD,15));
        pagar.setForeground(Color.WHITE);
        pagar.setBackground(new Color(30,145,200));
        pagar.setOpaque(true);
        pagar.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
        pagar.setFocusPainted(false);
        pagar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(pagar);
        //Se crea un metodo abstracto con un oyente de acciones, al darle click a un boton se ejecutará una acción
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                //Según sea el botón pulsado se realizan diferentes acciones
                if(e.getSource() == regresar){
                    //Se regresa a la tienda
                    InterfazTienda menu = new InterfazTienda();
                    menu.setVisible(true);
                    dispose();
                }
                if(e.getSource() == pagar){
                    //Si el boton pagar es presionado
                    Double pago;
                    try {
                        pago = Double.parseDouble(Pago.getText().trim());
                    } catch (NumberFormatException exception) {
                        mensaje.setText("Ingrese un pago valido");
                        return;
                    }
                    Double cambio = 0.0;
                    metodo.leer();
                    //Lee el pago de la caja de texto, lee la cantidad a pagar
                    //Si el pago leido es menor a la canttidad a pagar manda un mensaje
                    if(pago < metodo.getTotal()){
                        mensaje.setText("Pago insuficiente");
                        
                    }
                    //En caso contrario, se muestra la cantidad de cambio
                    else{
                        cambio = pago - metodo.getTotal();
                        metodo.setCambio(cambio);
                        int saleId = metodo.registrarVenta(pago, cambio);
                        if (saleId < 1) {
                            mensaje.setText("No se pudo completar la venta.");
                            return;
                        }
                        String cambioTexto = Metodos.formatMoney(cambio);
                        mensaje.setText("Su cambio, gracias: $" + cambioTexto);
                        int desicion = JOptionPane.showConfirmDialog(null, "Su cambio, gracias: $" + cambioTexto + " ¿Quieres imprimir tu ticket?");
                        if(desicion == JOptionPane.YES_OPTION){
                            InterfazTicket ticket = new InterfazTicket(saleId);
                            ticket.setVisible(true);
                            dispose();
                        } else {
                            mensaje.setText("Gracias por su compra");
                            dispose();
                        }
                    }
                    panel.add(mensaje);
                }
            }
        };
        
        regresar.addActionListener(oyente);
        pagar.addActionListener(oyente);

        metodo.leer();
        actualizarEstadoCarrito();
    }
    
    //Metodo que inicializa la caja de texto
    private void iniciaCaja(){
        //Se crean las cajas de texto con su tamaño y posición
        Pago = new JTextField();
        Pago.setBounds(300, 245, 270, 32);
        Pago.setFont(new Font("Segoe UI", Font.PLAIN,16));
        Pago.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180,180,180)),
            BorderFactory.createEmptyBorder(4,8,4,8)));
        //Se añaden al panel
        panel.add(Pago);
    }

    private void ajustarDiseno() {
        int width = getWidth();
        int height = getHeight();
        int cardWidth = Math.min(540, width - 60);
        int cardLeft = Math.max(30, (width - cardWidth) / 2);
        int ticketHeight = Math.min(150, Math.max(120, height / 4));

        if (titulo != null) {
            titulo.setBounds(cardLeft, 15, cardWidth, 35);
        }
        JScrollPane scroll = (JScrollPane) getComponentByName(panel, "ticketScroll");
        if (scroll != null) {
            scroll.setBounds(cardLeft, 55, cardWidth, ticketHeight);
        }
        if (estadoCarrito != null) {
            estadoCarrito.setBounds(cardLeft + 10, 55, cardWidth - 20, ticketHeight);
        }
        if (ingresaPago != null) {
            ingresaPago.setBounds(cardLeft, 55 + ticketHeight + 65, 260, 30);
        }
        if (Pago != null) {
            Pago.setBounds(cardLeft + 270, 55 + ticketHeight + 63, cardWidth - 270, 32);
        }
        if (mensaje != null) {
            mensaje.setBounds(cardLeft, 55 + ticketHeight + 98, cardWidth, 35);
        }
        if (regresar != null) {
            regresar.setBounds(cardLeft + 60, height - 75, 180, 42);
        }
        if (pagar != null) {
            pagar.setBounds(cardLeft + cardWidth - 240, height - 75, 180, 42);
        }
        java.awt.Component etiquetaCantidad = getComponentByName(panel, "cantidadEtiqueta");
        if (etiquetaCantidad != null) {
            etiquetaCantidad.setBounds(cardLeft, 55 + ticketHeight + 10, 90, 30);
        }
        if (cantidad != null) {
            cantidad.setBounds(cardLeft + 90, 55 + ticketHeight + 10, 70, 32);
        }
        if (actualizarCantidad != null) {
            actualizarCantidad.setBounds(cardLeft + 170, 55 + ticketHeight + 10, 150, 32);
        }
        if (quitarProducto != null) {
            quitarProducto.setBounds(cardLeft + 330, 55 + ticketHeight + 10, 150, 32);
        }
        panel.revalidate();
        panel.repaint();
    }

    private String getNombreSeleccionado() {
        Object selected = listaNombres.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto del carrito.");
            return null;
        }
        String texto = selected.toString();
        if (texto.startsWith("Tu compra") || texto.startsWith("Ticket") || texto.startsWith("*")) {
            return null;
        }
        int productStart = texto.indexOf(" x ");
        int priceStart = texto.lastIndexOf("  -  $");
        if (productStart < 0 || priceStart <= productStart) {
            return null;
        }
        return texto.substring(productStart + 3, priceStart).trim();
    }

    private void actualizarProductoSeleccionado() {
        String nombre = getNombreSeleccionado();
        if (nombre == null) {
            return;
        }
        int nuevaCantidad = ((Integer) cantidad.getValue()).intValue();
        if (!metodo.actualizarCantidadCarrito(nombre, nuevaCantidad)) {
            return;
        }
        actualizarLista();
    }

    private void quitarProductoSeleccionado() {
        String nombre = getNombreSeleccionado();
        if (nombre == null) {
            return;
        }
        if (!metodo.quitarUnaUnidadCarrito(nombre)) {
            return;
        }
        actualizarLista();
    }

    private void actualizarLista() {
        metodo.Info_Ticket(listaNombres,false);
        metodo.leer();
        actualizarEstadoCarrito();
        listaNombres.clearSelection();
        listaNombres.setOpaque(true);
        listaNombres.setBackground(Color.WHITE);
        listaNombres.revalidate();
        listaNombres.repaint();
        listaNombres.getParent().revalidate();
        listaNombres.getParent().repaint();
        panel.revalidate();
        panel.repaint();
    }

    private void actualizarEstadoCarrito() {
        boolean vacio = metodo.getN_articulos() == 0;
        if (estadoCarrito != null) {
            estadoCarrito.setVisible(vacio);
        }
        if (pagar != null) {
            pagar.setEnabled(!vacio);
        }
        if (Pago != null) {
            Pago.setEnabled(!vacio);
        }
        if (cantidad != null) {
            cantidad.setEnabled(!vacio);
            cantidad.setVisible(!vacio);
        }
        if (actualizarCantidad != null) {
            actualizarCantidad.setEnabled(!vacio);
            actualizarCantidad.setVisible(!vacio);
        }
        if (quitarProducto != null) {
            quitarProducto.setEnabled(!vacio);
            quitarProducto.setVisible(!vacio);
        }
        if (cantidadEtiqueta != null) {
            cantidadEtiqueta.setVisible(!vacio);
        }
        if (mensaje != null) {
            mensaje.setText("");
        }
    }

    private java.awt.Component getComponentByName(java.awt.Container container, String name) {
        for (java.awt.Component component : container.getComponents()) {
            if (name.equals(component.getName())) {
                return component;
            }
        }
        return null;
    }
    
}

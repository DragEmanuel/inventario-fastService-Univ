/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/

//Interfaz que muestra el ticket 
package inventario;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JFileChooser;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import static javax.swing.JFrame.EXIT_ON_CLOSE;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListModel;

public class InterfazTicket extends JFrame{
    public JPanel panel;
    public Image imagen;
    public URL fondo;
    public JLabel guardar;
    private JButton regresar;
    private JButton imprimir;
    private ActionListener oyente;
    //private Metodos metodo;
    private Metodos metodo = new Metodos();
    private Double cambio;
    //Se crea una lista en la cual se añaden los productos que se compraron
    private JList listaNombres;
    private int saleId;
    
    //Constructor
    public InterfazTicket (){
        this(-1);
    }

    public InterfazTicket(int saleId){
        //Se establece el tamaño de la ventana asi como su titulo, fondo y se inicializan los 
        //Componentes de la ventana
       this.saleId = saleId;
       this.setSize(560,650);
       this.setMinimumSize(new java.awt.Dimension(480,560));
       this.setResizable(true);
       this.setLocationRelativeTo(null);
       setTitle("Ticket");
       inicializar();
       setDefaultCloseOperation(EXIT_ON_CLOSE);
       fondo=ResourceLoader.resource("fondoelegir.jpg");
       imagen=new ImageIcon(fondo).getImage();
       Container contenedor=getContentPane();
       contenedor.add(panel);      
    }
    //Metodo que inicializa los elementos de la ventana
    public void inicializar(){
        iniciaPanel();
        Lista();
        Boton();
    }
    
    //Metodo que inicizaliza el panel
    private void iniciaPanel(){
        panel = new JPanel(){
             @Override
             public void paintComponent(Graphics g){
                g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
             }
        };
        this.getContentPane().add(panel);
        panel.setLayout(null);
    }
    
    //Metodo que inicia la lista de los productos que se compraran
    private void Lista(){
    listaNombres=new JList();
    DefaultListModel modelo = new DefaultListModel();
    //Se crea la lista 
    listaNombres.setModel(modelo);
    listaNombres.setFont(new Font("Segoe UI", Font.PLAIN,14));
    //Se llama al metodo que nos da la informacion del ticket
    //Se le pasa la lista en la que guardara los productos que se compraran
    //Se le manda un true para que se añadan los datos al ticket (Nombre de la tienda, direccion)
     if (saleId > 0) {
         metodo.Info_TicketVenta(listaNombres,saleId);
     } else {
         metodo.Info_Ticket(listaNombres,true);
     }
    JScrollPane scroll = new JScrollPane(listaNombres);
    scroll.setBounds(20,20,510,480);
    panel.add(scroll);
    
    }
    private void anade(DefaultListModel list){
        list.addElement("H");
    }
    
    
    public void anadeCambio(Double cambio){
        System.out.println("Tu camvio xd" +cambio);
        this.cambio= cambio;
    }
    
    //Metodo que inicia el botn de regresar
    private void Boton(){
        //Se crea el boton, le asigna un tamaño y un texto a este
        regresar = new JButton();
        regresar.setBounds(100, 520, 160, 34);
        regresar.setText("Regresar al Menu");
        panel.add(regresar);
        imprimir = new JButton("Guardar PDF");
        imprimir.setBounds(280, 520, 180, 34);
        imprimir.setToolTipText("Guarda el ticket como archivo PDF");
        panel.add(imprimir);
        imprimir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                imprimirTicket();
            }
        });
        //Se crea un oyente que al darle click al boton
        //Se regresa al memnu
        oyente=new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                InterfazMenuUsuario menu = new InterfazMenuUsuario();
                menu.setVisible(true);
                dispose();
            }
        };
        regresar.addActionListener(oyente);        
    }

    private void imprimirTicket() {
        ListModel modelo = listaNombres.getModel();
        List<String> lineas = new ArrayList<String>();
        for (int index = 0; index < modelo.getSize(); index++) {
            lineas.add(String.valueOf(modelo.getElementAt(index)));
        }

        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Guardar ticket como PDF");
        selector.setSelectedFile(new File(saleId > 0 ? "ticket-" + saleId + ".pdf" : "ticket.pdf"));
        if (selector.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File archivo = selector.getSelectedFile();
        if (!archivo.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".pdf")) {
            archivo = new File(archivo.getParentFile(), archivo.getName() + ".pdf");
        }
        if (archivo.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Selecciona un archivo, no una carpeta.");
            return;
        }
        if (archivo.exists()) {
            int reemplazar = JOptionPane.showConfirmDialog(
                this,
                "El archivo ya existe. ¿Deseas reemplazarlo?",
                "Confirmar reemplazo",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            if (reemplazar != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            TicketPdfWriter.write(archivo, lineas);
        } catch (IOException exception) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo guardar el PDF: " + exception.getMessage(),
                "Error al guardar",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "El PDF se guardó correctamente en:\n" + archivo.getAbsolutePath(),
            "Ticket guardado",
            JOptionPane.QUESTION_MESSAGE
        );
    }
}

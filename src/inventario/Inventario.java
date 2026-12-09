/*Equipo 8 de Programacion 2

Objetivo del programa:
    Elaboración de una tienda para la venta de alimentos debido a la pandemia-
    Esta elaborada mediante el uso de interfaces graficas asi como,
    manejo de archivos para guardar la informacion de los productos vendidos al usuario
*/
package inventario;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Inventario extends JFrame {
    private static final String[] PRODUCTOS = {
        "Frijol(1 kg)", "Arroz(1 kg)", "Aceite(1 L)", "Azucar(1 kg)",
        "Lata de atun(Pza)", "Paquete Pan Blanco(G)", "Papel Higienico(4 piezas)",
        "Leche(1 L)", "Cloro(1 L)", "Garrafon de Agua(19 L)"
    };

    private static final Color COLOR_FONDO = new Color(241, 245, 249);
    private static final Color COLOR_TEXTO = new Color(31, 41, 55);
    private static final Color COLOR_ACENTO = new Color(37, 99, 235);

    public JPanel panel;
    private final Metodos metodo = new Metodos();
    private JComboBox<String> listaProductos;
    private JComboBox<String> operacion;
    private JTextField noExistencia;
    private JTextField precioProducto;
    private JLabel existenciaActual;
    private JLabel precioActual;
    private JLabel mensajeEstado;
    private JButton boton;

    public Inventario() {
        setTitle("Administrar suministros");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(620, 560));
        setSize(820, 650);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        final ImageIcon fondo = ResourceLoader.icon("fondoelegir.jpg");
        panel = new JPanel(new BorderLayout(0, 24)) {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                graphics.drawImage(fondo.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setBorder(BorderFactory.createEmptyBorder(22, 30, 26, 30));
        setContentPane(panel);

        crearEncabezado();
        crearFormulario();
    }

    private void crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout(20, 0));
        encabezado.setOpaque(false);

        JButton regresar = new JButton("← Regresar");
        regresar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        regresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                new InterfazAdmiUsu().setVisible(true);
                dispose();
            }
        });
        encabezado.add(regresar, BorderLayout.WEST);

        JPanel titulos = new JPanel(new BorderLayout(0, 4));
        titulos.setOpaque(false);
        JLabel titulo = new JLabel("Administrar suministros");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titulo.setForeground(COLOR_TEXTO);
        JLabel subtitulo = new JLabel("Actualiza existencias y precios de los productos.");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(100, 116, 139));
        titulos.add(titulo, BorderLayout.NORTH);
        titulos.add(subtitulo, BorderLayout.CENTER);
        encabezado.add(titulos, BorderLayout.CENTER);

        panel.add(encabezado, BorderLayout.NORTH);
    }

    private void crearFormulario() {
        JPanel areaFormulario = new JPanel(new GridBagLayout());
        areaFormulario.setOpaque(false);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(24, 28, 22, 28)
        ));

        listaProductos = new JComboBox<String>(PRODUCTOS);
        listaProductos.setPreferredSize(new Dimension(240, 34));
        operacion = new JComboBox<String>(new String[] {"Agregar unidades", "Retirar unidades"});
        noExistencia = new JTextField(16);
        precioProducto = new JTextField(16);
        existenciaActual = new JLabel();
        precioActual = new JLabel();
        mensajeEstado = new JLabel(" ");
        mensajeEstado.setForeground(new Color(22, 101, 52));
        mensajeEstado.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        int fila = 0;
        agregarFila(formulario, fila++, "Producto", listaProductos);
        agregarFila(formulario, fila++, "Existencia actual", existenciaActual);
        agregarFila(formulario, fila++, "Precio actual", precioActual);
        agregarFila(formulario, fila++, "Movimiento", operacion);
        agregarFila(formulario, fila++, "Unidades", noExistencia);
        agregarFila(formulario, fila++, "Nuevo precio por unidad", precioProducto);

        JLabel ayudaPrecio = new JLabel("Opcional. Déjalo vacío para conservar el precio actual.");
        ayudaPrecio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        ayudaPrecio.setForeground(new Color(100, 116, 139));
        GridBagConstraints ayuda = new GridBagConstraints();
        ayuda.gridx = 1;
        ayuda.gridy = fila++;
        ayuda.weightx = 1;
        ayuda.fill = GridBagConstraints.HORIZONTAL;
        ayuda.insets = new Insets(-5, 0, 12, 0);
        formulario.add(ayudaPrecio, ayuda);

        boton = new JButton("Guardar cambios");
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(COLOR_ACENTO);
        boton.setFocusPainted(false);
        boton.setPreferredSize(new Dimension(175, 40));
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                guardarCambios();
            }
        });

        GridBagConstraints acciones = new GridBagConstraints();
        acciones.gridx = 0;
        acciones.gridy = fila;
        acciones.gridwidth = 2;
        acciones.anchor = GridBagConstraints.EAST;
        acciones.insets = new Insets(8, 0, 10, 0);
        formulario.add(boton, acciones);

        GridBagConstraints estado = new GridBagConstraints();
        estado.gridx = 0;
        estado.gridy = fila + 1;
        estado.gridwidth = 2;
        estado.weightx = 1;
        estado.fill = GridBagConstraints.HORIZONTAL;
        estado.insets = new Insets(0, 0, 0, 0);
        formulario.add(mensajeEstado, estado);

        GridBagConstraints tarjeta = new GridBagConstraints();
        tarjeta.gridx = 0;
        tarjeta.gridy = 0;
        tarjeta.fill = GridBagConstraints.HORIZONTAL;
        tarjeta.weightx = 1;
        tarjeta.anchor = GridBagConstraints.CENTER;
        tarjeta.insets = new Insets(0, 0, 0, 0);
        areaFormulario.add(formulario, tarjeta);

        panel.add(areaFormulario, BorderLayout.CENTER);
        listaProductos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                actualizarDatosActuales();
            }
        });
        actualizarDatosActuales();
        getRootPane().setDefaultButton(boton);
    }

    private void agregarFila(JPanel formulario, int fila, String texto, JComponent componente) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 14));
        etiqueta.setForeground(COLOR_TEXTO);

        GridBagConstraints etiquetaConstraints = new GridBagConstraints();
        etiquetaConstraints.gridx = 0;
        etiquetaConstraints.gridy = fila;
        etiquetaConstraints.anchor = GridBagConstraints.WEST;
        etiquetaConstraints.insets = new Insets(8, 0, 8, 20);
        formulario.add(etiqueta, etiquetaConstraints);

        componente.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        if (componente instanceof JLabel) {
            componente.setForeground(COLOR_TEXTO);
        }
        GridBagConstraints componenteConstraints = new GridBagConstraints();
        componenteConstraints.gridx = 1;
        componenteConstraints.gridy = fila;
        componenteConstraints.weightx = 1;
        componenteConstraints.fill = GridBagConstraints.HORIZONTAL;
        if (componente instanceof JComboBox) {
            componenteConstraints.weightx = 0;
            componenteConstraints.fill = GridBagConstraints.NONE;
        }
        componenteConstraints.insets = new Insets(8, 0, 8, 0);
        formulario.add(componente, componenteConstraints);
    }

    private void actualizarDatosActuales() {
        String catalogo = (String) listaProductos.getSelectedItem();
        if (catalogo == null) {
            existenciaActual.setText("Sin producto seleccionado");
            precioActual.setText("—");
            return;
        }
        Producto producto = metodo.Info(catalogo);
        if (producto == null) {
            existenciaActual.setText("No disponible");
            precioActual.setText("No disponible");
            return;
        }
        existenciaActual.setText(producto.getExistencia() + " unidades");
        precioActual.setText("$" + Metodos.formatMoney(producto.getPrecio()) + " por unidad");
    }

    private void guardarCambios() {
        String catalogo = (String) listaProductos.getSelectedItem();
        String cantidadTexto = noExistencia.getText().trim();
        if (catalogo == null || cantidadTexto.isEmpty()) {
            mostrarValidacion("Selecciona un producto e indica cuántas unidades cambiar.");
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadTexto);
            if (cantidad <= 0) {
                mostrarValidacion("La cantidad de unidades debe ser mayor que cero.");
                return;
            }
        } catch (NumberFormatException exception) {
            mostrarValidacion("Escribe una cantidad válida usando números enteros.");
            return;
        }

        Double nuevoPrecio = null;
        String precioTexto = precioProducto.getText().trim();
        if (!precioTexto.isEmpty()) {
            try {
                nuevoPrecio = Double.valueOf(precioTexto.replace(',', '.'));
                if (nuevoPrecio <= 0 || nuevoPrecio.isNaN() || nuevoPrecio.isInfinite()) {
                    mostrarValidacion("El nuevo precio debe ser un número mayor que cero.");
                    return;
                }
            } catch (NumberFormatException exception) {
                mostrarValidacion("Escribe un precio válido, por ejemplo: 25.50.");
                return;
            }
        }

        Producto producto = metodo.Info(catalogo);
        if (producto == null) {
            mostrarValidacion("No se encontró el producto seleccionado.");
            return;
        }

        boolean agregar = operacion.getSelectedIndex() == 0;
        long existenciaFinal = producto.getExistencia() + (agregar ? (long) cantidad : -(long) cantidad);
        if (existenciaFinal < 0 || existenciaFinal > Integer.MAX_VALUE) {
            mostrarValidacion(agregar
                ? "La cantidad supera el máximo permitido."
                : "No puedes retirar más unidades de las que hay actualmente.");
            return;
        }

        String cambioTexto = agregar ? "Agregar " : "Retirar ";
        String detallePrecio = nuevoPrecio == null
            ? "Se conservará el precio actual."
            : "El nuevo precio será $" + Metodos.formatMoney(nuevoPrecio) + " por unidad.";
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            cambioTexto + cantidad + " unidades de " + catalogo + ".\n"
                + "Existencia: " + producto.getExistencia() + " → " + existenciaFinal + ".\n"
                + detallePrecio + "\n\n¿Deseas continuar?",
            "Confirmar cambios",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        if (metodo.actualizarSuministro(catalogo, cantidad, agregar, nuevoPrecio)) {
            actualizarDatosActuales();
            noExistencia.setText("");
            precioProducto.setText("");
            mensajeEstado.setText("Los cambios se guardaron correctamente.");
        }
    }

    private void mostrarValidacion(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Revisa los datos", JOptionPane.WARNING_MESSAGE);
    }
}

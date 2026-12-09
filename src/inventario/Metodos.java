package inventario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JOptionPane;

public class Metodos {
    private static final DecimalFormat MONEY_FORMAT;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setDecimalSeparator('.');
        MONEY_FORMAT = new DecimalFormat("0.00", symbols);
    }
    private Double total = 0.0;
    private Double cambio = 0.0;
    private int n_articulos = 0;

    public Producto Info(String nombre) {
        return DatabaseManager.getInstance().getProductByCatalogName(nombre);
    }

    public void leer() {
        String sql = "SELECT COALESCE(SUM(ci.quantity * p.price), 0) AS total, "
            + "COALESCE(SUM(ci.quantity), 0) AS quantity "
            + "FROM cart_items ci JOIN products p ON p.id = ci.product_id";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            if (result.next()) {
                total = result.getDouble("total");
                n_articulos = result.getInt("quantity");
            }
        } catch (SQLException exception) {
            mostrarError("No se pudo leer el inventario.", exception);
        }
    }

    public void guardarArchivo() {
        leer();
    }

    public boolean actualizarSuministro(String nombreCatalogo, int cantidad, boolean agregar, Double nuevoPrecio) {
        if (cantidad <= 0 || (nuevoPrecio != null
                && (nuevoPrecio <= 0 || nuevoPrecio.isNaN() || nuevoPrecio.isInfinite()))) {
            JOptionPane.showMessageDialog(null, "La cantidad y el nuevo precio deben ser mayores que cero.");
            return false;
        }

        int cambioStock = agregar ? cantidad : -cantidad;
        String updateSql = "UPDATE products SET stock = stock + ?, price = COALESCE(?, price) "
            + "WHERE catalog_name = ? AND stock + ? >= 0";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement update = connection.prepareStatement(updateSql)) {
            update.setInt(1, cambioStock);
            if (nuevoPrecio == null) {
                update.setNull(2, Types.DECIMAL);
            } else {
                update.setDouble(2, nuevoPrecio);
            }
            update.setString(3, nombreCatalogo);
            update.setInt(4, cambioStock);

            if (update.executeUpdate() == 1) {
                return true;
            }

            try (PreparedStatement current = connection.prepareStatement(
                    "SELECT stock FROM products WHERE catalog_name = ?")) {
                current.setString(1, nombreCatalogo);
                try (ResultSet result = current.executeQuery()) {
                    if (result.next()) {
                        JOptionPane.showMessageDialog(
                            null,
                            "No se puede retirar esa cantidad. La existencia actual es "
                                + result.getInt("stock") + " unidades."
                        );
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró el producto seleccionado.");
                    }
                }
            }
            return false;
        } catch (SQLException exception) {
            mostrarError("No se pudo actualizar el suministro.", exception);
            return false;
        }
    }

    public boolean guarda_en_ticket(Producto product, int cantidad) {
        if (product == null || cantidad < 1) {
            return false;
        }

        String selectProduct = "SELECT id, stock FROM products WHERE name = ? FOR UPDATE";
        String update = "INSERT INTO cart_items(product_id, quantity) "
            + "VALUES (?, ?) ON DUPLICATE KEY UPDATE quantity = quantity + ?";
        try (Connection connection = DatabaseManager.getInstance().getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement productStatement = connection.prepareStatement(selectProduct)) {
                productStatement.setString(1, product.getNombre());
                int productId;
                int stock;
                try (ResultSet result = productStatement.executeQuery()) {
                    if (!result.next()) {
                        connection.rollback();
                        JOptionPane.showMessageDialog(null, "No se encontró el producto seleccionado.");
                        return false;
                    }
                    productId = result.getInt("id");
                    stock = result.getInt("stock");
                }

                int cartQuantity = 0;
                try (PreparedStatement cartStatement = connection.prepareStatement(
                        "SELECT quantity FROM cart_items WHERE product_id = ?")) {
                    cartStatement.setInt(1, productId);
                    try (ResultSet result = cartStatement.executeQuery()) {
                        if (result.next()) {
                            cartQuantity = result.getInt("quantity");
                        }
                    }
                }

                if ((long) cartQuantity + cantidad > stock) {
                    connection.rollback();
                    JOptionPane.showMessageDialog(
                        null,
                        "No hay existencias suficientes. En el carrito hay " + cartQuantity
                            + " y el inventario tiene " + stock + " unidades."
                    );
                    return false;
                }

                try (PreparedStatement cartStatement = connection.prepareStatement(update)) {
                    cartStatement.setInt(1, productId);
                    cartStatement.setInt(2, cantidad);
                    cartStatement.setInt(3, cantidad);
                    cartStatement.executeUpdate();
                }
                connection.commit();
                leer();
                return true;
            } catch (SQLException exception) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackException) {
                    exception.addSuppressed(rollbackException);
                }
                throw exception;
            }
        } catch (SQLException exception) {
            mostrarError("No se pudo agregar el producto al carrito.", exception);
            return false;
        }
    }

    public boolean actualizarCantidadCarrito(String nombreProducto, int cantidad) {
        if (cantidad < 1) {
            return false;
        }
        String sql = "UPDATE cart_items ci JOIN products p ON p.id = ci.product_id "
            + "SET ci.quantity = ? WHERE p.name = ? AND p.stock >= ?";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, cantidad);
            statement.setString(2, nombreProducto);
            statement.setInt(3, cantidad);
            int filas = statement.executeUpdate();
            if (filas == 0) {
                JOptionPane.showMessageDialog(null, "No hay existencia suficiente para esa cantidad.");
                return false;
            }
            leer();
            return true;
        } catch (SQLException exception) {
            mostrarError("No se pudo actualizar la cantidad.", exception);
            return false;
        }
    }

    public boolean quitarUnaUnidadCarrito(String nombreProducto) {
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement find = connection.prepareStatement(
                 "SELECT ci.product_id, ci.quantity FROM cart_items ci "
                 + "JOIN products p ON p.id = ci.product_id WHERE p.name = ?")) {
            find.setString(1, nombreProducto);
            int productId;
            int currentQuantity;
            try (ResultSet result = find.executeQuery()) {
                if (!result.next()) {
                    return false;
                }
                productId = result.getInt("product_id");
                currentQuantity = result.getInt("quantity");
            }

            if (currentQuantity <= 1) {
                try (PreparedStatement delete = connection.prepareStatement(
                        "DELETE FROM cart_items WHERE product_id = ?")) {
                    delete.setInt(1, productId);
                    delete.executeUpdate();
                }
            } else {
                try (PreparedStatement update = connection.prepareStatement(
                        "UPDATE cart_items SET quantity = quantity - 1 WHERE product_id = ?")) {
                    update.setInt(1, productId);
                    update.executeUpdate();
                }
            }
            leer();
            return true;
        } catch (SQLException exception) {
            mostrarError("No se pudo quitar una unidad del carrito.", exception);
            return false;
        }
    }

    public void Info_Ticket(JList lista, boolean titulo) {
        DefaultListModel<String> model = new DefaultListModel<String>();
        if (titulo) {
            Titulos(model);
        }

        String sql = "SELECT p.name, ci.quantity, p.price, ci.quantity * p.price AS subtotal "
            + "FROM cart_items ci JOIN products p ON p.id = ci.product_id";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                 String name = result.getString("name");
                 int quantity = result.getInt("quantity");
                 String unitPrice = formatMoney(result.getDouble("price"));
                 for (int unit = 0; unit < quantity; unit++) {
                     model.addElement("1 x " + name + "  -  $" + unitPrice);
                 }
            }
        } catch (SQLException exception) {
            mostrarError("No se pudo mostrar el ticket.", exception);
        }

        leer();
        if (n_articulos > 0) {
            model.addElement("Tu compra total es de $" + formatMoney(total));
        }
        if (titulo) {
            model.addElement("Tu cambio es de $" + formatMoney(cambio));
        }
        lista.setModel(model);
    }

    public void Info_TicketVenta(JList lista, int saleId) {
        DefaultListModel<String> model = new DefaultListModel<String>();
        Titulos(model);

        String saleSql = "SELECT total, payment, change_amount, created_at FROM sales WHERE id = ?";
        String itemsSql = "SELECT p.name, si.quantity, si.unit_price, si.subtotal "
            + "FROM sale_items si JOIN products p ON p.id = si.product_id "
            + "WHERE si.sale_id = ? ORDER BY si.id";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement saleStatement = connection.prepareStatement(saleSql);
             PreparedStatement itemsStatement = connection.prepareStatement(itemsSql)) {
            saleStatement.setInt(1, saleId);
            try (ResultSet sale = saleStatement.executeQuery()) {
                if (!sale.next()) {
                    throw new SQLException("No se encontro la venta " + saleId + ".");
                }
                model.addElement("Folio: " + saleId);
                model.addElement("Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm")
                    .format(sale.getTimestamp("created_at")));
                itemsStatement.setInt(1, saleId);
                try (ResultSet items = itemsStatement.executeQuery()) {
                    while (items.next()) {
                        model.addElement(
                            items.getInt("quantity") + " x " + items.getString("name")
                            + " - $" + formatMoney(items.getDouble("unit_price"))
                            + " c/u - $" + formatMoney(items.getDouble("subtotal"))
                        );
                    }
                }
                model.addElement("Total: $" + formatMoney(sale.getDouble("total")));
                model.addElement("Pago recibido: $" + formatMoney(sale.getDouble("payment")));
                model.addElement("Cambio: $" + formatMoney(sale.getDouble("change_amount")));
            }
        } catch (SQLException exception) {
            mostrarError("No se pudo cargar el ticket de venta.", exception);
        }
        lista.setModel(model);
    }

    public void Titulos(DefaultListModel list) {
        list.addElement("Ticket");
        list.addElement("************Fast Service********");
        list.addElement("Av San Claudio 14, Cd Universitaria, Cdad. Universitaria, 72592 Puebla, Pue.");
        list.addElement("Nombre \t \t Cant  \t \t Costo \t \t Total");
    }

    public Double getTotal() {
        leer();
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public int getN_articulos() {
        leer();
        return n_articulos;
    }

    public void setN_articulos(int n_articulos) {
        this.n_articulos = n_articulos;
    }

    public void setCambio(Double cambio) {
        this.cambio = cambio;
    }

    public Double getCambio() {
        return cambio;
    }

    public static String formatMoney(Double amount) {
        if (amount == null) {
            return "0.00";
        }
        return MONEY_FORMAT.format(amount);
    }

    public void limpiaArchivo() {
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("DELETE FROM cart_items");
            total = 0.0;
            n_articulos = 0;
            cambio = 0.0;
        } catch (SQLException exception) {
            mostrarError("No se pudo limpiar el carrito.", exception);
        }
    }

    public void gestionarCarritoAlIniciar() {
        String sql = "SELECT COUNT(*) FROM cart_items";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            if (result.next() && result.getInt(1) > 0) {
                int respuesta = JOptionPane.showConfirmDialog(
                    null,
                    "Hay productos guardados en el carrito. ¿Deseas conservarlos?",
                    "Carrito guardado",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                if (respuesta == JOptionPane.NO_OPTION) {
                    limpiaArchivo();
                }
            }
        } catch (SQLException exception) {
            mostrarError("No se pudo revisar el carrito guardado.", exception);
        }
    }

    public void resta() {
        String sql = "UPDATE products p JOIN cart_items ci ON ci.product_id = p.id "
            + "SET p.stock = p.stock - ci.quantity";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             Statement statement = connection.createStatement()) {
            connection.setAutoCommit(false);
            try {
                statement.executeUpdate(sql);
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            mostrarError("No se pudo actualizar el stock.", exception);
        }
    }

    public int registrarVenta(double payment, double changeAmount) {
        leer();
        Connection connection = null;
        int saleId = -1;
        try {
            connection = DatabaseManager.getInstance().getConnection();
            connection.setAutoCommit(false);

            String stockSql = "UPDATE products p JOIN cart_items ci ON ci.product_id = p.id "
                + "SET p.stock = p.stock - ci.quantity WHERE p.stock >= ci.quantity";
            try (Statement statement = connection.createStatement()) {
                int updated = statement.executeUpdate(stockSql);
                try (ResultSet result = statement.executeQuery("SELECT COUNT(*) FROM cart_items")) {
                    if (!result.next() || result.getInt(1) != updated) {
                        throw new SQLException("El inventario cambio y no alcanza para completar la venta.");
                    }
                }
            }

            String saleSql = "INSERT INTO sales(payment, total, change_amount) VALUES (?, ?, ?)";
            try (PreparedStatement saleStatement =
                     connection.prepareStatement(saleSql, Statement.RETURN_GENERATED_KEYS)) {
                saleStatement.setDouble(1, payment);
                saleStatement.setDouble(2, total);
                saleStatement.setDouble(3, changeAmount);
                saleStatement.executeUpdate();
                try (ResultSet keys = saleStatement.getGeneratedKeys()) {
                    if (!keys.next()) {
                        throw new SQLException("No se genero el identificador de la venta.");
                    }
                    saleId = keys.getInt(1);
                }
            }

            String itemsSql = "INSERT INTO sale_items(sale_id, product_id, quantity, unit_price, subtotal) "
                + "SELECT ?, ci.product_id, ci.quantity, p.price, ci.quantity * p.price "
                + "FROM cart_items ci JOIN products p ON p.id = ci.product_id";
            try (PreparedStatement itemsStatement = connection.prepareStatement(itemsSql)) {
                itemsStatement.setInt(1, saleId);
                itemsStatement.executeUpdate();
            }

            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate("DELETE FROM cart_items");
            }
            connection.commit();
            total = 0.0;
            n_articulos = 0;
            cambio = changeAmount;
        } catch (SQLException exception) {
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException ignored) {
                }
            }
            mostrarError("No se pudo registrar la venta.", exception);
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException ignored) {
                }
            }
        }
        return saleId;
    }

    private void mostrarError(String message, Exception exception) {
        JOptionPane.showMessageDialog(null, message + "\n" + exception.getMessage());
    }
}

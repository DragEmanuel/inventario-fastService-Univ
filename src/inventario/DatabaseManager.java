package inventario;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DatabaseManager {
    private static final DatabaseManager INSTANCE = new DatabaseManager();
    private final String databaseUrl;
    private final String username;
    private final String password;

    private DatabaseManager() {
        Properties properties = AppConfig.load();
        String host = properties.getProperty("database.host", "localhost");
        String port = properties.getProperty("database.port", "3306");
        String name = properties.getProperty("database.name", "inventario");
        username = properties.getProperty("database.username", "root");
        password = properties.getProperty("database.password", "");
        databaseUrl = "jdbc:mysql://" + host + ":" + port + "/" + name
            + "?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        initialize();
    }

    public static DatabaseManager getInstance() {
        return INSTANCE;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(databaseUrl, username, password);
    }

    private void initialize() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
                executeSchema(statement);
            }
        } catch (ClassNotFoundException | IOException | SQLException exception) {
            throw new IllegalStateException(
                "No se pudo conectar con MySQL. Inicia MySQL en XAMPP.",
                exception
            );
        }
    }

    private void executeSchema(Statement statement) throws IOException, SQLException {
        InputStream schema = DatabaseManager.class.getResourceAsStream("/sql/schema.sql");
        if (schema == null) {
            throw new IOException("No se encontró el recurso /sql/schema.sql.");
        }

        StringBuilder sql = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(schema, StandardCharsets.UTF_8))) {
            char[] buffer = new char[4096];
            int length;
            while ((length = reader.read(buffer)) != -1) {
                sql.append(buffer, 0, length);
            }
        }

        for (String command : sql.toString().split(";")) {
            if (!command.trim().isEmpty()) {
                statement.execute(command.trim());
            }
        }
    }

    public Producto getProductByCatalogName(String catalogName) {
        String sql = "SELECT name, stock, price, image FROM products WHERE catalog_name = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, catalogName);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new Producto(
                        result.getString("name"),
                        result.getInt("stock"),
                        result.getDouble("price"),
                        result.getString("image")
                    );
                }
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("No se pudo consultar el producto.", exception);
        }
        return null;
    }
}

package inventario;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public final class AppConfig {
    private AppConfig() {
    }

    public static Properties load() {
        Properties properties = new Properties();
        loadFile(properties, "config/inventory.properties.example");
        loadFile(properties, "config/inventory.properties");
        return properties;
    }

    private static void loadFile(Properties properties, String path) {
        File file = new File(path);
        if (!file.isFile()) {
            return;
        }
        try (InputStream input = new FileInputStream(file)) {
            properties.load(input);
        } catch (Exception exception) {
            throw new IllegalStateException("No se pudo leer la configuracion: " + path, exception);
        }
    }
}

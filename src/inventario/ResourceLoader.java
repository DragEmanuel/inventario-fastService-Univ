package inventario;

import java.io.File;
import java.net.URL;
import javax.swing.ImageIcon;

public final class ResourceLoader {
    private ResourceLoader() {
    }

    public static URL resource(String fileName) {
        String resourcePath = "/images/" + fileName;
        URL resource = ResourceLoader.class.getResource(resourcePath);
        if (resource != null) {
            return resource;
        }
        resource = ResourceLoader.class.getResource("/images/backgrounds/" + fileName);
        if (resource != null) {
            return resource;
        }
        resource = ResourceLoader.class.getResource("/images/products/" + fileName);
        if (resource != null) {
            return resource;
        }
        resource = ResourceLoader.class.getResource("/images/icons/" + fileName);
        if (resource != null) {
            return resource;
        }
        File file = new File(fileName);
        if (file.isFile()) {
            try {
                return file.toURI().toURL();
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    public static ImageIcon icon(String fileName) {
        URL resource = resource(fileName);
        if (resource == null) {
            return new ImageIcon();
        }
        return new ImageIcon(resource);
    }
}

package cr.ac.ucenfotec.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Utils {
    public static String[] getProperties() throws IOException {
        Properties propiedades = new Properties();
        Path ruta = Path.of("src", "cr", "ac", "ucenfotec", "db.properties");

        try (InputStream archivo = Files.newInputStream(ruta)) {
            propiedades.load(archivo);
        }

        return new String[] {
            propiedades.getProperty("driver"),
            propiedades.getProperty("server"),
            propiedades.getProperty("dataBase"),
            propiedades.getProperty("user"),
            propiedades.getProperty("password", "")
        };
    }
}
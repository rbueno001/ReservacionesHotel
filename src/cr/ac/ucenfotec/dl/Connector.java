package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.utils.Utils;

import java.io.IOException;
import java.sql.SQLException;

public class Connector {
    public static DBAccess getConnection() throws SQLException {
        try {
            String[] propiedades = Utils.getProperties();
            String direccion = propiedades[0] + "//" + propiedades[1] + "/" + propiedades[2];
            String usuario = System.getenv().getOrDefault("HOTEL_DB_USUARIO", propiedades[3]);
            String clave = System.getenv().getOrDefault("HOTEL_DB_CLAVE", propiedades[4]);

            return new DBAccess(
                    System.getenv().getOrDefault("HOTEL_DB_URL", direccion),
                    usuario,
                    clave);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer db.properties.", e);
        }
    }
}
package cr.ac.ucenfotec.dl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBAccess implements AutoCloseable {
    private final Connection connection;

    public DBAccess(String direccion, String usuario, String contrasenia)
            throws SQLException {
        connection = DriverManager.getConnection(direccion, usuario, contrasenia);
    }

    public ResultSet ejecutarQuery(String pQuery) throws SQLException {
        Statement statement = connection.createStatement();

        try {
            statement.closeOnCompletion();
            return statement.executeQuery(pQuery);
        } catch (SQLException e) {
            try {
                statement.close();
            } catch (SQLException errorCierre) {
                e.addSuppressed(errorCierre);
            }

            throw e;
        }
    }

    public PreparedStatement prepararStatement(String pStatement) throws SQLException {
        return connection.prepareStatement(pStatement, Statement.RETURN_GENERATED_KEYS);
    }

    @Override
    public void close() throws SQLException {
        connection.close();
    }
}
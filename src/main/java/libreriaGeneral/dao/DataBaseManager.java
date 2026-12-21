package libreriaGeneral.dao;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataBaseManager extends Object{

    private static final Logger log = Logger.getLogger(DataBaseManager.class.getName());

    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";

    private static final String USER = "postgres";

    private static final String PASSWORD = "postgres";

    private Connection connection;

    public DataBaseManager() throws SQLException {

        this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public PreparedStatement prepareStatement(String sql) throws SQLException {

        return connection.prepareStatement(sql);
    }

    public Connection getConnection() {

        return connection;
    }

    public void close() {

        try{

            if (connection != null && !connection.isClosed()) {

                connection.close();

            }
        }catch (SQLException e) {

            log.log(Level.WARNING, "Error al cerrar la conexión", e);
        }
    }

    public ResultSet executeQuery(PreparedStatement preparedStatement) throws  SQLException {

        return  preparedStatement.executeQuery();
    }
}

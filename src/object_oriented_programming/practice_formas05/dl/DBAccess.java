package object_oriented_programming.practice_formas05.dl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.Properties;

public final class DBAccess {
    private DBAccess() {
    }

    public static Connection abrirConexion(Properties configuracion) throws SQLException {
        try {
            Class.forName(configuracion.getProperty("db.driver"));
        } catch (ClassNotFoundException error) {
            throw new SQLException("El driver JDBC no esta disponible en el classpath.", "08001", error);
        }

        String url = "jdbc:mysql://" + configuracion.getProperty("db.host") + ":"
                + configuracion.getProperty("db.port") + "/" + configuracion.getProperty("db.database");
        Properties credenciales = new Properties();
        credenciales.setProperty("user", configuracion.getProperty("db.user"));
        credenciales.setProperty("password", configuracion.getProperty("db.password"));
        credenciales.setProperty("connectTimeout", "5000");
        credenciales.setProperty("socketTimeout", "5000");
        return DriverManager.getConnection(url, credenciales);
    }

    /** Conserva la firma utilizada por la insercion original de circulos. */
    public static int ejecutarStatement(Connection conexion, String sql, double parametro) throws SQLException {
        return ejecutarStatement(conexion, sql, new double[] { parametro });
    }

    public static int ejecutarStatement(Connection conexion, String sql, double... parametros) throws SQLException {
        validarConexion(conexion);
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarParametros(sentencia, parametros);
            return sentencia.executeUpdate();
        }
    }

    /** Recupera la clave de esta insercion en la misma conexion de la transaccion. */
    public static long ejecutarInsert(Connection conexion, String sql, double... parametros) throws SQLException {
        validarConexion(conexion);
        try (PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            asignarParametros(sentencia, parametros);
            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("La insercion no afecto exactamente una fila.", "HY000");
            }
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (!claves.next()) {
                    throw new SQLException("MySQL no devolvio el identificador generado.", "HY000");
                }
                long id = claves.getLong(1);
                if (claves.wasNull() || id <= 0) {
                    throw new SQLException("El identificador generado no es valido.", "HY000");
                }
                return id;
            }
        }
    }

    private static void asignarParametros(PreparedStatement sentencia, double[] parametros) throws SQLException {
        for (int indice = 0; indice < parametros.length; indice++) {
            sentencia.setDouble(indice + 1, parametros[indice]);
        }
    }

    private static void validarConexion(Connection conexion) throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            throw new SQLException("La conexion no esta disponible.", "08003");
        }
    }

    /** El DAO debe cerrar el ResultSet y la sentencia con try-with-resources. */
    public static ResultSet ejecutarQuery(PreparedStatement sentencia) throws SQLException {
        return sentencia.executeQuery();
    }
}

package object_oriented_programming.practice_formas05.dl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import object_oriented_programming.practice_formas05.utils.Utils;

public final class Connector {
    private Connector() {
    }

    /** El llamador debe cerrar la conexion cuando termine la operacion. */
    public static Connection getConnection() throws SQLException {
        Properties configuracion;
        try {
            configuracion = Utils.leerPropiedades();
        } catch (IOException error) {
            throw new SQLException("No se pudo cargar la configuracion local de MySQL.", "08001", error);
        }
        return DBAccess.abrirConexion(configuracion);
    }
}

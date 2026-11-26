package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Objects;
import object_oriented_programming.practice_formas05.bl.entities.Rectangulo;
import object_oriented_programming.practice_formas05.dl.Connector;
import object_oriented_programming.practice_formas05.dl.DBAccess;

public final class RectanguloDAO {
    private static final String SQL_INSERT = "INSERT INTO rectangulos (base, altura) VALUES (?, ?)";

    private RectanguloDAO() {
    }

    public static void insertar(Rectangulo rectangulo) throws SQLException {
        Objects.requireNonNull(rectangulo, "La entidad es obligatoria.");
        try (Connection conexion = Connector.getConnection()) {
            int filas = DBAccess.ejecutarStatement(conexion, SQL_INSERT, rectangulo.getBase(), rectangulo.getAltura());
            if (filas != 1) {
                throw new SQLException("La insercion no afecto exactamente una fila.", "HY000");
            }
        }
    }

    /** Participa en una transaccion del llamador, sin cerrar su conexion. */
    public static long insertar(Connection conexion, Rectangulo rectangulo) throws SQLException {
        Objects.requireNonNull(rectangulo, "El rectangulo es obligatorio.");
        return DBAccess.ejecutarInsert(conexion, SQL_INSERT, rectangulo.getBase(), rectangulo.getAltura());
    }
}

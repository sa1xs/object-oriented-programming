package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Objects;
import object_oriented_programming.practice_formas05.bl.entities.Circulo;
import object_oriented_programming.practice_formas05.dl.Connector;
import object_oriented_programming.practice_formas05.dl.DBAccess;

public final class CirculoDAO {
    private CirculoDAO() {
    }

    public static void insertar(Circulo circulo) throws SQLException {
        Objects.requireNonNull(circulo, "El circulo es obligatorio.");
        String sql = "INSERT INTO circulos (radio) VALUES (?)";
        // MySQL genera el ID. Esta operacion aun no necesita recuperarlo.
        try (Connection conexion = Connector.getConnection()) {
            int filas = DBAccess.ejecutarStatement(conexion, sql, circulo.getRadio());
            if (filas != 1) {
                throw new SQLException("La insercion no afecto exactamente una fila.", "HY000");
            }
        }
    }

    /** Inserta una base dentro de la transaccion del cilindro y devuelve su ID. */
    public static long insertar(Connection conexion, Circulo circulo) throws SQLException {
        Objects.requireNonNull(circulo, "El circulo es obligatorio.");
        return DBAccess.ejecutarInsert(conexion, "INSERT INTO circulos (radio) VALUES (?)", circulo.getRadio());
    }
}

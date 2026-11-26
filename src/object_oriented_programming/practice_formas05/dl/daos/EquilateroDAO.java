package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Objects;
import object_oriented_programming.practice_formas05.bl.entities.Equilatero;
import object_oriented_programming.practice_formas05.dl.Connector;
import object_oriented_programming.practice_formas05.dl.DBAccess;

public final class EquilateroDAO {
    private static final String SQL_INSERT = "INSERT INTO equilateros (lado) VALUES (?)";

    private EquilateroDAO() {
    }

    public static void insertar(Equilatero equilatero) throws SQLException {
        Objects.requireNonNull(equilatero, "La entidad es obligatoria.");
        try (Connection conexion = Connector.getConnection()) {
            int filas = DBAccess.ejecutarStatement(conexion, SQL_INSERT, equilatero.getLado());
            if (filas != 1) {
                throw new SQLException("La insercion no afecto exactamente una fila.", "HY000");
            }
        }
    }
}

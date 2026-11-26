package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Objects;
import object_oriented_programming.practice_formas05.bl.entities.Isosceles;
import object_oriented_programming.practice_formas05.dl.Connector;
import object_oriented_programming.practice_formas05.dl.DBAccess;

public final class IsoscelesDAO {
    private static final String SQL_INSERT = "INSERT INTO isosceles (lado_igual, base) VALUES (?, ?)";

    private IsoscelesDAO() {
    }

    public static void insertar(Isosceles isosceles) throws SQLException {
        Objects.requireNonNull(isosceles, "La entidad es obligatoria.");
        try (Connection conexion = Connector.getConnection()) {
            int filas = DBAccess.ejecutarStatement(conexion, SQL_INSERT, isosceles.getLadoIgual(), isosceles.getBase());
            if (filas != 1) {
                throw new SQLException("La insercion no afecto exactamente una fila.", "HY000");
            }
        }
    }
}

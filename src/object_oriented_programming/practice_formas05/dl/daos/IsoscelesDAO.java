package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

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

    public static ArrayList<RegistroForma<Isosceles>> listar() throws SQLException {
        ArrayList<RegistroForma<Isosceles>> resultado = new ArrayList<>();
        String sql = "SELECT id, lado_igual, base FROM isosceles ORDER BY id";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
            while (registros.next()) {
                Isosceles forma = new Isosceles(registros.getDouble("lado_igual"), registros.getDouble("base"));
                resultado.add(new RegistroForma<>(registros.getLong("id"), forma));
            }
        } catch (IllegalArgumentException error) {
            throw new SQLException("Hay datos geometricos invalidos en Isosceles.", "22000", error);
        }
        return resultado;
    }

}

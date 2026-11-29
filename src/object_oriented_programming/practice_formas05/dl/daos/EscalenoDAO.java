package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Objects;
import object_oriented_programming.practice_formas05.bl.entities.Escaleno;
import object_oriented_programming.practice_formas05.dl.Connector;
import object_oriented_programming.practice_formas05.dl.DBAccess;

public final class EscalenoDAO {
    private static final String SQL_INSERT = "INSERT INTO escalenos (lado_a, lado_b, lado_c) VALUES (?, ?, ?)";

    private EscalenoDAO() {
    }

    public static void insertar(Escaleno escaleno) throws SQLException {
        Objects.requireNonNull(escaleno, "La entidad es obligatoria.");
        try (Connection conexion = Connector.getConnection()) {
            int filas = DBAccess.ejecutarStatement(conexion, SQL_INSERT, escaleno.getLadoA(), escaleno.getLadoB(), escaleno.getLadoC());
            if (filas != 1) {
                throw new SQLException("La insercion no afecto exactamente una fila.", "HY000");
            }
        }
    }

    public static ArrayList<RegistroForma<Escaleno>> listar() throws SQLException {
        ArrayList<RegistroForma<Escaleno>> resultado = new ArrayList<>();
        String sql = "SELECT id, lado_a, lado_b, lado_c FROM escalenos ORDER BY id";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
            while (registros.next()) {
                Escaleno forma = new Escaleno(registros.getDouble("lado_a"), registros.getDouble("lado_b"), registros.getDouble("lado_c"));
                resultado.add(new RegistroForma<>(registros.getLong("id"), forma));
            }
        } catch (IllegalArgumentException error) {
            throw new SQLException("Hay datos geometricos invalidos en Escaleno.", "22000", error);
        }
        return resultado;
    }

}

package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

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

    public static ArrayList<RegistroForma<Equilatero>> listar() throws SQLException {
        ArrayList<RegistroForma<Equilatero>> resultado = new ArrayList<>();
        String sql = "SELECT e.id, e.lado FROM equilateros e WHERE NOT EXISTS (SELECT 1 FROM tetraedros t WHERE t.id_cara = e.id) ORDER BY e.id";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
            while (registros.next()) {
                Equilatero forma = new Equilatero(registros.getDouble("lado"));
                resultado.add(new RegistroForma<>(registros.getLong("id"), forma));
            }
        } catch (IllegalArgumentException error) {
            throw new SQLException("Hay datos geometricos invalidos en Equilatero.", "22000", error);
        }
        return resultado;
    }

}

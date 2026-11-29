package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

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

    public static ArrayList<RegistroForma<Circulo>> listar() throws SQLException {
        ArrayList<RegistroForma<Circulo>> resultado = new ArrayList<>();
        String sql = "SELECT c.id, c.radio FROM circulos c WHERE NOT EXISTS (SELECT 1 FROM cilindros ci WHERE ci.id_base = c.id) ORDER BY c.id";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
            while (registros.next()) {
                Circulo forma = new Circulo(registros.getDouble("radio"));
                resultado.add(new RegistroForma<>(registros.getLong("id"), forma));
            }
        } catch (IllegalArgumentException error) {
            throw new SQLException("Hay datos geometricos invalidos en Circulo.", "22000", error);
        }
        return resultado;
    }

    public static boolean existeIndependiente(long id) throws SQLException {
        String sql = "SELECT c.id, c.radio FROM circulos c WHERE NOT EXISTS (SELECT 1 FROM cilindros ci WHERE ci.id_base = c.id) AND c.id = ?";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setLong(1, id);
            try (ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
                return registros.next();
            }
        }
    }

}

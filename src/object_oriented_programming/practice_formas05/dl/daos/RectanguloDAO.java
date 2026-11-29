package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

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

    public static ArrayList<RegistroForma<Rectangulo>> listar() throws SQLException {
        ArrayList<RegistroForma<Rectangulo>> resultado = new ArrayList<>();
        String sql = "SELECT r.id, r.base, r.altura FROM rectangulos r WHERE NOT EXISTS (SELECT 1 FROM cilindros ci WHERE ci.id_lateral = r.id) ORDER BY r.id";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
            while (registros.next()) {
                Rectangulo forma = new Rectangulo(registros.getDouble("base"), registros.getDouble("altura"));
                resultado.add(new RegistroForma<>(registros.getLong("id"), forma));
            }
        } catch (IllegalArgumentException error) {
            throw new SQLException("Hay datos geometricos invalidos en Rectangulo.", "22000", error);
        }
        return resultado;
    }

}

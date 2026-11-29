package object_oriented_programming.practice_formas05.dl.daos;

import java.sql.ResultSet;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;
import object_oriented_programming.practice_formas05.bl.entities.Circulo;
import object_oriented_programming.practice_formas05.bl.entities.Rectangulo;
import object_oriented_programming.practice_formas05.dl.DBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Objects;
import object_oriented_programming.practice_formas05.bl.entities.Cilindro;
import object_oriented_programming.practice_formas05.dl.Connector;

public final class CilindroDAO {
    private CilindroDAO() {
    }

    public static void insertar(Cilindro cilindro) throws SQLException {
        Objects.requireNonNull(cilindro, "El cilindro es obligatorio.");
        try (Connection conexion = Connector.getConnection()) {
            conexion.setAutoCommit(false);
            try {
                long idBase = CirculoDAO.insertar(conexion, cilindro.getBase());
                long idLateral = RectanguloDAO.insertar(conexion, cilindro.getLateral());
                String sql = "INSERT INTO cilindros (id_base, id_lateral) VALUES (?, ?)";
                try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
                    sentencia.setLong(1, idBase);
                    sentencia.setLong(2, idLateral);
                    if (sentencia.executeUpdate() != 1) {
                        throw new SQLException("No se inserto exactamente un cilindro.", "HY000");
                    }
                }
                conexion.commit();
            } catch (SQLException | RuntimeException error) {
                try {
                    conexion.rollback();
                } catch (SQLException errorRollback) {
                    error.addSuppressed(errorRollback);
                }
                throw error;
            }
            // La conexion es exclusiva de esta operacion y se cierra al salir.
        }
    }

    public static ArrayList<RegistroForma<Cilindro>> listar() throws SQLException {
        ArrayList<RegistroForma<Cilindro>> resultado = new ArrayList<>();
        String sql = "SELECT ci.id, c.radio, r.base AS base_lateral, r.altura FROM cilindros ci JOIN circulos c ON c.id = ci.id_base JOIN rectangulos r ON r.id = ci.id_lateral ORDER BY ci.id";
        try (Connection conexion = Connector.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet registros = DBAccess.ejecutarQuery(sentencia)) {
            while (registros.next()) {
                Cilindro forma = new Cilindro(new Circulo(registros.getDouble("radio")), new Rectangulo(registros.getDouble("base_lateral"), registros.getDouble("altura")));
                resultado.add(new RegistroForma<>(registros.getLong("id"), forma));
            }
        } catch (IllegalArgumentException error) {
            throw new SQLException("Hay datos geometricos invalidos en Cilindro.", "22000", error);
        }
        return resultado;
    }

}

package object_oriented_programming.practice_formas05.bl.logic;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Escaleno;
import object_oriented_programming.practice_formas05.dl.daos.EscalenoDAO;

public class GestorEscaleno {
    public static Escaleno agregarEscaleno(double ladoA, double ladoB, double ladoC) throws SQLException {
        Escaleno escaleno = new Escaleno(ladoA, ladoB, ladoC);
        EscalenoDAO.insertar(escaleno);
        return escaleno;
    }
}

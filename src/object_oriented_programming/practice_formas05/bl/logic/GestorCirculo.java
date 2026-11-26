package object_oriented_programming.practice_formas05.bl.logic;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Circulo;
import object_oriented_programming.practice_formas05.dl.daos.CirculoDAO;

public class GestorCirculo {
    public static Circulo agregarCirculo(double radio) throws SQLException {
        Circulo circulo = new Circulo(radio);
        CirculoDAO.insertar(circulo);
        return circulo;
    }
}

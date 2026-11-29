package object_oriented_programming.practice_formas05.bl.logic;

import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Rectangulo;
import object_oriented_programming.practice_formas05.dl.daos.RectanguloDAO;

public class GestorRectangulo {
    public static Rectangulo agregarRectangulo(double base, double altura) throws SQLException {
        Rectangulo rectangulo = new Rectangulo(base, altura);
        RectanguloDAO.insertar(rectangulo);
        return rectangulo;
    }

    public static ArrayList<RegistroForma<Rectangulo>> listar() throws SQLException {
        return RectanguloDAO.listar();
    }

}

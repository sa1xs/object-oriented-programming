package object_oriented_programming.practice_formas05.bl.logic;

import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Isosceles;
import object_oriented_programming.practice_formas05.dl.daos.IsoscelesDAO;

public class GestorIsosceles {
    public static Isosceles agregarIsosceles(double ladoIgual, double base) throws SQLException {
        Isosceles isosceles = new Isosceles(ladoIgual, base);
        IsoscelesDAO.insertar(isosceles);
        return isosceles;
    }

    public static ArrayList<RegistroForma<Isosceles>> listar() throws SQLException {
        return IsoscelesDAO.listar();
    }

}

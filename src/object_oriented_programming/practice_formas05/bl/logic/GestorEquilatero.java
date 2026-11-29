package object_oriented_programming.practice_formas05.bl.logic;

import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Equilatero;
import object_oriented_programming.practice_formas05.dl.daos.EquilateroDAO;

public class GestorEquilatero {
    public static Equilatero agregarEquilatero(double lado) throws SQLException {
        Equilatero equilatero = new Equilatero(lado);
        EquilateroDAO.insertar(equilatero);
        return equilatero;
    }

    public static ArrayList<RegistroForma<Equilatero>> listar() throws SQLException {
        return EquilateroDAO.listar();
    }

}

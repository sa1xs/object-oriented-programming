package object_oriented_programming.practice_formas05.bl.logic;

import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Circulo;
import object_oriented_programming.practice_formas05.dl.daos.CirculoDAO;

public class GestorCirculo {
    public static Circulo agregarCirculo(double radio) throws SQLException {
        Circulo circulo = new Circulo(radio);
        CirculoDAO.insertar(circulo);
        return circulo;
    }

    public static ArrayList<RegistroForma<Circulo>> listar() throws SQLException {
        return CirculoDAO.listar();
    }

    public static boolean existeCirculoIndependiente(long id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        return CirculoDAO.existeIndependiente(id);
    }

}

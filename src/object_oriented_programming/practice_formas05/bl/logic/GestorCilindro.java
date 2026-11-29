package object_oriented_programming.practice_formas05.bl.logic;

import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Cilindro;
import object_oriented_programming.practice_formas05.bl.entities.Circulo;
import object_oriented_programming.practice_formas05.bl.entities.Rectangulo;
import object_oriented_programming.practice_formas05.dl.daos.CilindroDAO;

public class GestorCilindro {
    public static Cilindro agregarCilindro(double radio, double altura) throws SQLException {
        Circulo base = new Circulo(radio);
        Rectangulo lateral = new Rectangulo(base.calcularPerimetro(), altura);
        Cilindro cilindro = new Cilindro(base, lateral);
        CilindroDAO.insertar(cilindro);
        return cilindro;
    }

    public static ArrayList<RegistroForma<Cilindro>> listar() throws SQLException {
        return CilindroDAO.listar();
    }

}

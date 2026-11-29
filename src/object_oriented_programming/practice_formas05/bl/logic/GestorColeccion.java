package object_oriented_programming.practice_formas05.bl.logic;

import java.sql.SQLException;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.*;

public final class GestorColeccion {
    private GestorColeccion() { }

    private static Coleccion cargarCuerpos() throws SQLException {
        Coleccion coleccion = new Coleccion();
        ArrayList<Cuerpo> cuerpos = new ArrayList<>();
        for (RegistroForma<? extends Cuerpo> registro : GestorCuerpo.listarCuerpos()) {
            cuerpos.add(registro.getForma());
        }
        coleccion.setCuerpos(cuerpos);
        return coleccion;
    }

    private static Coleccion cargar() throws SQLException {
        Coleccion coleccion = cargarCuerpos();
        ArrayList<Figura> figuras = new ArrayList<>();
        for (RegistroForma<? extends Figura> registro : GestorFigura.listarFiguras()) {
            figuras.add(registro.getForma());
        }
        coleccion.setFiguras(figuras);
        return coleccion;
    }

    public static double calcularAreaTotal() throws SQLException {
        return cargar().calcularAreaTotal();
    }

    public static double calcularPerimetroTotal() throws SQLException {
        return cargar().calcularPerimetroTotal();
    }

    public static double calcularVolumenTotal() throws SQLException {
        return cargarCuerpos().calcularVolumenTotal();
    }
}

package object_oriented_programming.practice_formas05.bl.logic;

import java.sql.SQLException;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.Figura;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

public final class GestorFigura {
    private GestorFigura() { }

    public static ArrayList<RegistroForma<? extends Figura>> listarFiguras() throws SQLException {
        ArrayList<RegistroForma<? extends Figura>> figuras = new ArrayList<>();
        figuras.addAll(GestorCirculo.listar());
        figuras.addAll(GestorRectangulo.listar());
        figuras.addAll(GestorEquilatero.listar());
        figuras.addAll(GestorIsosceles.listar());
        figuras.addAll(GestorEscaleno.listar());
        return figuras;
    }
}

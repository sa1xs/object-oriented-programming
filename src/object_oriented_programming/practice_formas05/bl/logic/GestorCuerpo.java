package object_oriented_programming.practice_formas05.bl.logic;

import java.sql.SQLException;
import java.util.ArrayList;
import object_oriented_programming.practice_formas05.bl.entities.Cuerpo;
import object_oriented_programming.practice_formas05.bl.entities.RegistroForma;

public final class GestorCuerpo {
    private GestorCuerpo() { }

    public static ArrayList<RegistroForma<? extends Cuerpo>> listarCuerpos() throws SQLException {
        ArrayList<RegistroForma<? extends Cuerpo>> cuerpos = new ArrayList<>();
        cuerpos.addAll(GestorCilindro.listar());
        return cuerpos;
    }
}

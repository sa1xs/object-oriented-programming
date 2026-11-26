package object_oriented_programming.practice_formas05.tl;

import java.io.IOException;
import java.sql.SQLException;
import object_oriented_programming.practice_formas05.bl.entities.Circulo;
import object_oriented_programming.practice_formas05.bl.exceptions.OpcionInvalidaException;
import object_oriented_programming.practice_formas05.bl.logic.GestorCirculo;
import object_oriented_programming.practice_formas05.ui.Menu;

import object_oriented_programming.practice_formas05.bl.entities.Triangulo;
import object_oriented_programming.practice_formas05.bl.entities.Equilatero;
import object_oriented_programming.practice_formas05.bl.entities.Isosceles;
import object_oriented_programming.practice_formas05.bl.logic.GestorRectangulo;
import object_oriented_programming.practice_formas05.bl.logic.GestorEquilatero;
import object_oriented_programming.practice_formas05.bl.logic.GestorIsosceles;
import object_oriented_programming.practice_formas05.bl.logic.GestorEscaleno;
import object_oriented_programming.practice_formas05.bl.logic.GestorCilindro;

public class Controller {
    public static void procesarSeleccionPrincipal(byte seleccion)
            throws IOException, OpcionInvalidaException {
        switch (seleccion) {
            case 0:
                break;
            case 1:
                Menu.menuAgregarFigura();
                break;
            case 2:
                Menu.menuAgregarCuerpo();
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                // Pendientes de implementar en clase.
                break;
            default:
                throw new OpcionInvalidaException("Opcion principal invalida.");
        }
    }

    public static void procesarAgregarFigura(byte seleccion)
            throws IOException, OpcionInvalidaException {
        switch (seleccion) {
            case 0:
                break;
            case 1:
                agregarCirculo();
                break;
            case 2:
                agregarRectangulo();
                break;
            case 3:
                Menu.mostrarMensaje("La insercion de rombos esta pendiente.");
                break;
            case 4:
                agregarTriangulo();
                break;
            default:
                throw new OpcionInvalidaException("Opcion de figura invalida.");
        }
    }

    public static void agregarCirculo() throws IOException {
        while (true) {
            Menu.mostrarMensaje("Ingrese el radio del circulo:");
            try {
                double radio = Double.parseDouble(Menu.leerTexto());
                Circulo circulo = GestorCirculo.agregarCirculo(radio);
                Menu.mostrarMensaje("Circulo guardado correctamente en MySQL: " + circulo);
                break;
            } catch (NumberFormatException error) {
                Menu.mostrarMensaje("El radio debe ser un numero valido.");
            } catch (SQLException error) {
                // Un fallo puede dejar incierto el resultado. Evitar reintentos automaticos.
                Menu.mostrarMensaje("No se pudo confirmar el guardado del circulo en MySQL.");
                Menu.mostrarMensaje("Revise DB.properties, el driver JDBC y la conexion con MySQL.");
                break;
            } catch (IllegalArgumentException error) {
                Menu.mostrarMensaje(error.getMessage());
            }
        }
    }

    public static void procesarAgregarCuerpo(byte seleccion)
            throws IOException, OpcionInvalidaException {
        switch (seleccion) {
            case 0:
                break;
            case 2:
                agregarCilindro();
                break;
            case 1:
            case 3:
            case 4:
                Menu.mostrarMensaje("La insercion de este cuerpo esta pendiente.");
                break;
            default:
                throw new OpcionInvalidaException("Opcion de cuerpo invalida.");
        }
    }

    public static void agregarRectangulo() throws IOException {
        while (true) {
            try {
                double base = leerMedida("Ingrese la base del rectangulo:");
                double altura = leerMedida("Ingrese la altura del rectangulo:");
                GestorRectangulo.agregarRectangulo(base, altura);
                Menu.mostrarMensaje("Rectangulo guardado correctamente en MySQL.");
                break;
            } catch (IllegalArgumentException error) {
                Menu.mostrarMensaje(error.getMessage());
            } catch (SQLException error) {
                mostrarErrorPersistencia();
                break;
            }
        }
    }

    public static void agregarTriangulo() throws IOException {
        while (true) {
            try {
                double ladoA = leerMedida("Ingrese el lado A:");
                double ladoB = leerMedida("Ingrese el lado B:");
                double ladoC = leerMedida("Ingrese el lado C:");
                // La entidad valida la desigualdad triangular y las tres combinaciones de lados iguales.
                Triangulo triangulo = Triangulo.crear(ladoA, ladoB, ladoC);
                if (triangulo instanceof Equilatero) {
                    GestorEquilatero.agregarEquilatero(ladoA);
                } else if (triangulo instanceof Isosceles) {
                    Isosceles isosceles = (Isosceles) triangulo;
                    GestorIsosceles.agregarIsosceles(isosceles.getLadoIgual(), isosceles.getBase());
                } else {
                    GestorEscaleno.agregarEscaleno(ladoA, ladoB, ladoC);
                }
                Menu.mostrarMensaje(triangulo.getClass().getSimpleName() + " guardado correctamente en MySQL.");
                break;
            } catch (IllegalArgumentException error) {
                Menu.mostrarMensaje(error.getMessage());
            } catch (SQLException error) {
                mostrarErrorPersistencia();
                break;
            }
        }
    }

    public static void agregarCilindro() throws IOException {
        while (true) {
            try {
                double radio = leerMedida("Ingrese el radio del cilindro:");
                double altura = leerMedida("Ingrese la altura del cilindro:");
                GestorCilindro.agregarCilindro(radio, altura);
                Menu.mostrarMensaje("Cilindro guardado correctamente en MySQL.");
                break;
            } catch (IllegalArgumentException error) {
                Menu.mostrarMensaje(error.getMessage());
            } catch (SQLException error) {
                mostrarErrorPersistencia();
                break;
            }
        }
    }

    private static double leerMedida(String mensaje) throws IOException {
        Menu.mostrarMensaje(mensaje);
        double medida;
        try {
            medida = Double.parseDouble(Menu.leerTexto());
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("La medida debe ser un numero valido.", error);
        }
        if (!Double.isFinite(medida) || medida <= 0) {
            throw new IllegalArgumentException("La medida debe ser positiva y finita.");
        }
        return medida;
    }

    private static void mostrarErrorPersistencia() {
        Menu.mostrarMensaje("No se pudo confirmar el guardado en MySQL.");
        Menu.mostrarMensaje("Revise la conexion y los registros antes de reintentar.");
    }
}

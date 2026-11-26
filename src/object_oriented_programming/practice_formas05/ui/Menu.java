package object_oriented_programming.practice_formas05.ui;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import object_oriented_programming.practice_formas05.bl.exceptions.OpcionInvalidaException;
import object_oriented_programming.practice_formas05.tl.Controller;

public class Menu {
    private static final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    public static String leerTexto() throws IOException {
        String texto = entrada.readLine();
        if (texto == null) {
            throw new EOFException("Fin de la entrada de consola.");
        }
        return texto.trim();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void menuPrincipal() {
        byte seleccion = -1;
        do {
            mostrarMensaje("\nProyectoFormas - Menu principal");
            mostrarMensaje("1. Agregar figura");
            mostrarMensaje("2. Agregar cuerpo");
            for (int opcion = 3; opcion <= 11; opcion++) {
                mostrarMensaje(opcion + ". Opcion pendiente");
            }
            mostrarMensaje("0. Salir");
            try {
                seleccion = leerOpcion((byte) 11);
                Controller.procesarSeleccionPrincipal(seleccion);
            } catch (NumberFormatException error) {
                mostrarMensaje("Debe ingresar un numero entero entre 0 y 11.");
            } catch (OpcionInvalidaException error) {
                mostrarMensaje(error.getMessage());
            } catch (IOException error) {
                mostrarMensaje("Se finaliza la lectura: " + error.getMessage());
                return;
            }
        } while (seleccion != 0);
    }

    public static void menuAgregarFigura() throws IOException {
        byte seleccion = -1;
        do {
            mostrarMensaje("\nAgregar figura");
            mostrarMensaje("1. Agregar circulo");
            mostrarMensaje("2. Agregar rectangulo");
            mostrarMensaje("3. Agregar rombo (pendiente)");
            mostrarMensaje("4. Agregar triangulo");
            mostrarMensaje("0. Regresar al menu principal");
            try {
                seleccion = leerOpcion((byte) 4);
                Controller.procesarAgregarFigura(seleccion);
            } catch (NumberFormatException error) {
                mostrarMensaje("Debe ingresar un numero entero entre 0 y 4.");
            } catch (OpcionInvalidaException error) {
                mostrarMensaje(error.getMessage());
            }
        } while (seleccion != 0);
    }

    public static void menuAgregarCuerpo() throws IOException {
        byte seleccion = -1;
        do {
            mostrarMensaje("\nAgregar cuerpo");
            mostrarMensaje("1. Agregar cubo (pendiente)");
            mostrarMensaje("2. Agregar cilindro");
            mostrarMensaje("3. Agregar tetraedro (pendiente)");
            mostrarMensaje("4. Agregar esfera (pendiente)");
            mostrarMensaje("0. Regresar al menu principal");
            try {
                seleccion = leerOpcion((byte) 4);
                Controller.procesarAgregarCuerpo(seleccion);
            } catch (NumberFormatException error) {
                mostrarMensaje("Debe ingresar un numero entero entre 0 y 4.");
            } catch (OpcionInvalidaException error) {
                mostrarMensaje(error.getMessage());
            }
        } while (seleccion != 0);
    }

    private static byte leerOpcion(byte maximo) throws IOException, OpcionInvalidaException {
        mostrarMensaje("Seleccione una opcion:");
        int seleccion = Integer.parseInt(leerTexto());
        if (seleccion < 0 || seleccion > maximo) {
            throw new OpcionInvalidaException("La opcion debe estar entre 0 y " + maximo + ".");
        }
        return (byte) seleccion;
    }
}

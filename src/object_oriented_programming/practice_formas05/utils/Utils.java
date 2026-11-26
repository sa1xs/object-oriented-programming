package object_oriented_programming.practice_formas05.utils;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class Utils {
    private Utils() {
    }

    /**
     * Lee el archivo local de la practica desde la raiz del repositorio o sus
     * subcarpetas. La propiedad JVM proyectoformas.config permite otra ruta.
     */
    public static Properties leerPropiedades() throws IOException {
        Properties propiedades = new Properties();
        try (Reader lector = Files.newBufferedReader(rutaConfiguracion(), StandardCharsets.UTF_8)) {
            propiedades.load(lector);
        } catch (IllegalArgumentException error) {
            throw new IOException("DB.properties tiene un formato invalido.", error);
        }

        String[] obligatorias = { "db.driver", "db.host", "db.port", "db.database", "db.user", "db.password" };
        for (String nombre : obligatorias) {
            String valor = propiedades.getProperty(nombre);
            if (valor == null || valor.isBlank()) {
                throw new IOException("Complete la propiedad " + nombre + " en DB.properties.");
            }
            // La contrasena se conserva tal como fue escrita, incluidos sus espacios.
            if (!nombre.equals("db.password")) {
                propiedades.setProperty(nombre, valor.trim());
            }
        }

        try {
            int puerto = Integer.parseInt(propiedades.getProperty("db.port"));
            if (puerto < 1 || puerto > 65535) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException error) {
            throw new IOException("db.port debe ser un entero entre 1 y 65535.", error);
        }
        return propiedades;
    }

    private static Path rutaConfiguracion() throws IOException {
        String rutaIndicada = System.getProperty("proyectoformas.config");
        if (rutaIndicada != null && !rutaIndicada.isBlank()) {
            return Path.of(rutaIndicada).toAbsolutePath().normalize();
        }

        Path carpeta = Path.of(System.getProperty("user.dir")).toAbsolutePath();
        while (carpeta != null) {
            Path practica = carpeta.resolve("src/object_oriented_programming/practice_formas05");
            if (Files.isDirectory(practica)) {
                return practica.resolve("DB.properties");
            }
            carpeta = carpeta.getParent();
        }
        throw new IOException("Ejecute desde el repositorio o indique -Dproyectoformas.config con la ruta de DB.properties.");
    }
}

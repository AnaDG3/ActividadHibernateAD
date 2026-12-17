package utils;

import exception.ConcesionarioException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesReader {

    private Properties p;
    private static PropertiesReader instance = null;

    private PropertiesReader() throws ConcesionarioException {
        p = new Properties();

        try (InputStream lector = getClass()
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (lector == null) {
                throw new ConcesionarioException("No se encuentra config.properties en resources."
                );
            }
            p.load(lector);
        } catch (IOException e) {
            throw new ConcesionarioException("Error al leer config.properties: " + e.getMessage());
        }
    }

    public static PropertiesReader getInstance() throws ConcesionarioException {
        if (instance == null) {
            instance = new PropertiesReader();
        }
        return instance;
    }

    public String get(String propiedad) {
        return p.getProperty(propiedad);
    }
}
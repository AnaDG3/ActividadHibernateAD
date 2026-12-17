
package service;

import exception.ConcesionarioException;
import utils.PropertiesReader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    // Guardamos la conexion activa
    private static Connection conexion;


    /**
     * Conexión con SQLite
     *
     * @return
     * @throws SQLException
     * @throws ConcesionarioException
     */
    public static Connection conectarSQLite() throws SQLException, ConcesionarioException {

        // Obtenemos el lector del archivo config.properties
        PropertiesReader p = PropertiesReader.getInstance();

        // Recuperamos la dirección de conexión de SQLite
        String url = p.get("sqlite.url");

        // Comprobamos que la dirección exista y no esté vacía
        if (url == null || url.isBlank()) {
            throw new ConcesionarioException(
                    "No se ha encontrado sqlite.url en config.properties"
            );
        }

        // Cerramos cualquier conexión anterior antes de abrir una nueva
        cerrarConexion();

        // Establecemos la conexión con SQLite.
        conexion = DriverManager.getConnection(url);

        // Devolvemos la conexión establecida.
        return conexion;
    }

    /**
     * Conexión con MySQL
     *
     * @return
     * @throws SQLException
     * @throws ConcesionarioException
     */
    public static Connection conectarMySQL() throws SQLException, ConcesionarioException {

        // Obtenemos el lector del archivo config.properties.
        PropertiesReader p = PropertiesReader.getInstance();

        // Recuperamos los datos necesarios para conectarnos a MySQL.
        String url = p.get("mysql.url");
        String usuario = p.get("mysql.user");
        String password = p.get("mysql.password");

        // Comprobamos que todos los datos de conexión estén configurados.
        if (url == null || usuario == null || password == null) {
            throw new ConcesionarioException("Faltan propiedades de MySQL en config.properties");
        }

        // Cerramos cualquier conexión anterior.
        cerrarConexion();

        // Establecemos la conexión con MySQL utilizando la URL, el usuario y la contraseña
        conexion = DriverManager.getConnection(url, usuario, password);

        // Devolvemos la conexión establecida.
        return conexion;
    }

    /**
     * Comprueba si la conexión funciona
     *
     * @return
     */
    public static boolean probarConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                return false;
            }
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    /**
     * Obtener la conexion para utilizarla desde GestorBD o los DAO
     */
    public static Connection getConexion() {
        if (!probarConexion()) {
            throw new ConcesionarioException("No existe una conexion activa con la base de datos.");
        }
        return conexion;
    }

    /**
     * Cerrar conexion
     */
    public static void cerrarConexion() {

        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
            conexion = null;
        } catch (SQLException e) {
            throw new ConcesionarioException("Error al cerrar la conexion: " + e.getMessage());
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_herencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQLite {

    // Ruta de la base de datos (se creará en la carpeta del proyecto)
    private static final String URL = "jdbc:sqlite:peliculas.db";
    private static Connection instancia;

    // Constructor privado para evitar instanciación externa
    private ConexionSQLite() {}

    public static Connection getConexion() {
        try {
            // Si no hay conexión o se cerró, creamos una nueva
            if (instancia == null || instancia.isClosed()) {
                instancia = DriverManager.getConnection(URL);
                System.out.println("Conexión establecida con SQLite.");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
        }
        return instancia;
    }

    public static void cerrarConexion() {
        try {
            if (instancia != null && !instancia.isClosed()) {
                instancia.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar: " + e.getMessage());
        }
    }
}

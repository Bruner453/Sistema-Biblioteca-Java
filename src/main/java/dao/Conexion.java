package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    
    // Configuración de los parámetros locales de MySQL
    private static final String BD = "biblioteca_universitaria";
    private static final String URL = "jdbc:mysql://localhost:3306/" + BD + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";  
    private static final String CONTRA = "Bruner/543";     

    // Método estático para abrir el puente de conexión
    public static Connection conectar() {
        Connection cn = null;
        try {
            // Carga del Driver JDBC de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(URL, USUARIO, CONTRA);
            System.out.println("JDBC: Conexión establecida con éxito desde el paquete DAO.");
        } catch (ClassNotFoundException e) {
            System.out.println("Error JDBC: No se encontró el conector de MySQL. " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error SQL: Fallo al intentar conectar con la base de datos. " + e.getMessage());
        }
        return cn;
    }
}
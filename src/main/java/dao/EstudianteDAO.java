package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Estudiante;

public class EstudianteDAO {

    // 1. REGISTRO DE ESTRUDIANTE
    public boolean registrar(Estudiante estudiante) {
        String sql = "INSERT INTO estudiante (id_estudiante, nombre, apellido, carrera, correo) VALUES (?, ?, ?, ?, ?)";

        // Uso de try-with-resources para asegurar el cierre automático de conexiones
        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            // se pasan los parámetros de forma segura para evitar inyección SQL
            ps.setString(1, estudiante.getIdEstudiante());
            ps.setString(2, estudiante.getNombre());
            ps.setString(3, estudiante.getApellido());
            ps.setString(4, estudiante.getCarrera());
            ps.setString(5, estudiante.getCorreo());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0; // Retorna verdadero si la inserción fue exitosa

        } catch (SQLException e) {
            System.out.println("Error al registrar estudiante en DAO: " + e.getMessage());
            return false;
        }
    }

    // 2. MODIFICAR(usando id como filtro)
    public boolean modificar(Estudiante estudiante) {
        String sql = "UPDATE estudiante SET nombre=?, apellido=?, carrera=?, correo=? WHERE id_estudiante=?";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            // Asignacion de datos protegidos contra inyeccion SQL
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setString(3, estudiante.getCarrera());
            ps.setString(4, estudiante.getCorreo());
            ps.setString(5, estudiante.getIdEstudiante());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar estudiante en DAO: " + e.getMessage());
            return false;
        }
    }

    // 4. LISTA ESTUDIANTES
    public List<Estudiante> listarTodo() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiante";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            // Recorrido de el conjunto de resultados obtenido de MySQL
            while (rs.next()) {
                Estudiante estudiante = new Estudiante();
                // Mapeamos los datos de la fila de la BD al objeto Java
                estudiante.setIdEstudiante(rs.getString("id_estudiante"));
                estudiante.setNombre(rs.getString("nombre"));
                estudiante.setApellido(rs.getString("apellido"));
                estudiante.setCarrera(rs.getString("carrera"));
                estudiante.setCorreo(rs.getString("correo"));

                lista.add(estudiante); // Almacenamiento el objeto en la lista dinamica
            }

        } catch (SQLException e) {
            System.out.println("Error al listar estudiantes en DAO: " + e.getMessage());
        }
        return lista;
    }

    // BUSCAR ESTUDIANTES(por codigo universitario)
    public Estudiante buscarPorCodigo(String idEstudiante) {
        String sql = "SELECT * FROM estudiante WHERE id_estudiante = ?";
        Estudiante estudiante = null;

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, idEstudiante); // Filtro por código unico
            try (ResultSet rs = ps.executeQuery()) {
                // Si encuentra una coincidencia, se estructura el objeto de retorno
                if (rs.next()) {
                    estudiante = new Estudiante();
                    estudiante.setIdEstudiante(rs.getString("id_estudiante"));
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiante.setApellido(rs.getString("apellido"));
                    estudiante.setCarrera(rs.getString("carrera"));
                    estudiante.setCorreo(rs.getString("correo"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar estudiante en DAO: " + e.getMessage());
        }
        return estudiante; // Devuelve el estudiante encontrado o null si no existe
    }
    
    public boolean eliminar(String idEstudiante) {
        String sql = "DELETE FROM estudiante WHERE id_estudiante = ?";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, idEstudiante);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0; // Retorna verdadero si se eliminó el registro

        } catch (SQLException e) {
            System.out.println("Error al eliminar estudiante en DAO: " + e.getMessage());
            return false;
        }
    }
}

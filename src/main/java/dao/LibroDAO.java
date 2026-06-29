package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Libro;

public class LibroDAO {

    // 1. REGISTRAR UN NUEVO LIBRO 
    public boolean registrar(Libro libro) {
        String sql = "INSERT INTO libro (titulo, autor, isbn, categoria, stock) VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            // Reemplazar los signos de interrogación para evitar inyección SQL
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setString(4, libro.getCategoria());
            ps.setInt(5, libro.getStock());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0; // Si se logra insertar data en al menos una fila devuelve verdadero

        } catch (SQLException e) {
            System.out.println("Error al registrar libro en DAO: " + e.getMessage());
            return false;
        }
    }

    // 2. MODIFICAR DATOS DE UN LIBRO EXISTENTE
    public boolean modificar(Libro libro) {
        String sql = "UPDATE libro SET titulo=?, autor=?, isbn=?, categoria=?, stock=? WHERE id_libro=?";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            // Reemplazaar los signos de interrogacion para evitar inyeccion SQL
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setString(4, libro.getCategoria());
            ps.setInt(5, libro.getStock());
            ps.setInt(6, libro.getIdLibro()); // Filtro por ID

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar libro en DAO: " + e.getMessage());
            return false;
        }
    }

    // 3. ELIMINAR UN LIBRO 
    public boolean eliminar(int idLibro) {
        String sql = "DELETE FROM libro WHERE id_libro = ?";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idLibro);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar libro en DAO: " + e.getMessage());
            return false;
        }
    }

    // 4. LISTA DE TODOS LOS LIBROS
    public List<Libro> listarTodo() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libro";

        try (Connection cn = Conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            //recorrido
            while (rs.next()) {
                Libro libro = new Libro();
                libro.setIdLibro(rs.getInt("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setCategoria(rs.getString("categoria"));
                libro.setStock(rs.getInt("stock"));

                lista.add(libro);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar libros en DAO: " + e.getMessage());
        }
        return lista;
    }
}

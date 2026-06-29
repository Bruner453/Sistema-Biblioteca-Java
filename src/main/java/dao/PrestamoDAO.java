package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Prestamo;

public class PrestamoDAO {

    // Registrar un nuevo préstamo en el sistema
    public boolean registrarPrestamo(String idEstudiante, int idLibro, String fechaSalida, String fechaDevolucion) {
        String sqlInsert = "INSERT INTO prestamo (id_libro, id_estudiante, fecha_salida, fecha_devolucion, estado) VALUES (?, ?, ?, ?, 'Activo')";
        String sqlUpdateStock = "UPDATE libro SET stock = stock - 1 WHERE id_libro = ? AND stock > 0";
        
        Connection cn = null;
        try {
            cn = Conexion.conectar();
            // Desactivacion el autocommit para manejar ambas operaciones como una sola transacción única
            cn.setAutoCommit(false);
            
            // 1. Intento de  actualizar el stock del libro restando una unidad
            try (PreparedStatement psStock = cn.prepareStatement(sqlUpdateStock)) {
                psStock.setInt(1, idLibro);
                int filasStock = psStock.executeUpdate();
                
                // Si no se afectaron filas, significa que el libro no tiene stock disponible
                if (filasStock == 0) {
                    cn.rollback();
                    return false;
                }
            }
            
            // 2. Insercion el registro del préstamo 
            try (PreparedStatement psInsert = cn.prepareStatement(sqlInsert)) {
                psInsert.setInt(1, idLibro);
                psInsert.setString(2, idEstudiante);
                psInsert.setString(3, fechaSalida);
                psInsert.setString(4, fechaDevolucion);
                psInsert.executeUpdate();
            }
            
            // Confirmación de transaccion
            cn.commit();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error al procesar préstamo en DAO: " + e.getMessage());
            if (cn != null) {
                try {
                    cn.rollback(); // Cancelamos la operación en caso de fallo técnico
                } catch (SQLException ex) {
                    System.out.println("Error al ejecutar rollback: " + ex.getMessage());
                }
            }
            return false;
        } finally {
            if (cn != null) {
                try { cn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
    }

    // Procesa la devolución de un libro cambiando su estado e incrementando el stock
    public boolean devolverLibro(int idPrestamo, int idLibro) {
        String sqlUpdatePrestamo = "UPDATE prestamo SET estado = 'Devuelto' WHERE id_prestamo = ?";
        String sqlUpdateStock = "UPDATE libro SET stock = stock + 1 WHERE id_libro = ?";
        
        Connection cn = null;
        try {
            cn = Conexion.conectar();
            cn.setAutoCommit(false);
            
            // 1. Cambiamos el estado del préstamo a devuelto
            try (PreparedStatement psPrestamo = cn.prepareStatement(sqlUpdatePrestamo)) {
                psPrestamo.setInt(1, idPrestamo);
                psPrestamo.executeUpdate();
            }
            
            // 2. Devolvemos la unidad correspondiente al stock del libro
            try (PreparedStatement psStock = cn.prepareStatement(sqlUpdateStock)) {
                psStock.setInt(1, idLibro);
                psStock.executeUpdate();
            }
            
            cn.commit();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error al procesar devolución en DAO: " + e.getMessage());
            if (cn != null) {
                try { cn.rollback(); } catch (SQLException ex) { System.out.println(ex.getMessage()); }
            }
            return false;
        } finally {
            if (cn != null) {
                try { cn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
    }

    // Obtiene una lista detallada de los préstamos que siguen activos
    public List<Prestamo> listarPrestamosActivos() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamo WHERE estado = 'Activo'";
        
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Prestamo prestamo = new Prestamo();
                prestamo.setIdPrestamo(rs.getInt("id_prestamo"));
                prestamo.setIdLibro(rs.getInt("id_libro"));
                prestamo.setIdEstudiante(rs.getString("id_estudiante"));
                prestamo.setFechaSalida(rs.getString("fecha_salida"));
                prestamo.setFechaDevolucion(rs.getString("fecha_devolucion"));
                prestamo.setEstado(rs.getString("estado"));
                
                lista.add(prestamo);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al listar préstamos activos en DAO: " + e.getMessage());
        }
        return lista;
    }
}
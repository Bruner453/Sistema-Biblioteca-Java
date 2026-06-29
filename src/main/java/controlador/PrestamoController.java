package controlador;

import dao.PrestamoDAO;
import dao.EstudianteDAO;
import java.util.List;
import modelo.Prestamo;

public class PrestamoController {

    private final PrestamoDAO prestamoDao;
    private final EstudianteDAO estudianteDao; 

    public PrestamoController() {
        this.prestamoDao = new PrestamoDAO();
        this.estudianteDao = new EstudianteDAO();
    }

    // 1. VALIDAR Y REGISTRAR PRESTAMO (comprobar existencia de llaves y stock)
    public String realizarPrestamo(String idEstudiante, int idLibro, String fechaSalida, String fechaDevolucion) {
        if (idEstudiante.trim().isEmpty() || fechaSalida.trim().isEmpty() || fechaDevolucion.trim().isEmpty()) {
            return "Todos los campos de fecha y estudiante son obligatorios";
        }
        if (estudianteDao.buscarPorCodigo(idEstudiante.trim()) == null) {
            return "El codigo de estudiante no existe en el sistema";
        }

        boolean exito = prestamoDao.registrarPrestamo(idEstudiante.trim(), idLibro, fechaSalida.trim(), fechaDevolucion.trim());

        if (exito) {
            return "Prestamo registrado correctamente y stock actualizado";
        } else {
            return "Error al procesar prestamo (verifique si el libro seleccionado cuenta con stock disponible)";
        }
    }

    // 2. PROCESAR DEVOLUCION (cambiar estado a devuelto y restaurar stock)
    public String procesarDevolucion(int idPrestamo, int idLibro) {
        boolean exito = prestamoDao.devolverLibro(idPrestamo, idLibro);

        if (exito) {
            return "Devolucion procesada con exito y stock restaurado";
        } else {
            return "Error critico al intentar registrar la devolucion";
        }
    }

    // 3. RETORNAR ACTIVOS (obtener lista de prestamos no devueltos)
    public List<Prestamo> listarPrestamosActivos() {
        return prestamoDao.listarPrestamosActivos();
    }
}
package controlador;

import dao.EstudianteDAO;
import java.util.List;
import modelo.Estudiante;

public class EstudianteController {

    private final EstudianteDAO estudianteDao;

    public EstudianteController() {
        this.estudianteDao = new EstudianteDAO();
    }

    // 1. VALIDAR Y REGISTRAR (comprobar campos vacios y codigo utp unico)
    public String registrarEstudiante(String idEstudiante, String nombre, String apellido, String carrera, String correo) {
        // Validacion de campos obligatorios
        if (idEstudiante.trim().isEmpty() || nombre.trim().isEmpty() || apellido.trim().isEmpty() || carrera.trim().isEmpty() || correo.trim().isEmpty()) {
            return "Todos los campos son obligatorios";
        }

        // Validacion de longitud del codigo universitario
        if (idEstudiante.trim().length() < 4) {
            return "El codigo de estudiante no es valido";
        }

        // Validacion para verificar que no exista duplicidad
        if (estudianteDao.buscarPorCodigo(idEstudiante.trim()) != null) {
            return "El estudiante con este codigo ya se encuentra registrado";
        }

        // Creacion del objeto y llamada al dao
        Estudiante estudiante = new Estudiante(idEstudiante.trim(), nombre.trim(), apellido.trim(), carrera.trim(), correo.trim());

        if (estudianteDao.registrar(estudiante)) {
            return "Estudiante registrado exitosamente";
        } else {
            return "Error al guardar el registro en la base de datos";
        }
    }

    // 2. VALIDAR Y MODIFICAR (por id de estudiante existente)
    public String modificarEstudiante(String idEstudiante, String nombre, String apellido, String carrera, String correo) {
        if (nombre.trim().isEmpty() || apellido.trim().isEmpty() || carrera.trim().isEmpty() || correo.trim().isEmpty()) {
            return "Todos los campos obligatorios deben ser completados";
        }

        Estudiante estudiante = new Estudiante(idEstudiante.trim(), nombre.trim(), apellido.trim(), carrera.trim(), correo.trim());

        if (estudianteDao.modificar(estudiante)) {
            return "Datos del estudiante actualizados correctamente";
        } else {
            return "Error al intentar actualizar la informacion";
        }
    }

    // 3. BUSCAR POR CODIGO (verificar existencia previa)
    public Estudiante buscarEstudiante(String idEstudiante) {
        if (idEstudiante.trim().isEmpty()) {
            return null;
        }
        return estudianteDao.buscarPorCodigo(idEstudiante.trim());
    }

    // 4. RETORNAR LISTA (para rellenar la tabla visual)
    public List<Estudiante> listarEstudiantes() {
        return estudianteDao.listarTodo();
    }
}
package controlador;

import dao.LibroDAO;
import java.util.List;
import modelo.Libro;

public class LibroController {

    private final LibroDAO libroDao;

    public LibroController() {
        this.libroDao = new LibroDAO();
    }

    // 1. VALIDAR Y REGISTRAR (comprobar campos vacios y stock positivo)
    public String registrarLibro(String titulo, String autor, String isbn, String categoria, String stockStr) {
        // Validacion de campos obligatorios
        if (titulo.trim().isEmpty() || autor.trim().isEmpty() || isbn.trim().isEmpty() || categoria.trim().isEmpty()) {
            return "Todos los campos son obligatorios";
        }

        // Validacion de formato numerico para el stock
        int stock;
        try {
            stock = Integer.parseInt(stockStr);
            if (stock < 0) {
                return "El stock no puede ser un numero negativo";
            }
        } catch (NumberFormatException e) {
            return "El stock debe ser un numero valido";
        }

        // Creacion del objeto y llamada al dao
        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setIsbn(isbn);
        libro.setCategoria(categoria);
        libro.setStock(stock);

        if (libroDao.registrar(libro)) {
            return "Libro registrado exitosamente";
        } else {
            return "Error al registrar el libro (verifique si el ISBN ya existe)";
        }
    }

    // 2. VALIDAR Y MODIFICAR (por id de libro existente)
    public String modificarLibro(int idLibro, String titulo, String autor, String isbn, String categoria, String stockStr) {
        if (titulo.trim().isEmpty() || autor.trim().isEmpty() || isbn.trim().isEmpty() || categoria.trim().isEmpty()) {
            return "Todos los campos son obligatorios";
        }

        int stock;
        try {
            stock = Integer.parseInt(stockStr);
            if (stock < 0) {
                return "El stock no puede ser negativo";
            }
        } catch (NumberFormatException e) {
            return "El stock debe ser un numero valido";
        }

        Libro libro = new Libro(idLibro, titulo, autor, isbn, categoria, stock);

        if (libroDao.modificar(libro)) {
            return "Libro actualizado exitosamente";
        } else {
            return "Error al actualizar el libro";
        }
    }

    // 3. ELIMINAR REGISTRO (por id unico)
    public String eliminarLibro(int idLibro) {
        if (libroDao.eliminar(idLibro)) {
            return "Libro eliminado exitosamente";
        } else {
            return "Error al eliminar el libro (puede estar asociado a un prestamo activo)";
        }
    }

    // 4. RETORNAR LISTA (para rellenar la tabla visual)
    public List<Libro> listarLibros() {
        return libroDao.listarTodo();
    }
}

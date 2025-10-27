package dao;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface InterfazDAOGenerica<T, K> {
    Optional<T> mostrarPorID(K id) throws SQLException;
    List<T> mostrarTodos() throws SQLException;
    void insertar(T entity) throws SQLException;
    void modificar(T entity) throws SQLException;
    void borrar(K id) throws SQLException;
}

package dao;
import java.sql.Connection;

public abstract class DAOAbstracto<T, K> implements InterfazDAOGenerica<T, K> {
    protected final Connection conn;

    public DAOAbstracto(Connection conn) {
        this.conn = conn;
    }
}
package finance.daoImpl;


import finance.database.SingleConnexion;
import java.sql.Connection;
import java.sql.SQLException;

public abstract class AbstractDAO {

    protected Connection connection;

    public AbstractDAO() throws SQLException {
        this.connection = SingleConnexion.getConnection();
    }
}
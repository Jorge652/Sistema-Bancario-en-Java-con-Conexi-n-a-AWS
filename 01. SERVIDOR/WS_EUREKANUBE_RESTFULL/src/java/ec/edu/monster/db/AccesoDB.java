package ec.edu.monster.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ckan1
 */
public class AccesoDB {
    private static final String URL = "jdbc:mysql://eurekabankr.cxaa6wgwcpa1.us-east-2.rds.amazonaws.com:3306/eurekabank?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "Password.1234n1";
    
    public AccesoDB() {
    }
    
    public static Connection getConnection() throws SQLException {
        Connection cn = null;
        try {
            String driver = "com.mysql.cj.jdbc.Driver";
            Class.forName(driver).newInstance();
            cn = DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new SQLException("ERROR en la conexión: " + e.getMessage(), e);
        } catch (ClassNotFoundException e) {
            throw new SQLException("ERROR: Driver no encontrado", e);
        } catch (Exception e) {
            throw new SQLException("ERROR desconocido: " + e.getMessage(), e);
        }
        return cn;
    }
}

package com.eydimar.eydicot.database;
import java.sql.Connection;
/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 11/08/2026
 */

public interface ConnectionPool {
    Connection getConnection();
    boolean releaseConnection(Connection connection);
    String getUrl();
    String getUser();
    String getPassword();
}

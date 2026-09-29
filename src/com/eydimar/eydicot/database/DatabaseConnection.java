
package com.eydimar.eydicot.database;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 11/08/2026
 */

public final class DatabaseConnection {
    private static volatile DatabaseConnectionPool connectionPool;
    
    private DatabaseConnection(){}
    
    public static synchronized void init(){
        if(connectionPool != null){
            throw new IllegalStateException("Database pool is already initialized");
        }
        connectionPool = new DatabaseConnectionPool();
    }
    
    public static Connection getDatabaseConnection() throws SQLException{
        DatabaseConnectionPool cnxPool = connectionPool;
        if (cnxPool == null){
            throw new IllegalStateException("Call init first.");
        }
        
        return cnxPool.getConnection();
    }
    
    public static synchronized void shutdown(){
        if(connectionPool != null){
            try{
                connectionPool.close();
            }catch(Exception ex){
                //Make a logger
                
                System.out.println(String.format("Error closing pool connections: %s", ex.getMessage()));
            }
            connectionPool = null;
        }
    }
    
    
}

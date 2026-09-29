package com.eydimar.eydicot.database;

import com.eydimar.eydicot.config.EydicotConfig;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.ResultSetMetaData;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import java.sql.SQLException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 01/07/2026
 */

public final class DatabaseConnectionPool implements AutoCloseable {

    //static final String DATABASE_URL ="jdbc:postgresql://192.168.0.120:5432/eydicot"; //change in an .env file
    private EydicotConfig config = EydicotConfig.getInstance();
    private String DATABASE_URL = "jdbc:postgresql://#HOST#:#PORT#/#DATABASE#";
    private final String queryStatement = "select crud.f_proxy_mapper('%s' :: jsonb)";
    private Connection connection = null;
    private Statement statement = null;
    private ResultSet resultSet = null;
    private long timeoutMs ;
    private final int maxPoolSize = 10;
    private final BlockingQueue<Connection> idle = new ArrayBlockingQueue<>(maxPoolSize);
    private final AtomicInteger total = new AtomicInteger();
    private volatile boolean closed;

    public DatabaseConnectionPool() {
        super();
        this.timeoutMs = this.config.getTimeout();
    }

    
    public Connection getConnection() throws SQLException {
        long deadLine = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs);
        String dbUrl = this.buildDatabaseConnectionString();
        while(true){
            if (closed) throw new SQLException("Database Pool is closed.");
            
            Connection real = idle.poll();
            if(real == null){
                if(reservePoolSlot()){
                 try {
                     String dbUser = this.config.getDatabase().getUser();
                     String dbPassword = this.config.getDatabase().getPassword();
                        real = DriverManager.getConnection(dbUrl, dbUser, "19_AUg_1998");
                    } catch (SQLException | RuntimeException e) {
                        total.decrementAndGet();
                        throw e;
                    }   
                }
                else{
                 long remaining = deadLine - System.nanoTime();
                    if (remaining <= 0) throw new SQLException("Timed out waiting for a connection");
                    try {
                        real = idle.poll(remaining, TimeUnit.NANOSECONDS);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new SQLException("Interrupted while waiting for a connection", e);
                    }
                    if (real == null) throw new SQLException("Timed out waiting for a connection");
                }
            }
            
            if (isHealthy(real)) return wrap(real);
            this.discardConnection(real); 
        }
    
    }
    
    private boolean reservePoolSlot(){
        while(true){
            int n = this.total.get();
            if (n == this.maxPoolSize) return false;//10
            if (this.total.compareAndSet(n, n + 1)) return true;
        }
    }
    
    private boolean isHealthy(Connection cnx){
        try{
            return !cnx.isClosed() & cnx.isValid(2);
        }catch(SQLException ex){
            return false;
        }
    }
    
    private void discardConnection(Connection cnx){
        try{
            cnx.close();
        }catch(SQLException ex){
        }finally{
            this.total.decrementAndGet();
        }
    }
    
    private void release(Connection cnx){
        try{
            if (!cnx.getAutoCommit()) cnx.rollback();
            cnx.setAutoCommit(true);
        }catch(SQLException ex){
            this.discardConnection(cnx);
            return ;
        }
        
        if (this.closed || !idle.offer(cnx)) this.discardConnection(cnx);
        
        
    }
    
    private Connection wrap(Connection cnx){
        AtomicBoolean returned = new AtomicBoolean(false);
        InvocationHandler handler = (proxy, method, args)->{
        String name = method.getName();
            if (name.equals("close")) {
                if (returned.compareAndSet(false, true)) release(cnx);
                return null;
            }
            if (name.equals("isClosed")) return returned.get();
            if (returned.get()) throw new SQLException("Connection was already returned to the pool");
            try {
                return method.invoke(cnx, args);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } ;
        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(), new Class<?>[] { Connection.class }, handler);
    }
    
    
    
    
    public void setConnection() {

        try {
            Class.forName("org.postgresql.Driver");
            if (this.connection == null) {
                String dbUser = this.config.getDatabase().getUser();
                this.connection = DriverManager.getConnection(DATABASE_URL, "eydicot_dev", "19_AUg_1998");
            }
            /*JSONObject databaseResponse = null;
            int dbColumnIterator = 1;
            statement = connection.createStatement();
            String treatedStatement = String.format(queryStatement, spMethod);
            resultSet= statement.executeQuery(treatedStatement);
            
            ResultSetMetaData metadata = resultSet.getMetaData();
            int numberOfColumns = metadata.getColumnCount();
            while(resultSet.next() && dbColumnIterator<= numberOfColumns){
                String columnLabel = metadata.getColumnLabel(dbColumnIterator);
                databaseResponse = new JSONObject(resultSet.getString(columnLabel));
                dbColumnIterator++;
            }
            
            System.out.println(databaseResponse.toString());
            try{
                statement.close();
                resultSet.close();
                connection.close();
            }catch(Exception ex){
                ex.printStackTrace();
            }*/
        } catch (Exception ex) {
            System.out.println(String.format("Error:  %s", ex.getMessage()));
        }

    }

    private String buildDatabaseConnectionString() {
        if (this.config != null) {
            String dbName = this.config.getName();
            String port = String.valueOf(this.config.getPort());
            String host = this.config.getDatabase().getHost();
            this.DATABASE_URL = this.DATABASE_URL.replace("#HOST#", host).replace("#PORT#", port).replace("#DATABASE#", dbName);
            System.out.println(this.DATABASE_URL);
        }

        return this.DATABASE_URL;
    }

    @Override
    public void close() throws Exception {
       closed = true;
        Connection c;
        while ((c = idle.poll()) != null) discardConnection(c);
    }

}

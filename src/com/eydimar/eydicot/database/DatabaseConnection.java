
package com.eydimar.eydicot.database;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.ResultSetMetaData;
import org.json.JSONObject;
/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 01/07/2026
 */

public class DatabaseConnection implements ConnectionPool {
    static final String DATABASE_URL ="jdbc:postgresql://192.168.0.120:5432/eydicot"; //change in an .env file
    private final String queryStatement = "select crud.f_proxy_mapper('%s' :: jsonb)";
    //private Connection connection = null;
    private Statement statement = null;
    private ResultSet resultSet = null;
    public DatabaseConnection(){
        super();
    }
    
   public void connectToDatabase(String spMethod){
       
        try{
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(DATABASE_URL, "eydicot_dev", "19_AUg_1998"); //change credentials in an .env file
            JSONObject databaseResponse = null;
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
            }
        }catch(Exception ex){
            System.out.println(String.format("Error:  %s", ex.getMessage()));
        }
   }

    @Override
    public Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean releaseConnection(Connection connection) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getUser() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getPassword() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}

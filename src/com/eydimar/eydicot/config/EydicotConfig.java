
package com.eydimar.eydicot.config;
import com.eydimar.eydicot.abstracts.YamlConfig;
/**
 *
 * @author Jorge Varela
 */
public class EydicotConfig extends YamlConfig {
    private static final String CONFIG_FILE = "config.yaml";
    private String name;
    private int port;
    private long timeout;
    private Database database;
    
    public EydicotConfig(){
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the port
     */
    public int getPort() {
        return port;
    }

    /**
     * @param port the port to set
     */
    public void setPort(int port) {
        this.port = port;
    }

    /**
     * @return the database
     */
    public Database getDatabase() {
        return database;
    }

    /**
     * @param database the database to set
     */
    public void setDatabase(Database database) {
        this.database = database;
    }
    
    
    public static EydicotConfig getInstance() {
        return YamlConfigLoader.loadConfig(CONFIG_FILE, EydicotConfig.class);
    }

    /**
     * @return the timeout
     */
    public long getTimeout() {
        return timeout;
    }

    /**
     * @param timeout the timeout to set
     */
    public void setTimeout(long timeout) {
        this.timeout = timeout;
    }
}

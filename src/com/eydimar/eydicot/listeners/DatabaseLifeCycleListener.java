
package com.eydimar.eydicot.listeners;

import com.eydimar.eydicot.database.DatabaseConnection;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import java.util.Collections;

import java.sql.Driver;
import java.sql.DriverManager;

/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 28/09/2026
 */

public class DatabaseLifeCycleListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        DatabaseConnection.init();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        DatabaseConnection.shutdown();
        ClassLoader appLoader = getClass().getClassLoader();
        for (Driver d : Collections.list(DriverManager.getDrivers())) {
            if (d.getClass().getClassLoader() == appLoader) {
                try {
                    DriverManager.deregisterDriver(d);
                } catch (Exception e) {
                    sce.getServletContext().log("Could not deregister driver " + d, e);
                }
            }
        }
        sce.getServletContext().log("Database pool stopped");
    }
    
    
}

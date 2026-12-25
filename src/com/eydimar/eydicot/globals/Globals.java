
package com.eydimar.eydicot.globals;

/**
 *
 * @author J. Varela
 * @date 23/09/2026
 */
public class Globals {
   public static String YAML_CONFIGS_PATH;

    static {
        YAML_CONFIGS_PATH = System.getenv("EYDICOT_CONFIG")!= null ? System.getenv("EYDICOT_CONFIG") : "";
    } 
}


package com.eydimar.eydicot.config;

import com.eydimar.eydicot.globals.Globals;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.yaml.snakeyaml.Yaml;
import  com.eydimar.eydicot.abstracts.YamlConfig;
/**
 *
 * @author J. Varela
 * @date 23/09/2026
 * @purpose: Yaml Config loader, services configuration loader, will only run
 * once the tomcat war starts, so that there is only one IO access to the file.
 * >>>>>>>>>>>>>>>>>>>>>>>>>>>>In case a new config tree is placed inside the
 * yaml file, tomcat must restart.<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
 */
public class YamlConfigLoader {
    private static final Map<String, Object> CACHE = new ConcurrentHashMap<>();
    private static final Yaml YAML = new Yaml();
     public static <T extends YamlConfig> T loadConfig(String configFileName, Class<T> clazz) {
        String configPath = Globals.YAML_CONFIGS_PATH;
        if (configPath == null || configPath.isBlank() || configFileName.isBlank()) {
            throw new IllegalArgumentException("Config path or filename is blank");
        }

        Path fullPath = Paths.get(configPath).resolve(configFileName);
        String cacheKey = fullPath.toString(); // use the absolute path as cache key

        return clazz.cast(CACHE.computeIfAbsent(cacheKey, key -> {
            try {
                if (Files.exists(fullPath) && Files.isReadable(fullPath)) {
                    try (InputStream in = Files.newInputStream(fullPath)) {
                        return YAML.loadAs(in, clazz);
                    }
                }

                if (!fullPath.isAbsolute()) {
                    try (InputStream in = Thread.currentThread()
                            .getContextClassLoader()
                            .getResourceAsStream(configFileName)) {
                        if (in != null) {
                            return YAML.loadAs(in, clazz);
                        }
                    }
                }

                throw new IllegalStateException("YAML file not found: " + fullPath);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load YAML: " + fullPath, e);
            }
        }));
    }
}

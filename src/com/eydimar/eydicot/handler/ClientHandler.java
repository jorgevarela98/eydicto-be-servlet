
package com.eydimar.eydicot.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 26/12/2026
 */
public class ClientHandler extends RequestHandler {

    @Override
    public void handleRequest(HttpServletRequest req, HttpServletResponse resp, String subPath) {
        System.out.println("Handling client request");
    }
    
    
}


package com.eydimar.eydicot.servlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 16/05/2026
 */
public abstract class BaseServlet extends HttpServlet {
    protected void writeResponseJson(HttpServletResponse response , String json)throws IOException{
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(json);
    }
    
    protected void writeErrorResonseJson(HttpServletResponse response ,int errorCode, String message)throws IOException{
        response.setStatus(errorCode);
        
        writeResponseJson(response, "{\"error\":\"" + message + "\"}");
    }
    
    
}


package com.eydimar.eydicot.servlet;

import com.eydimar.eydicot.database.DatabaseConnectionPool;
import com.eydimar.eydicot.handler.ClientHandler;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;


/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 16/05/2026
 */


public class EydicotServlet extends BaseServlet {
    
    private final ClientHandler clientHandler = new ClientHandler();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject jsonresponse = new JSONObject();
        
        this.processRequest(req,resp);
       // HttpSession newSession = req.getSession(true);        
        

       // DatabaseConnectionPool dbc = new DatabaseConnectionPool();
        //dbc.connectToDatabase();
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       
        this.processRequest(req,resp);
        
        //writeResponseJson(resp,"{\"status\":\"ok\"}");
       
    }
    
    private void processRequest(HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws ServletException, IOException{
        String method = servletRequest.getMethod();
        String path = servletRequest.getPathInfo();
        
        if(path == null || "/".equalsIgnoreCase(path)){
            servletResponse.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        switch(path){
            case "/client" ->clientHandler.handleRequest(servletRequest, servletResponse, path);
            case "/chairs" ->{

            }
        }
    }
    
    private void handlegetClientDetail(HttpServletRequest servletRequest, HttpServletResponse servletResponse){
        try{
            System.out.println("Get Clients");
            ServletRequest request = (ServletRequest) servletRequest;
            Map<String, String[]>reqParams = request.getParameterMap();
            if(!reqParams.isEmpty()){
                //rid
                
                //offset
                //limit
            }
            reqParams.get("rid");
            String rid = request.getParameter("rid");
            JSONObject response = new JSONObject();
            response.put("rid",  reqParams.isEmpty());
            writeResponseJson(servletResponse,response.toString());
        }catch(Exception ex){
            System.out.println(String.format("Error: %s",ex.getMessage()));
        }
        
    }
    
    private void handlegetChairDetail(HttpServletRequest servletRequest, HttpServletResponse servletResponse){
       try{
            writeResponseJson(servletResponse,"{\"status\":\"notOk\"}");
        }catch(Exception ex){
            System.out.println(String.format("Error: %s",ex.getMessage()));
        }
        
    }
    
    private void handleCreateClient(HttpServletRequest servletRequest, HttpServletResponse servletResponse){
       try{
            writeResponseJson(servletResponse,"{\"status\":\"notOk\"}");
        }catch(Exception ex){
            System.out.println(String.format("Error: %s",ex.getMessage()));
        }
    }
    private void handleCreateChairEntry(HttpServletRequest servletRequest, HttpServletResponse servletResponse){
        //writeResponseJson(resp,"{\"status\":\"ok\"}");
    }
    
    
    
}

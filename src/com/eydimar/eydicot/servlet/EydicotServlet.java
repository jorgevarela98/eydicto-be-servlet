
package com.eydimar.eydicot.servlet;

import com.eydimar.eydicot.database.DatabaseConnectionPool;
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
        /*switch(path){
            case "/client" -> handleCreateClient();
            case "/chairs" -> handleCreateChairEntry();
        }*/
    }
    
    private void processRequest(HttpServletRequest servletRequest, HttpServletResponse servletResponse){
        String method = servletRequest.getMethod();
        System.out.println(method);
        String path = servletRequest.getPathInfo();
        switch(path){
            case "/client" ->{
                if ("POST".equalsIgnoreCase(method)) 
                    handleCreateClient(servletRequest,servletResponse);
                else if("GET".equalsIgnoreCase(method)) handlegetClientDetail(servletRequest,servletResponse);
                break;
            }
            case "/chairs" ->{
                
                if("POST".equalsIgnoreCase(method))handleCreateChairEntry(servletRequest,servletResponse);
                else if("GET".equalsIgnoreCase(method))handlegetChairDetail(servletRequest,servletResponse);
                break;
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
            }else{
                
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

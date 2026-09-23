
package com.eydimar.eydicot.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import java.io.IOException;

/**
 *
 * @author Jorge Varela
 * @version 1.0
 * @company Eydimar
 * @date 30/06/2026
 */
public class ContentTypeFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        
    }

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain fc) throws IOException, ServletException {
        //change variable names for something more significant
        fc.doFilter(sr, sr1);
    }

    @Override
    public void destroy() {
        
    }
    
    
    
}

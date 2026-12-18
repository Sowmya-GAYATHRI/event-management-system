package com.eventmanager.servlet;
import com.eventmanager.dao.AdminDao;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import java.util.logging.*;
@WebListener
public class AppStartup implements ServletContextListener {
 public void contextInitialized(ServletContextEvent event){String email=System.getenv().getOrDefault("ADMIN_EMAIL","admin@example.com");String password=System.getenv().getOrDefault("ADMIN_PASSWORD","ChangeMe123!");try{new AdminDao().ensureDefaultAdmin(email,password);event.getServletContext().log("Default admin ensured for "+email);}catch(Exception ex){event.getServletContext().log("Admin bootstrap failed; check database setup.",ex);}}
}

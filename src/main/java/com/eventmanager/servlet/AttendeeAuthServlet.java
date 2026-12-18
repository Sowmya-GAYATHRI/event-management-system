package com.eventmanager.servlet;

import com.eventmanager.dao.AttendeeDao;
import com.eventmanager.util.Csrf;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

@WebServlet(urlPatterns={"/attendee/login","/attendee/signup"})
public class AttendeeAuthServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException {
        String action=request.getServletPath().endsWith("signup")?"signup":"login";
        request.setAttribute("action",action);
        request.setAttribute("csrf",Csrf.token(request.getSession()));
        request.getRequestDispatcher("/WEB-INF/views/attendee-auth.jsp").forward(request,response);
    }
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException {
        if(!Csrf.valid(request)){response.sendError(403);return;}
        String action=request.getServletPath().endsWith("signup")?"signup":"login";
        String email=value(request,"email").toLowerCase(Locale.ROOT);
        String password=request.getParameter("password")==null?"":request.getParameter("password");
        request.setAttribute("action",action);
        try {
            AttendeeDao dao=new AttendeeDao();
            AttendeeDao.Attendee attendee;
            if(action.equals("signup")){
                String name=value(request,"name");
                if(name.length()<2||name.length()>140||!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")||password.length()<8||password.getBytes(StandardCharsets.UTF_8).length>72) throw new IllegalArgumentException();
                long id=dao.register(name,email,password);
                attendee=new AttendeeDao.Attendee(id,name,email);
            } else {
                attendee=dao.authenticate(email,password);
                if(attendee==null) throw new IllegalArgumentException();
            }
            HttpSession old=request.getSession(false);
            if(old!=null)old.invalidate();
            HttpSession session=request.getSession(true);
            session.setAttribute("attendeeId",attendee.id());
            session.setAttribute("attendeeName",attendee.name());
            session.setAttribute("attendeeEmail",attendee.email());
            Csrf.token(session);
            response.sendRedirect(request.getContextPath()+"/attendee/my-events");
        } catch(IllegalArgumentException ex) {
            showError(request,response,action,action.equals("signup")?"Enter a name, valid email, and password of at least 8 characters. The email may already be registered.":"Email or password is incorrect.");
        } catch(java.sql.SQLException ex) {
            if(action.equals("signup")&&"23000".equals(ex.getSQLState())) showError(request,response,action,"An account already uses that email address.");
            else throw new ServletException("Unable to authenticate attendee",ex);
        }
    }
    private void showError(HttpServletRequest request,HttpServletResponse response,String action,String message)throws ServletException,IOException {
        request.setAttribute("action",action);request.setAttribute("error",message);request.setAttribute("csrf",Csrf.token(request.getSession()));
        request.getRequestDispatcher("/WEB-INF/views/attendee-auth.jsp").forward(request,response);
    }
    private String value(HttpServletRequest request,String key){return request.getParameter(key)==null?"":request.getParameter(key).trim();}
}

package com.eventmanager.servlet;
import com.eventmanager.util.Csrf;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/logout") public class LogoutServlet extends HttpServlet {protected void doPost(HttpServletRequest r,HttpServletResponse p)throws IOException{if(!Csrf.valid(r)){p.sendError(403);return;}HttpSession s=r.getSession(false);boolean attendee=s!=null&&s.getAttribute("attendeeId")!=null;if(s!=null)s.invalidate();p.sendRedirect(r.getContextPath()+(attendee?"/events":"/login"));}}

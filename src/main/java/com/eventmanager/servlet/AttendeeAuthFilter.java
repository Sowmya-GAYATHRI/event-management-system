package com.eventmanager.servlet;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;import java.io.IOException;
@WebFilter("/attendee/*") public class AttendeeAuthFilter implements Filter{public void doFilter(ServletRequest q,ServletResponse s,FilterChain c)throws IOException,ServletException{HttpServletRequest r=(HttpServletRequest)q;HttpServletResponse p=(HttpServletResponse)s;String path=r.getServletPath();if(path.equals("/attendee/login")||path.equals("/attendee/signup")){c.doFilter(q,s);return;}HttpSession session=r.getSession(false);if(session==null||session.getAttribute("attendeeId")==null){p.sendRedirect(r.getContextPath()+"/attendee/login");return;}c.doFilter(q,s);}}


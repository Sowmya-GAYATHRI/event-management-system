package com.eventmanager.servlet;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;import java.io.IOException;
@WebFilter("/admin/*")
public class AuthFilter implements Filter {
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException{HttpServletRequest r=(HttpServletRequest)req;HttpServletResponse p=(HttpServletResponse)res;HttpSession s=r.getSession(false);if(s==null||s.getAttribute("adminEmail")==null){p.sendRedirect(r.getContextPath()+"/login");return;}chain.doFilter(req,res);}
}

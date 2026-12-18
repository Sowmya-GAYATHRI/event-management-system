package com.eventmanager.util;
import jakarta.servlet.http.*;
import java.security.SecureRandom;
import java.util.Base64;
public final class Csrf {
 private Csrf(){}
 public static String token(HttpSession s){String t=(String)s.getAttribute("csrf");if(t==null){byte[] b=new byte[32];new SecureRandom().nextBytes(b);t=Base64.getUrlEncoder().withoutPadding().encodeToString(b);s.setAttribute("csrf",t);}return t;}
 public static boolean valid(HttpServletRequest r){Object expected=r.getSession(false)==null?null:r.getSession(false).getAttribute("csrf");return expected instanceof String && expected.equals(r.getParameter("_csrf"));}
}

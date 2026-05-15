package com.servlet;

import java.io.PrintWriter;
import javax.servlet.http.Cookie;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CookieServlet
 */
@WebServlet("/CookieServlet")
public class CookieServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	 protected void doPost(HttpServletRequest request,
	            HttpServletResponse response)
	            throws ServletException, IOException {

	        response.setContentType("text/html");

	        PrintWriter out = response.getWriter();

	        String name = request.getParameter("uname");

	        int count = 1;

	        Cookie cookies[] = request.getCookies();

	        if(cookies != null) {

	            for(Cookie c : cookies) {

	                if(c.getName().equals("visit")) {

	                    count = Integer.parseInt(c.getValue());

	                    count++;

	                }
	            }
	        }

	        Cookie nameCookie = new Cookie("username", name);

	        Cookie visitCookie = new Cookie("visit",
	                String.valueOf(count));

	        nameCookie.setMaxAge(60);

	        visitCookie.setMaxAge(60);

	        response.addCookie(nameCookie);

	        response.addCookie(visitCookie);

	        out.println("<h2>Welcome back "
	                + name + "!</h2>");

	        out.println("<h3>You have visited this page "
	                + count + " times.</h3>");

	        out.println("<p>Cookie expires in 60 seconds.</p>");
	    }
	}
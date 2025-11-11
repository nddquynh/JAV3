package com.poly.controller;

import java.io.IOException;

import java.util.Base64;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/bai3")
public class CookieAndSession extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    Cookie[] cookies = req.getCookies(); 
	    if (cookies != null) { 
	        for (Cookie cookie : cookies) { 
	            if (cookie.getName().equals("user")) { 
	                String encoded = cookie.getValue(); 
	                System.out.println("Found cookie 'user': " + encoded);

	                byte[] bytes = Base64.getDecoder().decode(encoded);
	                String decoded = new String(bytes);
	                System.out.println("Decoded value: " + decoded);

	                String[] userInfo = decoded.split(","); 
	                req.setAttribute("username", userInfo[0]); 
	                req.setAttribute("password", userInfo[1]); 
	            } 
	        } 
	    }
	    req.getRequestDispatcher("bai3.jsp").forward(req, resp);
	}

	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username = req.getParameter("username"); 
		String password = req.getParameter("password"); 
		String remember = req.getParameter("remember-me"); 
		if(username.equalsIgnoreCase("FPT") && password.equals("poly")) { 
		 req.setAttribute("message", "Login successfully!"); 
		req.getSession().setAttribute("username", username); // session 
		  
			if (remember != null) { 
			    String userInfo = username + "," + password; 
			    String encoded = Base64.getEncoder().encodeToString(userInfo.getBytes());
			    
			    System.out.println("UserInfo (before encode): " + userInfo);
	            System.out.println("Encoded Base64: " + encoded);
	            
			    Cookie cookie = new Cookie("user", encoded); 
			    cookie.setMaxAge(30 * 24 * 60 * 60); 
			    cookie.setPath("/"); 
			    resp.addCookie(cookie); 
			}
		} else { 
		 req.setAttribute("message", "Invalid login info!"); 
		}
		System.out.println(">>> doPost called");
	    System.out.println("Username: " + username);
	    System.out.println("Password: " + password);
	    System.out.println("Remember: " + remember);
		req.getRequestDispatcher("bai3.jsp").forward(req, resp);
	}
}

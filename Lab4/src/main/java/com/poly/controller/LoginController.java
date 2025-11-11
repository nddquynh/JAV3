package com.poly.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/account/login")
public class LoginController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		req.setAttribute("message", "Enter username and password"); 
		req.getRequestDispatcher("/login.jsp").forward(req, resp); 
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 String username = req.getParameter("username"); 
		 String password = req.getParameter("password"); 
		 if(username.equalsIgnoreCase("FPT") && password.equals("poly")) { 
		  req.setAttribute("message", "Login successfully"); 
		 } else { 
		  req.setAttribute("message", "Invalid username or password"); 
		 } 
		 req.getRequestDispatcher("/login.jsp").forward(req, resp); 
	}
}

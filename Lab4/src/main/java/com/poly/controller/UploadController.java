package com.poly.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
@MultipartConfig()
@WebServlet("/upload")
public class UploadController extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		req.getRequestDispatcher("/opload.jsp").forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Part photo = req.getPart("photo");
		String path = "/image/" + photo.getSubmittedFileName();
		String filename = req.getServletContext().getRealPath(path);
		photo.write(filename);
		req.setAttribute("filename", photo.getSubmittedFileName());
		req.getRequestDispatcher("/opload.jsp").forward(req, resp);
	}
}

package com.ninfinity.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/LoginValidate")
public class LoginValidate extends HttpServlet {
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String loginName = request.getParameter("loginName");
		String password = request.getParameter("password");
		System.out.println(loginName+password);
		
		if(loginName.equals("Ritesh") && password.equals("Pass")) {
			RequestDispatcher view = request.getRequestDispatcher("MainPage.jsp");
			view.forward(request, response);
		}
		else {
			PrintWriter out = response.getWriter();
			response.setContentType("text/html");
			out.print("<h2>Invalid Credentials : Please Relogin </h2>");
			RequestDispatcher view = request.getRequestDispatcher("LoginPage.jsp");
			view.forward(request, response);
		}
	}

}

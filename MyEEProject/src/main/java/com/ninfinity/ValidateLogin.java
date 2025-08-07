package com.ninfinity;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/ValidateLogin")
public class ValidateLogin extends HttpServlet {
	       
  

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username = request.getParameter("UserName");
		String password = request.getParameter("Password");
		PrintWriter out = response.getWriter();
		
		if(username.equals("Ritesh") && password.equals("ninfi")) {
			//Success Login View
			
			RequestDispatcher rd = request.getRequestDispatcher("SuccessLogin.jsp");
			rd.forward(request, response);
		}
		else {
			//Same Login View With Message
			
			out.print("<h1 style ='color:red'>Invalid Credentials : Please Relogin</h1>");
			RequestDispatcher rd = request.getRequestDispatcher("Loginhtml.html");
			rd.include(request, response);
			
		}
		
		
		
		
	}

}

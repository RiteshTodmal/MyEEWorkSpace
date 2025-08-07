package com.ninfinity;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ParameterTest
 */

public class ParameterTest extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out = response.getWriter();
		
		String Firstname = request.getParameter("firstName");
		String rollNumber = request.getParameter("rollNumber");
		
		response.setContentType("text/html");
		
		out.print("<h1>Request Parameters are </h1>");
		out.print("<h3>Name Is : "+Firstname+"Roll Number is: "+rollNumber);
		
		
		ServletConfig config = getServletConfig();
		
		String admin1 = config.getInitParameter("admin1");
		String admin2 = config.getInitParameter("admin2");
		String admin3 = config.getInitParameter("admin3");
		
		out.print("<hr> <br> <br>");
		out.print("<h1>Init Parameters are </h1>");
		out.print("<h3>"+admin1+"</h3>");
		out.print("<h3>"+admin2+"</h3>");
		out.print("<h3>"+admin3+"</h3>");
		
		
		Enumeration<String> paramNames = getInitParameterNames();
		
		while (paramNames.hasMoreElements()) {
			String name = paramNames.nextElement();
			out.print("<h3>Name : "+name + "values : "+config.getInitParameter(name)+"</h3>");
		}
		
		
		ServletContext context = config.getServletContext();
		String companyName = context.getInitParameter("company1");
		Enumeration<String> Name = context.getInitParameterNames();
		
		
		
		
		
		out.print("<hr> <h2> Context Parameter Are : </h2>");
		
		
		while(Name.hasMoreElements()) {
			String Name1 = Name.nextElement();
			out.print("<br> Name : "+  Name1 + "  Value :"+context.getInitParameter(Name1));
		}
		
		
		
		
		
		
		
		
		
	}

}

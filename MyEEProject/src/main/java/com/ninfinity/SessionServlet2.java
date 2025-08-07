package com.ninfinity;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class SessionServlet2
 */
@WebServlet("/SessionServlet2")
public class SessionServlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		
		
//Using Cookies
//		Cookie[] cks = request.getCookies();
//		
//		if(cks == null) {
//			out.print("<h1>Welcome to Servlet 2: You Are New User </h1>");
//		}
//		else {
//		for(Cookie c:cks) {
//			if(c.getName().equals("cname")) {
//				String rname = c.getValue();
//				out.print("<h1>Welcome "+ rname + " to Servlet 2 </h1>");
//			}
//		}
//		}
		
		
//Using Hidden Forms
		HttpSession session = request.getSession(false);
		//String rname = request.getParameter("loginName");
		String rname = (String)session.getAttribute("loginName");
		out.print("<h1>Welcome "+rname+" to Servlet 2</h1>");
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

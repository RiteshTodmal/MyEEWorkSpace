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


@WebServlet("/SessionServlet1")
public class SessionServlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String rname = request.getParameter("loginName");
		out.print("<h1>Welcome "+ rname +" to Servlet 1</h1>");
		//out.print("<br> <a href = 'SessionServlet2'>Go to Servlet 2</a>");
		
// Using Cookies
//		Cookie ck = new Cookie("cname", rname);
//		response.addCookie(ck);
		
		
		
		
//Using Hidden Fields
//		out.print("<form action = 'SessionServlet2'>"
//				+"<input type = 'hidden' name='loginName' value='"+rname+"'/>"
//				+"<button type='submit'>Go To Servlet2</button>"
//				+"</form>"
//				);
//		
		
//by Using URL Rewriting	
		
//	out.print("<br> <a href = 'SessionServlet2?loginName="+rname+"'>Go to Servlet 2</a>");
		
//By Using HTTPSession Object
		
		HttpSession session = request.getSession();
		session.setAttribute("loginName", rname);
		
		out.print("<br> <a href = 'SessionServlet2'>Go to Servlet 2</a>");
		
		
		
		
		
		
		
		
		
	}

}

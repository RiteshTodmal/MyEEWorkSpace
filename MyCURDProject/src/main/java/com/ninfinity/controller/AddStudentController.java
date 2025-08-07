package com.ninfinity.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ninfinity.dao.DatabaseConnect;
import com.ninfinity.dao.StudentDAO;
import com.ninfinity.entities.Student;

/**
 * Servlet implementation class AddStudentController
 */
@WebServlet("/AddStudentController")
public class AddStudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String city = request.getParameter("city");
		String email = request.getParameter("email");
		
		
		Student s1 = new Student(firstName, lastName, city, email);
	
		
		StudentDAO sdao = new StudentDAO(DatabaseConnect.connect());
		boolean status = sdao.addOneStudent(s1);
		
		HttpSession session = request.getSession();
		
		if(status) {
			session.setAttribute("Success","Student Added In DataBase");
			response.sendRedirect("AddStudent.jsp");
		}else {
			System.out.println("Problem in Addition");
		}
	}

}

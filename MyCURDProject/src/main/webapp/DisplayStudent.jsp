<%@page import="com.ninfinity.entities.Student"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.ninfinity.dao.DatabaseConnect"%>
<%@page import="com.ninfinity.dao.StudentDAO"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Display Student Page</title>
<%@include file="bootstrapSupport.jsp"%>
</head>
<body>
	<h1 style="text-align: center; color: red;">N Infinity Info
		Solutions</h1>
	<%@include file="Navbar.jsp"%>

	<main>
		<div class="container">
			<div class="text-center">
				<h2 style="color: blue;">Student Details</h2>
			</div>

			<table class="table">
				<thead>
					<tr>
						<th scope="col">Id</th>
						<th scope="col">FirstName</th>
						<th scope="col">LastName</th>
						<th scope="col">city</th>
						<th scope="col">email</th>
						<th scope="col">Action</th>
					</tr>
				</thead>
				<tbody>
				
				<%
				
				StudentDAO sdao = new StudentDAO(DatabaseConnect.connect());
				ArrayList<Student> studentList = sdao.getAllStudents();
				
				for(Student s : studentList){
				
				%>
					<tr>
						<th scope="row"><%=s.getId()%></th>
						<td><%=s.getFirstName() %></td>
						<td><%=s.getLastName() %></td>
						<td><%=s.getCity() %></td>
						<td><%=s.getEmail() %></td>
						<td>
							<a href="EditStudent.jsp?id=<%=s.getId()%>" class="btn btn-sm btn-primary">Edit</a>
							<a href="DeleteStudentController?id=<%=s.getId()%>" class="btn btn-sm btn-danger">Delete</a>
						</td>

					</tr>
					
					<%} %>
				</tbody>
			</table>
		</div>
	</main>

</body>
</html>
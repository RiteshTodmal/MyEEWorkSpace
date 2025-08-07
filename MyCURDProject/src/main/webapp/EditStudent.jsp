<%@page import="com.ninfinity.entities.Student"%>
<%@page import="com.ninfinity.dao.DatabaseConnect"%>
<%@page import="com.ninfinity.dao.StudentDAO"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Student Page</title>
<%@include file="bootstrapSupport.jsp"%>
</head>
<body>
	<h1 style="text-align: center; color: red;">N Infinity Info
		Solutions</h1>
	<%@include file="Navbar.jsp"%>

	<main>
		<div class="container">
			<div class="row">
				<div class="col-md-6 offset-md-3">
					<div class="card">
						<div class="card-header">
							<p style="text-align: center; color: red;">Edit Student Data</p>

						</div>
						
						<%
						int id = Integer.parseInt(request.getParameter("id"));
						StudentDAO sdao = new StudentDAO(DatabaseConnect.connect());
						Student s1 = sdao.getStudentById(id);
						%>
						<div class="card-body">
							<form>
								<div class="form-group">
									<label for="exampleInputEmail1">First Name</label> <input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter First Name"
										name="firstName" value = "<%=s1.getFirstName() %>">
								</div>

								<div class="form-group">
									<label for="exampleInputEmail1">Last Name</label> <input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter Last Name"
										name="lastName" value="<%= s1.getLastName()%>">
								</div>

								<div class="form-group">
									<label for="exampleInputEmail1">City</label> <input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter City"
										name="city" value = "<%=s1.getCity() %>">
								</div>

								<div class="form-group">
									<label for="exampleInputEmail1">email</label> <input
										type="email" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter Email"
										name="email" value = "<%=s1.getEmail() %>">
								</div>
								
								<input type="hidden" value="<%=s1.getId()%>" name="id" /> 

								<button type="submit" class="btn btn-primary">Edit
									Student Data</button>
							</form>


						</div>
					</div>


				</div>
			</div>
	</main>


</body>
</html>
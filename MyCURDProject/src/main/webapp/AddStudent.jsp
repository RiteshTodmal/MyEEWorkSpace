<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Student Page</title>
<%@include file="bootstrapSupport.jsp"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
							<p style="text-align: center; color: red;">Add Student Data</p>
							
							<c:if test="${not empty success}"/>
							<p style="text-align: center;color: red">Add Student Data</p>
							<c:remove var="success"/>

						</div>
						<div class="card-body">
							<form action="AddStudentController" method="post">
								<div class="form-group">
									<label for="exampleInputEmail1">First Name</label> <input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter First Name"
										name="firstName">
								</div>

								<div class="form-group">
									<label for="exampleInputEmail1">Last Name</label> <input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter Last Name"
										name="lastName">
								</div>

								<div class="form-group">
									<label for="exampleInputEmail1">City</label> <input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter City"
										name="City">
								</div>

								<div class="form-group">
									<label for="exampleInputEmail1">email</label> <input
										type="email" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter Email"
										name="email">
								</div>

								<button type="submit" class="btn btn-primary">Add
									Student</button>
							</form>


						</div>
					</div>


				</div>
			</div>
	</main>


</body>
</html>
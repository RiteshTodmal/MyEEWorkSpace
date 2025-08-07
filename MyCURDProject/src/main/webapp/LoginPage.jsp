<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login Page</title>
<%@include file="bootstrapSupport.jsp"%>
</head>
<body>
	<h1 style="text-align: center; color: red;">N Infinity Info
		Solutions</h1>

	<nav class="navbar navbar-expand-lg navbar-light bg-danger">
		<a class="navbar-brand" href="#">N Infinity Info Solutions</a>
		<button class="navbar-toggler" type="button" data-toggle="collapse"
			data-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav mr-auto">
				<li class="nav-item active"><a class="nav-link"
					href="index.jsp">Home <span class="sr-only">(current)</span></a></li>


				<li class="nav-item"><a class="nav-link disabled" href="#">Student</a>
				</li>

				<li class="nav-item"><a class="nav-link disabled" href="#">Staff</a>
				</li>

			</ul>

		</div>
	</nav>

	<main>
		<div class="container">
			<div class="row">
				<div class="col-md-6 offset-md-3">
					<div class="card">
						<div class="card-header">
							<p style="text-align: center; color: red;">Login Here</p>

						</div>

						<div class="card-body">
							<form action="LoginValidate" method="post">
								<div class="form-group">
									<label for="exampleInputEmail1">Login Name</label> 
									<input
										type="text" class="form-control" id="exampleInputEmail1"
										aria-describedby="emailHelp" placeholder="Enter email" name="loginName">
									
								</div>
								<div class="form-group">
									<label for="exampleInputPassword1">Password</label> <input
										type="password" class="form-control"
										id="exampleInputPassword1" placeholder="Password" name="password">
								</div>
								
								<button type="submit" class="btn btn-primary">Login</button>
							</form>

						</div>
					</div>
				</div>
			</div>


		</div>


	</main>

</body>
</html>
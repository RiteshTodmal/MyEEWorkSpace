<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<body>
	<form action="Register" method="post">

		<table>
			<tr>
				<td>User Name</td>
				<td><input type="text" name="userName"></td>
			</tr>
			<tr>
				<td>Password</td>
				<td><input type="password" name="password"></td>
			</tr>
			<tr>
				<td>Email Id</td>
				<td><input type="text" name="email"></td>
			</tr>
		</table>
		<br /> Country: <select Name="country">
			<option>India</option>
			<option>UK</option>
			<option>US-East</option>
		</select> <br /> <input type="submit" value="Login">
	</form>
</body>
</html>
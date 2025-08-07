<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<%@ page errorPage="MyErrorPage1.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Welcome To File</h1>
<%
int number1 = Integer.parseInt(request.getParameter("num1"));
int number2 = Integer.parseInt(request.getParameter("num2"));

int division = number1/number2;
%>

<h2>The Division Is :<%=division%></h2>

</body>
</html>
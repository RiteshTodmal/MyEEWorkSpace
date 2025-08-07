<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h1>Testing Java Code In JSP</h1>
<hr>

<%!
	int a=11;
	int b=22;

	int doSum(int a,int b){
	return a+b;
	}

	String name="Ritesh";
	String upper(String name){
		return name.toUpperCase();
	}


%>


<%
	out.print("<br>");
	out.print(a);
	out.print("<br>");
	out.print(b);
	out.print("<br>");
	out.print(name);
	out.print("<br>");
	out.print(doSum(1, 4));
	out.print("<br>");
	out.print(upper("pune"));
	out.print("<hr>");
%>

<h1><%=a%></h1>
<h1><%=b%></h1>
<h1><%=name%></h1>
<h1><%=doSum(11,22)%></h1>
<h1><%=upper("india")%></h1>

</body>
</html>
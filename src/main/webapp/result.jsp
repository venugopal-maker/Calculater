<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<%
    int num1 = Integer.parseInt(request.getParameter("num1"));
    int num2 = Integer.parseInt(request.getParameter("num2"));
    String type = request.getParameter("type");

    int result = 0;
    String operation = "";

    switch(type) {
        case "addition":
            result = num1 + num2;
            operation = "Addition";
            break;

        case "subtraction":
            result = num1 - num2;
            operation = "Subtraction";
            break;

        case "multiplication":
            result = num1 * num2;
            operation = "Multiplication";
            break;

        case "division":
            if(num2 != 0) {
                result = num1 / num2;
                operation = "Division";
            } else {
                out.println("<h3>Cannot divide by zero</h3>");
                return;
            }
            break;
    }
%>

<html>
<body>

<h1>Calculator Result</h1>

<h3><%= operation %> Result: <%= result %></h3>

<a href="index.jsp">Go Back</a>

</body>
</html>


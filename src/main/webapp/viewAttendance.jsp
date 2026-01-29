<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="viewRecord">

Name: <input type="text" name="pname"><br>
Date: <input type="date" name="adate"><br>

<input type="submit" value="Search">
</form>

</body>
</html>
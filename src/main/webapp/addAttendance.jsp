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
<input type="hidden" name="operation" value="newRecord">

Name: <input type="text" name="pname"><br>
Date: <input type="date" name="adate"><br>
Status: 
<select name="status">
<option>Present</option>
<option>Absent</option>
</select><br>
Remarks: <input type="text" name="remarks"><br>

<input type="submit" value="Add">
</form>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ page import="com.wipro.attendance.bean.AttendanceBean" %>
<%
AttendanceBean b = (AttendanceBean)request.getAttribute("bean");

if(b==null){
    out.println("No matching records exists! Please try again!");
}else{
%>
Record ID: <%=b.getRecordId()%><br>
Name: <%=b.getPersonName()%><br>
Date: <%=b.getAttendanceDate()%><br>
Status: <%=b.getStatus()%><br>
Remarks: <%=b.getRemarks()%><br>
<% } %>

</body>
</html>
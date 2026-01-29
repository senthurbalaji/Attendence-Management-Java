<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.wipro.attendance.bean.AttendanceBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


	<%
	List<AttendanceBean> list = (List<AttendanceBean>) request.getAttribute("list");

	if (list == null || list.size() == 0) {
		out.println("No records available!");
	} else {
		for (AttendanceBean b : list) {
	%>
	<hr>
	ID:
	<%=b.getRecordId()%><br> Name:
	<%=b.getPersonName()%><br> Date:
	<%=b.getAttendanceDate()%><br> Status:
	<%=b.getStatus()%><br> Remarks:
	<%=b.getRemarks()%><br>
	<%
	}
	}
	%>

</body>
</html>
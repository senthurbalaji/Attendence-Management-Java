package com.wipro.attendance.servlets;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import com.wipro.attendance.bean.AttendanceBean;
import com.wipro.attendance.service.Administrator;

public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("operation");

        try {

            if (op.equals("newRecord")) {

                AttendanceBean bean = new AttendanceBean();

                bean.setPersonName(request.getParameter("pname"));
                bean.setStatus(request.getParameter("status"));
                bean.setRemarks(request.getParameter("remarks"));

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                bean.setAttendanceDate(sdf.parse(request.getParameter("adate")));

                String res = admin.addRecord(bean);

                if (res.equals("FAIL"))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");
            }

            else if (op.equals("viewRecord")) {

                String name = request.getParameter("pname");
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(request.getParameter("adate"));

                AttendanceBean bean = admin.viewRecord(name, date);

                request.setAttribute("bean", bean);
                RequestDispatcher rd = request.getRequestDispatcher("displayAttendance.jsp");
                rd.forward(request, response);
            }

            else if (op.equals("viewAllRecords")) {

                List<AttendanceBean> list = admin.viewAllRecords();
                request.setAttribute("list", list);

                RequestDispatcher rd = request.getRequestDispatcher("displayAllAttendance.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            response.sendRedirect("error.html");
        }
    }
}

package com.wipro.attendance.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import com.wipro.attendance.bean.AttendanceBean;
import com.wipro.attendance.util.DBUtil;

public class AttendanceDAO {

    public String generateRecordID(String personName, java.util.Date date) throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dt = sdf.format(date);

        String prefix = personName.substring(0, 2).toUpperCase();

        Connection con = DBUtil.getDBConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT ATTENDANCE_SEQ.NEXTVAL FROM dual");

        rs.next();
        int seq = rs.getInt(1);

        return dt + prefix + seq;
    }

    public boolean recordExists(String name, java.util.Date date) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM ATTENDANCE_TB WHERE PERSONNAME=? AND ATTENDANCE_DATE=?");

        java.sql.Date sqlDate = new java.sql.Date(date.getTime());

        ps.setString(1, name);
        ps.setDate(2, sqlDate);

        ResultSet rs = ps.executeQuery();

        return rs.next();
    }

    public String createRecord(AttendanceBean bean) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO ATTENDANCE_TB VALUES(?,?,?,?,?)");

        ps.setString(1, bean.getRecordId());
        ps.setString(2, bean.getPersonName());
        ps.setDate(3, new java.sql.Date(bean.getAttendanceDate().getTime()));
        ps.setString(4, bean.getStatus());
        ps.setString(5, bean.getRemarks());

        int x = ps.executeUpdate();

        if (x == 1)
            return bean.getRecordId();
        else
            return "FAIL";
    }

    public AttendanceBean fetchRecord(String name, java.util.Date date) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM ATTENDANCE_TB WHERE PERSONNAME=? AND ATTENDANCE_DATE=?");

        ps.setString(1, name);
        ps.setDate(2, new java.sql.Date(date.getTime()));

        ResultSet rs = ps.executeQuery();

        if (!rs.next())
            return null;

        AttendanceBean bean = new AttendanceBean();

        bean.setRecordId(rs.getString(1));
        bean.setPersonName(rs.getString(2));
        bean.setAttendanceDate(rs.getDate(3));
        bean.setStatus(rs.getString(4));
        bean.setRemarks(rs.getString(5));

        return bean;
    }

    public List<AttendanceBean> fetchAllRecords() throws Exception {

        List<AttendanceBean> list = new ArrayList<>();

        Connection con = DBUtil.getDBConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM ATTENDANCE_TB");

        while (rs.next()) {
            AttendanceBean bean = new AttendanceBean();
            bean.setRecordId(rs.getString(1));
            bean.setPersonName(rs.getString(2));
            bean.setAttendanceDate(rs.getDate(3));
            bean.setStatus(rs.getString(4));
            bean.setRemarks(rs.getString(5));
            list.add(bean);
        }

        return list;
    }
}

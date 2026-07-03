package com.xawl.controller;

import com.xawl.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

// 信息查询
public class QueryServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_manage";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "123456";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");// 设置请求编码，防传入乱码
        response.setContentType("text/html;charset=UTF-8");// 设置响应编码，防返回乱码

        String sid = request.getParameter("sid");
        String major = request.getParameter("major");
        String className = request.getParameter("className");
        String name = request.getParameter("name");

        List<Student> stuList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
            // where便于后续拼接查询条件
            StringBuilder sql = new StringBuilder("SELECT * FROM student WHERE 1=1");

            if (sid != null && !sid.trim().isEmpty()) {
                sql.append(" AND sid = ?");
            }

            // 参数不是空、不全是空格，有内容，才拼接查询条件
            if (major != null && !major.trim().isEmpty()) {
                sql.append(" AND major = ?");
            }
            if (className != null && !className.trim().isEmpty()) {
                sql.append(" AND classname LIKE ?");
            }
            if (name != null && !name.trim().isEmpty()) {
                sql.append(" AND name LIKE ?");
            }

            pstmt = conn.prepareStatement(sql.toString());
            int paramIndex = 1;
            // LIKE导致不是固定数量的参数，要判断
            if (sid != null && !sid.trim().isEmpty()) {
                pstmt.setString(paramIndex, sid);
                paramIndex++;
            }
            if (major != null && !major.trim().isEmpty()) {
                pstmt.setString(paramIndex, major);
                paramIndex++;
            }
            if (className != null && !className.trim().isEmpty()) {
                pstmt.setString(paramIndex, "%" + className.trim() + "%");
                paramIndex++;
            }
            if (name != null && !name.trim().isEmpty()) {
                pstmt.setString(paramIndex, "%" + name.trim() + "%");
                paramIndex++;
            }

            rs = pstmt.executeQuery();
            while (rs.next()) {
                Student stu = new Student();
                stu.setSid(rs.getString("sid"));
                stu.setName(rs.getString("name"));
                stu.setGender(rs.getString("gender"));
                stu.setAge(rs.getInt("age"));
                stu.setClassName(rs.getString("classname"));
                stu.setMajor(rs.getString("major"));
                stu.setJob(rs.getString("job"));
                stuList.add(stu);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 存放查询结果，转发到查询页面展示
        request.setAttribute("stuList", stuList);
        request.getRequestDispatcher("/view/query.jsp").forward(request, response);
    }
}
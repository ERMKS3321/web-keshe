package com.xawl.controller;

import com.xawl.model.User;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_manage";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "123456";

    // 静态加载驱动（只加载一次）
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;// 封装返回结果

        try {
            request.setCharacterEncoding("UTF-8");
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            // 获取链接
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
            // 执行SQL
            String sql = "select * from user where username=? and password=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                // request.getContextPath() = 项目的根路径
                response.sendRedirect(request.getContextPath() + "/index.jsp");
            } else {
                request.setAttribute("msg", "用户名或密码错误");
                // 转发
                request.getRequestDispatcher("/view/login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "登录异常：" + e.getMessage());
            try {
                request.getRequestDispatcher("/view/login.jsp").forward(request, response);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
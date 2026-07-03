package com.xawl.controller;

import com.xawl.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// 学生管理
public class StudentServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_manage";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        // 获取用户操作：list/delete/toEdit/其他
        String action = request.getParameter("action");
        try {
            if ("list".equals(action)) {
                list(request, response);
            } else if ("delete".equals(action)) {
                delete(request, response);
            } else if ("toEdit".equals(action)) {
                toEdit(request, response);
            } else {
                // 默认跳转到学生列表
                response.sendRedirect(request.getContextPath() + "/StudentServlet?action=list");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("学生管理操作失败", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        // 获取用户操作：add/edit（保存修改）
        String action = request.getParameter("action");
        try {
            if ("add".equals(action)) {
                add(request, response);
            } else if ("edit".equals(action)) {
                edit(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/StudentServlet?action=list");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("学生管理操作失败", e);
        }
    }

    // 列表查询
    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, SQLException, IOException {
        String sql = "SELECT * FROM student";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            List<Student> list = new ArrayList<>();
            while (rs.next()) {
                Student s = new Student();
                s.setSid(rs.getString("sid"));
                s.setName(rs.getString("name"));
                s.setGender(rs.getString("gender"));
                s.setAge(rs.getInt("age"));
                s.setClassName(rs.getString("classname"));
                s.setMajor(rs.getString("major"));
                s.setJob(rs.getString("job"));
                list.add(s);
            }
            request.setAttribute("studentList", list);
            // 服务器内部转发，确保路径正确
            request.getRequestDispatcher("/view/studentList.jsp").forward(request, response);
        }
    }

    // 添加学生
    private void add(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        String sid = request.getParameter("sid");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        int age = Integer.parseInt(request.getParameter("age"));
        String className = request.getParameter("className");
        String major = request.getParameter("major");
        String job = request.getParameter("job");

        String sql = "INSERT INTO student(sid,name,gender,age,classname,major,job) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sid);
            pstmt.setString(2, name);
            pstmt.setString(3, gender);
            pstmt.setInt(4, age);
            pstmt.setString(5, className);
            pstmt.setString(6, major);
            pstmt.setString(7, job);
            pstmt.executeUpdate();
            // 重定向到列表页，避免表单重复提交
            response.sendRedirect(request.getContextPath() + "/StudentServlet?action=list");
        }
    }

    // 删除学生
    private void delete(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        String sid = request.getParameter("sid");
        String sql = "DELETE FROM student WHERE sid=?";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sid);
            pstmt.executeUpdate();
            response.sendRedirect(request.getContextPath() + "/StudentServlet?action=list");
        }
    }

    // 跳转到编辑页
    private void toEdit(HttpServletRequest request, HttpServletResponse response) throws ServletException, SQLException, IOException {
        String sid = request.getParameter("sid");
        String sql = "SELECT * FROM student WHERE sid=?";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sid);
            try (ResultSet rs = pstmt.executeQuery()) {
                Student s = null;
                if (rs.next()) {
                    s = new Student();
                    s.setSid(rs.getString("sid"));
                    s.setName(rs.getString("name"));
                    s.setGender(rs.getString("gender"));
                    s.setAge(rs.getInt("age"));
                    s.setClassName(rs.getString("classname"));
                    s.setMajor(rs.getString("major"));
                    s.setJob(rs.getString("job"));
                }
                request.setAttribute("student", s);
                request.getRequestDispatcher("/view/studentEdit.jsp").forward(request, response);
            }
        }
    }

    // 编辑学生
    private void edit(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        String sid = request.getParameter("sid");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        int age = Integer.parseInt(request.getParameter("age"));
        String className = request.getParameter("className");
        String major = request.getParameter("major");
        String job = request.getParameter("job");

        String sql = "UPDATE student SET name=?,gender=?,age=?,classname=?,major=?,job=? WHERE sid=?";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, gender);
            pstmt.setInt(3, age);
            pstmt.setString(4, className);
            pstmt.setString(5, major);
            pstmt.setString(6, job);
            pstmt.setString(7, sid);
            pstmt.executeUpdate();
            response.sendRedirect(request.getContextPath() + "/StudentServlet?action=list");
        }
    }
}
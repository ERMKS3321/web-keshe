package com.xawl.controller;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// 成绩管理
public class ScoreServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_manage";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "123456";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        response.setContentType("text/html;charset=UTF-8");

        Connection conn = null;
        PreparedStatement checkPstmt = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            String sid = request.getParameter("sid");
            double usual = Double.parseDouble(request.getParameter("usual"));
            double mid = Double.parseDouble(request.getParameter("mid"));
            double finalscore = Double.parseDouble(request.getParameter("finalscore"));

            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);

            // 检查学号是否存在
            String checkSql = "SELECT sid FROM student WHERE sid=?";
            checkPstmt = conn.prepareStatement(checkSql);
            checkPstmt.setString(1, sid);
            rs = checkPstmt.executeQuery();

            if (!rs.next()) {
                response.getWriter().write("<script>alert('学号不存在！');history.back();</script>");
                return;
            }

            // 检查成绩是否已存在
            String checkScoreSql = "SELECT sid FROM score WHERE sid=?";
            PreparedStatement checkScorePstmt = conn.prepareStatement(checkScoreSql);
            checkScorePstmt.setString(1, sid);
            ResultSet scoreRs = checkScorePstmt.executeQuery();

            if (scoreRs.next()) {
                // 存在则更新
                String updateSql = "UPDATE score SET usual=?,mid=?,finalscore=? WHERE sid=?";
                pstmt = conn.prepareStatement(updateSql);
                pstmt.setDouble(1, usual);
                pstmt.setDouble(2, mid);
                pstmt.setDouble(3, finalscore);
                pstmt.setString(4, sid);
                pstmt.executeUpdate();
            } else {
                // 不存在则插入
                String insertSql = "INSERT INTO score(sid,usual,mid,finalscore) VALUES(?,?,?,?)";
                pstmt = conn.prepareStatement(insertSql);
                pstmt.setString(1, sid);
                pstmt.setDouble(2, usual);
                pstmt.setDouble(3, mid);
                pstmt.setDouble(4, finalscore);
                pstmt.executeUpdate();
            }

            scoreRs.close();
            checkScorePstmt.close();
            rs.close();
            checkPstmt.close();
            pstmt.close();
            conn.close();

            response.sendRedirect(request.getContextPath() + "/view/scoreManage.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
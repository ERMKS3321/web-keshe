package com.xawl.controller;

import com.xawl.model.RewardPunish;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RewardPunishServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_manage";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        List<RewardPunish> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
            // 前端要显示姓名，还要用到student表
            String sql = "SELECT rp.sid, s.name, rp.type, rp.content FROM reward_punish rp, student s WHERE rp.sid = s.sid ORDER BY rp.id DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                RewardPunish rp = new RewardPunish();
                rp.setSid(rs.getString("sid"));
                rp.setName(rs.getString("name"));
                rp.setType(rs.getString("type"));
                rp.setContent(rs.getString("content"));
                list.add(rp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        request.setAttribute("rewardList", list);
        request.getRequestDispatcher("/view/rewardPunish.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String sid = request.getParameter("sid");
        String type = request.getParameter("type");
        String content = request.getParameter("content");

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);

            // 检查学号是否存在
            String checkSql = "SELECT sid FROM student WHERE sid=?";
            PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
            checkPstmt.setString(1, sid);
            rs = checkPstmt.executeQuery();

            //没查到数据
            if (!rs.next()) {
                // 后端向前端写：提示框（学号不存在）+ 退回上一页
                response.getWriter().write("<script>alert('学号不存在！');history.back();</script>");
                return;// 结束执行
            }

            // 插入奖惩
            String sql = "INSERT INTO reward_punish(sid, type, content) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, sid);
            pstmt.setString(2, type);
            pstmt.setString(3, content);
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        response.sendRedirect(request.getContextPath() + "/rewardPunish");
    }
}
package com.xawl.controller;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 统计分析
public class StatsServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_manage";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "123456";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            request.setCharacterEncoding("UTF-8");
            response.setContentType("text/html;charset=UTF-8");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);

            // 1. 按系统计人数
            Map<String, Integer> majorStats = new HashMap<>();
            String majorSql = "SELECT major, COUNT(*) AS count " +
                    "FROM student " +
                    "GROUP BY major";
            PreparedStatement majorPstmt = conn.prepareStatement(majorSql);
            ResultSet majorRs = majorPstmt.executeQuery();
            while (majorRs.next()) {
                majorStats.put(majorRs.getString("major"), majorRs.getInt("count"));
            }
            request.setAttribute("majorStats", majorStats);

            // 2. 按班级统计人数
            Map<String, Integer> classStats = new HashMap<>();
            String classSql = "SELECT classname,COUNT(*) AS count FROM student GROUP BY classname";
            PreparedStatement classPstmt = conn.prepareStatement(classSql);
            ResultSet classRs = classPstmt.executeQuery();
            while (classRs.next()) {
                classStats.put(classRs.getString("classname"), classRs.getInt("count"));
            }
            request.setAttribute("classStats", classStats);
            // 获取类型：按班级/系
            String type = request.getParameter("type");
            if (type != null) {
                String sql = "";
                if ("class".equals(type)) {
                    // 没成绩也显示，用左连接
                    sql = "SELECT s.classname, s.sid, s.name, sc.usual, sc.mid, sc.finalscore, " +
                            "(sc.usual*0.3 + sc.mid*0.3 + sc.finalscore*0.4) AS total " +
                            "FROM student s LEFT JOIN score sc ON s.sid = sc.sid " +
                            "ORDER BY s.classname, total DESC";
                } else {
                    sql = "SELECT s.major, s.sid, s.name, sc.usual, sc.mid, sc.finalscore, " +
                            "(sc.usual*0.3 + sc.mid*0.3 + sc.finalscore*0.4) AS total " +
                            "FROM student s LEFT JOIN score sc ON s.sid = sc.sid " +
                            "ORDER BY s.major, total DESC";
                }

                // Map存学生信息键值对，List存学生
                List<Map<String, Object>> scoreList = new ArrayList<>();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    Map<String, Object> map = new HashMap<>();
                    if ("class".equals(type)) {
                        map.put("classname", rs.getString("classname"));
                    } else {
                        map.put("major", rs.getString("major"));
                    }
                    map.put("sid", rs.getString("sid"));
                    map.put("name", rs.getString("name"));
                    map.put("usual", rs.getDouble("usual"));
                    map.put("mid", rs.getDouble("mid"));
                    map.put("finalscore", rs.getDouble("finalscore"));
                    map.put("total", String.format("%.1f", rs.getDouble("total")));
                    scoreList.add(map);
                }
                request.setAttribute("scoreList", scoreList);
            }

            request.getRequestDispatcher("/view/stats.jsp").forward(request, response);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
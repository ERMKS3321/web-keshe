<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map.Entry" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>数据统计</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "微软雅黑";
        }

        body {
            background-color: #f5f7fa;
            padding: 20px;
        }

        .box {
            width: 90%;
            margin: 20px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }

        h2, h3 {
            color: #333;
            margin-bottom: 15px;
        }

        .stats {
            margin: 20px 0;
        }

        p {
            font-size: 16px;
            margin: 8px 0;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        table th, table td {
            border: 1px solid #eee;
            padding: 12px;
            text-align: center;
        }

        table th {
            background: #f2f5fa;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
            padding: 8px 16px;
            background: #409eff;
            color: white;
            border-radius: 4px;
            text-decoration: none;
        }

        .query-box {
            margin: 20px 0;
            font-size: 16px;
        }

        select, button {
            padding: 6px 12px;
            font-size: 14px;
            margin-left: 6px;
        }

        .tip {
            color: #666;
            margin-top: 8px;
        }
    </style>
</head>
<body>
<div class="box">
    <h2>学生数据统计</h2>

    <!-- 人数统计（始终显示） -->
    <div class="stats">
        <h3>按系统计人数</h3>
        <%
            Map<String, Integer> majorStats = (Map<String, Integer>) request.getAttribute("majorStats");
            if (majorStats != null) {
                for (Entry<String, Integer> entry : majorStats.entrySet()) {
        %>
        <p><%=entry.getKey()%>：<%=entry.getValue()%> 人</p>
        <%
                }
            }
        %>
    </div>

    <div class="stats">
        <h3>按班级统计人数</h3>
        <%
            Map<String, Integer> classStats = (Map<String, Integer>) request.getAttribute("classStats");
            if (classStats != null) {
                for (Entry<String, Integer> entry : classStats.entrySet()) {
        %>
        <p><%=entry.getKey()%>：<%=entry.getValue()%> 人</p>
        <%
                }
            }
        %>
    </div>

    <!-- ================== 选择框区域 ================== -->
    <div class="query-box">
        <form action="" method="get">  <!-- 路径留空 = 当前页 -->
            <label>请选择成绩排布方式：</label>
            <select name="type">
                <option value="major" <%= "major".equals(request.getParameter("type")) ? "selected" : "" %>>按系
                </option>
                <option value="class" <%= "class".equals(request.getParameter("type")) ? "selected" : "" %>>按班级
                </option>
            </select>
            <button type="submit">查询</button>
        </form>
        <p class="tip">总评成绩 = 平时×30% + 期中×30% + 期末×40%</p>
    </div>

    <%
        String type = request.getParameter("type");
        List<Map<String, Object>> scoreList = (List<Map<String, Object>>) request.getAttribute("scoreList");

        if (type != null && scoreList != null && !scoreList.isEmpty()) {
    %>
    <h3>成绩排布列表</h3>
    <table>
        <tr>
            <% if ("class".equals(type)) { %>
            <th>班级</th>
            <% } else { %>
            <th>系</th>
            <% } %>
            <th>学号</th>
            <th>姓名</th>
            <th>平时</th>
            <th>期中</th>
            <th>期末</th>
            <th>总评成绩</th>
        </tr>
        <%
            for (Map<String, Object> map : scoreList) {
        %>
        <tr>
            <% if ("class".equals(type)) { %>
            <td><%=map.get("classname")%>
            </td>
            <% } else { %>
            <td><%=map.get("major")%>
            </td>
            <% } %>
            <td><%=map.get("sid")%>
            </td>
            <td><%=map.get("name")%>
            </td>
            <td><%=map.get("usual")%>
            </td>
            <td><%=map.get("mid")%>
            </td>
            <td><%=map.get("finalscore")%>
            </td>
            <td><%=map.get("total")%>
            </td>
        </tr>
        <%
            }
        %>
    </table>
    <% } %>

    <a href="${pageContext.request.contextPath}/index.jsp" class="back">返回主页</a>
</div>
</body>
</html>
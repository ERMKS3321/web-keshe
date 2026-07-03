<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.xawl.model.Student" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>学生信息查询</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Microsoft YaHei"
        }

        body {
            background: #f0f2f5;
            padding: 30px
        }

        .container {
            max-width: 1000px;
            margin: 0 auto;
            background: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1)
        }

        .title {
            font-size: 24px;
            margin-bottom: 25px;
            text-align: center
        }

        .item {
            margin-bottom: 18px
        }

        label {
            display: block;
            margin-bottom: 6px;
            color: #333
        }

        input, select {
            width: 100%;
            height: 40px;
            padding: 0 10px;
            border: 1px solid #ddd;
            border-radius: 6px;
            font-size: 14px
        }

        .btn {
            width: 100%;
            height: 42px;
            background: #409eff;
            color: #fff;
            border: none;
            border-radius: 6px;
            font-size: 15px;
            cursor: pointer
        }

        .back {
            display: inline-block;
            margin-top: 15px;
            color: #409eff;
            text-decoration: none
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 30px;
        }

        table th, table td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }

        table th {
            background-color: #f5f7fa;
        }

        .empty {
            text-align: center;
            margin-top: 30px;
            font-size: 16px;
            color: #666;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="title">学生信息查询</div>
    <form action="${pageContext.request.contextPath}/QueryServlet" method="post">

        <div class="item">
            <label>学号</label>
            <input type="text" name="sid" placeholder="留空则不限制">
        </div>

        <div class="item">
            <label>系</label>
            <select name="major">
                <option value="">全部系</option>
                <option value="计算机系">计算机系</option>
                <option value="数学系">数学系</option>
                <option value="电子工程系">电子工程系</option>
            </select>
        </div>
        <div class="item">
            <label>班级</label>
            <input type="text" name="className" placeholder="留空则不限制">
        </div>
        <div class="item">
            <label>姓名</label>
            <input type="text" name="name" placeholder="留空则不限制">
        </div>
        <button class="btn" type="submit">查询</button>
    </form>

    <%-- 展示查询结果 --%>
    <%
        List<Student> stuList = (List<Student>) request.getAttribute("stuList");
        if (stuList != null) {
            if (stuList.isEmpty()) {
    %>
    <div class="empty">未查询到匹配的学生数据</div>
    <%
    } else {
    %>
    <table>
        <tr>
            <th>学号</th>
            <th>姓名</th>
            <th>性别</th>
            <th>年龄</th>
            <th>班级</th>
            <th>系</th>
            <th>职务</th>
        </tr>
        <%
            for (Student stu : stuList) {
        %>
        <tr>
            <td><%=stu.getSid()%>
            </td>
            <td><%=stu.getName()%>
            </td>
            <td><%=stu.getGender()%>
            </td>
            <td><%=stu.getAge()%>
            </td>
            <td><%=stu.getClassName()%>
            </td>
            <td><%=stu.getMajor()%>
            </td>
            <td><%=stu.getJob()%>
            </td>
        </tr>
        <%
            }
        %>
    </table>
    <%
            }
        }
    %>

    <a href="${pageContext.request.contextPath}/index.jsp" class="back">返回主页</a>
</div>
</body>
</html>
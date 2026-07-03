<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.xawl.model.Student" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>学生信息列表</title>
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
            margin: 0 auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }

        h2 {
            color: #333;
            margin-bottom: 20px;
            text-align: center;
        }

        .btn {
            display: inline-block;
            padding: 8px 16px;
            background: #409eff;
            color: white;
            border-radius: 4px;
            text-decoration: none;
            margin-bottom: 15px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        table th, table td {
            border: 1px solid #eee;
            padding: 12px;
            text-align: center;
        }

        table th {
            background: #f2f5fa;
            color: #333;
        }

        .operate a {
            padding: 4px 10px;
            border-radius: 3px;
            text-decoration: none;
            color: white;
            margin: 0 3px;
        }

        .edit {
            background: #67c23a;
        }

        .del {
            background: #f56c6c;
        }

        .back {
            margin-top: 20px;
            display: inline-block;
        }
    </style>
</head>
<body>
<div class="box">
    <h2>学生信息列表</h2>
    <a href="${pageContext.request.contextPath}/view/studentAdd.jsp" class="btn">添加学生</a>

    <table>
        <tr>
            <th>学号</th>
            <th>姓名</th>
            <th>性别</th>
            <th>年龄</th>
            <th>班级</th>
            <th>系</th>
            <th>职务</th>
            <th>操作</th>
        </tr>
        <%
            List<Student> studentList = (List<Student>) request.getAttribute("studentList");
            if (studentList != null) {
                for (Student stu : studentList) {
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
            <td class="operate">
                <a href="${pageContext.request.contextPath}/StudentServlet?action=toEdit&sid=<%=stu.getSid()%>"
                   class="edit">修改</a>
                <a href="${pageContext.request.contextPath}/StudentServlet?action=delete&sid=<%=stu.getSid()%>"
                   class="del" onclick="return confirm('确定删除？')">删除</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <a href="${pageContext.request.contextPath}/index.jsp" class="btn back">返回主页</a>
</div>
</body>
</html>
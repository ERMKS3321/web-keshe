<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.xawl.model.RewardPunish" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>奖惩信息管理</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "微软雅黑";
        }

        body {
            background: #f5f7fa;
            padding: 20px;
        }

        .box {
            width: 90%;
            margin: 20px auto;
            background: #fff;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }

        h2, h3 {
            margin-bottom: 15px;
            color: #333;
        }

        .form-box {
            margin-bottom: 30px;
        }

        p {
            margin: 10px 0;
            font-size: 16px;
        }

        input, textarea, select {
            padding: 6px 8px;
            width: 250px;
            font-size: 14px;
        }

        button {
            padding: 8px 16px;
            background: #409eff;
            color: #fff;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        th, td {
            border: 1px solid #eee;
            padding: 10px;
            text-align: center;
        }

        th {
            background: #f2f5fa;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
            padding: 8px 16px;
            background: #666;
            color: #fff;
            border-radius: 4px;
            text-decoration: none;
        }
    </style>
</head>
<body>
<div class="box">
    <h2>奖惩信息管理</h2>

    <!-- 录入表单 -->
    <div class="form-box">
        <h3>录入奖惩信息</h3>
        <form action="${pageContext.request.contextPath}/rewardPunish" method="post">
            <p>学号：<input type="text" name="sid" required></p>
            <p>类型：
                <select name="type">
                    <option value="奖励">奖励</option>
                    <option value="惩罚">惩罚</option>
                </select>
            </p>
            <p>内容：<textarea name="content" rows="3" required></textarea></p>
            <p>
                <button type="submit">保存</button>
            </p>
        </form>
    </div>

    <!-- 奖惩记录列表 -->
    <h3>奖惩记录列表</h3>
    <table>
        <tr>
            <th>学号</th>
            <th>姓名</th>
            <th>类型</th>
            <th>内容</th>
        </tr>
        <%
            List<RewardPunish> list = (List<RewardPunish>) request.getAttribute("rewardList");
            if (list != null && !list.isEmpty()) {
                for (RewardPunish rp : list) {
        %>
        <tr>
            <td><%=rp.getSid()%>
            </td>
            <td><%=rp.getName()%>
            </td>
            <td><%=rp.getType()%>
            </td>
            <td><%=rp.getContent()%>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="4">暂无奖惩记录</td>
        </tr>
        <%
            }
        %>
    </table>

    <a href="${pageContext.request.contextPath}/index.jsp" class="back">返回主页</a>
</div>
</body>
</html>
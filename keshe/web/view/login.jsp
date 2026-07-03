<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>登录</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Microsoft YaHei"
        }

        body {
            background: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh
        }

        .login-box {
            width: 360px;
            padding: 40px;
            background: white;
            border-radius: 12px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1)
        }

        .login-box h2 {
            text-align: center;
            margin-bottom: 30px;
            color: #333
        }

        .item {
            margin-bottom: 20px
        }

        input {
            width: 100%;
            height: 44px;
            padding: 0 15px;
            border: 1px solid #ddd;
            border-radius: 6px;
            font-size: 14px
        }

        button {
            width: 100%;
            height: 44px;
            background: #409eff;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px
        }

        /* 错误提示样式 */
        .msg {
            color: red;
            text-align: center;
            margin-bottom: 15px;
            font-size: 14px;
        }
    </style>
</head>
<body>
<div class="login-box">
    <h2>学生信息管理平台</h2>

    <!-- 错误信息显示 -->
    <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null && !msg.trim().isEmpty()) {
    %>
    <div class="msg"><%=msg%></div>
    <%
        }
    %>

    <form action="LoginServlet" method="post">
        <div class="item"><input type="text" name="username" placeholder="用户名"></div>
        <div class="item"><input type="password" name="password" placeholder="密码"></div>
        <button type="submit">登录</button>
    </form>
</div>
</body>
</html>
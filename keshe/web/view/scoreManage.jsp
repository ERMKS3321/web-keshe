<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>成绩录入</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "微软雅黑";
        }

        body {
            background-color: #f5f7fa;
            padding: 30px;
        }

        .form-box {
            width: 500px;
            margin: 30px auto;
            background: white;
            padding: 35px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }

        .item {
            margin: 15px 0;
        }

        label {
            display: inline-block;
            width: 100px;
            font-weight: bold;
            color: #555;
        }

        input {
            padding: 8px 10px;
            width: 280px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }

        .sub {
            background: #409eff;
            color: white;
            border: none;
            padding: 10px;
            width: 100px;
            cursor: pointer;
            border-radius: 4px;
        }

        .back {
            margin-left: 20px;
            color: #409eff;
            text-decoration: none;
        }
    </style>
</head>
<body>
<div class="form-box">
    <h2>学生成绩录入</h2>
    <form action="${pageContext.request.contextPath}/ScoreServlet" method="post">
        <div class="item">
            <label>学生学号：</label>
            <input type="text" name="sid" required>
        </div>
        <div class="item">
            <label>平时成绩：</label>
            <input type="text" name="usual">
        </div>
        <div class="item">
            <label>期中成绩：</label>
            <input type="text" name="mid">
        </div>
        <div class="item">
            <label>期末成绩：</label>
            <input type="text" name="finalscore">
        </div>
        <div class="item">
            <input type="submit" value="提交成绩" class="sub">
            <a href="${pageContext.request.contextPath}/index.jsp" class="back">返回主页</a>
        </div>
    </form>
</div>
</body>
</html>
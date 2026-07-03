<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>修改学生</title>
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
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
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
            width: 80px;
            font-weight: bold;
            color: #555;
        }
        input, select {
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
    <h2>修改学生信息</h2>
    <form action="${pageContext.request.contextPath}/StudentServlet?action=edit" method="post">
        <input type="hidden" name="sid" value="${student.sid}">
        <div class="item">
            <label>姓名：</label>
            <input type="text" name="name" value="${student.name}">
        </div>
        <div class="item">
            <label>性别：</label>
            <input type="text" name="gender" value="${student.gender}">
        </div>
        <div class="item">
            <label>年龄：</label>
            <input type="text" name="age" value="${student.age}">
        </div>
        <div class="item">
            <label>班级：</label>
            <input type="text" name="className" value="${student.className}">
        </div>
        <div class="item">
            <label>系：</label>
            <select name="major">
                <option ${student.major=='计算机系'?'selected':''}>计算机系</option>
                <option ${student.major=='数学系'?'selected':''}>数学系</option>
                <option ${student.major=='电子工程系'?'selected':''}>电子工程系</option>
            </select>
        </div>
        <div class="item">
            <label>职务：</label>
            <input type="text" name="job" value="${student.job}">
        </div>
        <div class="item">
            <input type="submit" value="更新" class="sub">
            <a href="${pageContext.request.contextPath}/StudentServlet?action=list" class="back">返回列表</a>
        </div>
    </form>
</div>
</body>
</html>
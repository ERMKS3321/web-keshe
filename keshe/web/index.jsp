<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>学生信息管理平台</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Microsoft YaHei", sans-serif;
        }

        body {
            background: linear-gradient(135deg, #f0f2f5 0%, #e0e6ed 100%);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
            padding: 40px;
        }

        .title {
            font-size: 32px;
            color: #2c3e50;
            margin-bottom: 60px;
            font-weight: 600;
            letter-spacing: 2px;
        }

        .menu {
            display: flex;
            gap: 25px;
            justify-content: center;
            width: 100%;
            max-width: 1200px;
        }

        .card {
            flex: 1;
            min-width: 180px;
            height: 140px;
            background-color: #ffffff;
            border-radius: 16px;
            box-shadow: 0 4px 16px rgba(0, 0, 0, 0.06);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            text-decoration: none;
            color: #333;
            font-size: 18px;
            transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
        }

        .card::before {
            font-size: 36px;
            margin-bottom: 12px;
            opacity: 0.7;
        }

        .card:nth-child(1)::before {
            content: "👨‍🎓";
        }

        .card:nth-child(2)::before {
            content: "📝";
        }

        .card:nth-child(3)::before {
            content: "🏆";
        }

        .card:nth-child(4)::before {
            content: "🔍";
        }

        .card:nth-child(5)::before {
            content: "📊";
        }

        .card:hover {
            background-color: #409eff;
            color: #fff;
            transform: translateY(-8px);
            box-shadow: 0 12px 24px rgba(64, 158, 255, 0.25);
        }
    </style>
</head>
<body>
<div class="title">学生信息管理平台</div>
<div class="menu">
    <a href="${pageContext.request.contextPath}/StudentServlet?action=list" class="card">学生管理</a>
    <a href="${pageContext.request.contextPath}/view/scoreManage.jsp" class="card">成绩管理</a>
    <a href="${pageContext.request.contextPath}/rewardPunish" class="card">奖惩管理</a>
    <a href="${pageContext.request.contextPath}/view/query.jsp" class="card">信息查询</a>
    <a href="${pageContext.request.contextPath}/StatsServlet" class="card">统计分析</a>
</div>
</body>
</html>
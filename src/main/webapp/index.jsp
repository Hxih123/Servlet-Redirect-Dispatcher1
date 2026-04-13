<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>首页</title>
</head>
<body>
    <h2 align="center">任务1：重定向/转发/属性</h2>
    <hr>
    <!-- 搜索表单 -->
    <form action="search" method="get" align="center">
        搜索：<input type="text" name="keyword" placeholder="输入搜索内容">
        <input type="submit" value="搜索">
    </form>
    <br>
    <div align="center">
        <a href="register">点击去注册</a>
    </div>
</body>
</html>
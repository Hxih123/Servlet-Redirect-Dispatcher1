<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>用户中心</title>
</head>
<body>
    <h2 align="center">登录成功！</h2>
    <h3 align="center">欢迎用户：<%= request.getAttribute("user") %></h3>
</body>
</html>
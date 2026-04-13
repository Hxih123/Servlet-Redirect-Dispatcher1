<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>登录</title>
</head>
<body>
    <h2 align="center">用户登录</h2>
    <hr>
    <form action="login" method="get" align="center">
        用户名：<input name="username"><br><br>
        密&nbsp;&nbsp;&nbsp;码：<input name="pwd" type="password"><br><br>
        <input type="submit" value="登录">
    </form>
    <!-- 显示错误信息 -->
    <h3 align="center" style="color: red">
        <%= request.getAttribute("msg") == null ? "" : request.getAttribute("msg") %>
    </h3>
</body>
</html>
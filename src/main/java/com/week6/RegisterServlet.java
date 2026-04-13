package com.week3;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 注册Servlet → 重定向到登录页
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            // 响应重定向（同服务器）
            response.sendRedirect("login.jsp");
            // 跨服务器重定向：response.sendRedirect("https://www.baidu.com");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
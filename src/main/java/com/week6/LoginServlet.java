package com.week3;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 登录Servlet → 请求转发+Request属性
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            // 获取前端参数
            String username = request.getParameter("username");
            String pwd = request.getParameter("pwd");

            // 模拟登录验证
            if ("admin".equals(username) && "123456".equals(pwd)) {
                // 存入Request属性
                request.setAttribute("user", username);
                // 请求转发到用户页
                RequestDispatcher dispatcher = request.getRequestDispatcher("userInfo.jsp");
                dispatcher.forward(request, response);
            } else {
                // 存入错误信息
                request.setAttribute("msg", "用户名或密码错误！");
                // 转发回登录页
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package com.week3;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

// 搜索Servlet → 接收表单参数
public class SearchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            // 获取搜索关键词
            String keyword = request.getParameter("keyword");
            out.println("<h2>你搜索的内容：" + keyword + "</h2>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
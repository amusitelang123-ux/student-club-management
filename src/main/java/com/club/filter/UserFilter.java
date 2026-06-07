package com.club.filter;

import com.club.entity.Student;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(2)
public class UserFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String path = req.getRequestURI();

        // 只拦截 /user/** 路径
        if (!path.startsWith("/user/")) {
            chain.doFilter(request, response);
            return;
        }

        // 静态资源、登录/登出 API 放行
        if (path.endsWith(".html") || path.endsWith(".css") || path.endsWith(".js")
                || path.endsWith(".ico") || path.endsWith(".png") || path.endsWith(".svg")
                || path.equals("/user/login") || path.equals("/user/logout")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            res.setContentType("application/json;charset=UTF-8");
            res.setStatus(401);
            res.getWriter().write("{\"code\":401,\"message\":\"用户未登录\"}");
            return;
        }

        chain.doFilter(request, response);
    }
}

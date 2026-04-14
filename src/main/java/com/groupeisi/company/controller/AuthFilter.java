package com.groupeisi.company.controller;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.logging.Logger;

public class AuthFilter implements Filter {

    private static final Logger LOGGER = Logger.getLogger(AuthFilter.class.getName());

    @Override
    public void init(FilterConfig filterConfig) {
        LOGGER.info("AuthFilter initialized");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getRequestURI().substring(req.getContextPath().length());

        // Ressources publiques (login, logout, fichiers statiques éventuels)
        boolean isLoginRequest = path.equals("/login") || path.equals("/index.jsp") || path.equals("/");
        boolean isLogoutRequest = path.equals("/logout");
        boolean isStaticResource = path.startsWith("/resources/") || path.startsWith("/assets/") || path.startsWith("/css/") || path.startsWith("/js/");

        HttpSession session = req.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        if (loggedIn || isLoginRequest || isStaticResource || isLogoutRequest) {
            chain.doFilter(request, response);
        } else {
            LOGGER.info("Unauthorized access, redirecting to login page");
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }

    @Override
    public void destroy() {
        // nothing to destroy
    }
}


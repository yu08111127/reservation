package com.example.reservation;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private String ADMIN_USER;
    private String ADMIN_PASS;

    @Override
    public void init() throws ServletException {
        Properties props = new Properties();
        try (InputStream in = getServletContext().getResourceAsStream("/WEB-INF/admin.properties")) {
            if (in == null) throw new ServletException("admin.properties が見つかりません");
            props.load(in);
            ADMIN_USER = props.getProperty("username");
            ADMIN_PASS = props.getProperty("password");
        } catch (IOException e) {
            throw new ServletException("管理者情報の読み込みに失敗しました", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/user_login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String action = request.getParameter("action"); // "register" なら新規登録

        HttpSession session = request.getSession();

        if ("register".equals(action)) {
            // 登録成功 → セッションにセット
            session.setAttribute("username", username);
            session.setAttribute("role", "user"); // 新規登録は一般ユーザー
            response.sendRedirect(request.getContextPath() + "/reservation");
            return;
        }

        // 管理者ログイン判定
        if (ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) {
            session.setAttribute("username", username);
            session.setAttribute("role", "admin");
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            // 一般ユーザー
            session.setAttribute("username", username);
            session.setAttribute("role", "user");
            response.sendRedirect(request.getContextPath() + "/reservation");
        }
    }
}
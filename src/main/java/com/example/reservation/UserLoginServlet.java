package com.example.reservation;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/userLogin")
public class UserLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 簡易例としてハードコード（DBあればDB認証に置換）
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 一般ユーザー用ログイン画面にフォワード
        request.getRequestDispatcher("/jsp/user_login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 認証処理（簡易例）
        if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // 予約入力画面へ
            response.sendRedirect(request.getContextPath() + "/reservation");
        } else {
            request.setAttribute("errorMessage", "ユーザー名とパスワードを入力してください");
            request.getRequestDispatcher("/jsp/user_login.jsp").forward(request, response);
        }
    }
}
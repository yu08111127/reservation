package com.example.reservation;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/userRegister")
public class UserRegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 簡易例として登録情報はメモリに保存（本番はDB使用）
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
            // 本来はDBに保存
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // 登録後は予約入力画面へ
            response.sendRedirect(request.getContextPath() + "/reservation");
        } else {
            request.setAttribute("errorMessage", "ユーザー名とパスワードを入力してください");
            request.getRequestDispatcher("/jsp/user_login.jsp").forward(request, response);
        }
    }
}
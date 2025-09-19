package com.example.reservation;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/user")
public class UserServlet extends HttpServlet {

    private static final List<User> users = new CopyOnWriteArrayList<>();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("register".equals(action)) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
                request.setAttribute("errorMessage", "ユーザー名とパスワードを入力してください。");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            // 重複チェック
            boolean exists = users.stream().anyMatch(u -> u.getUsername().equals(username));
            if (exists) {
                request.setAttribute("errorMessage", "このユーザー名は既に存在します。");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            users.add(new User(username, password));
            request.setAttribute("successMessage", "登録が完了しました。ログインしてください。");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

        } else if ("login".equals(action)) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            boolean authenticated = users.stream()
                    .anyMatch(u -> u.getUsername().equals(username) && u.getPassword().equals(password));

            if (authenticated) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                response.sendRedirect(request.getContextPath() + "/reservation?action=list");
            } else {
                request.setAttribute("errorMessage", "ユーザー名またはパスワードが違います。");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        }
    }
}
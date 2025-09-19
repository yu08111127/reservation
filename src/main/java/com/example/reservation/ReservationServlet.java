package com.example.reservation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/reservation")
public class ReservationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 仮の予約リスト（後でDBに置き換え可能）
    private static List<Reservation> reservations = new ArrayList<>();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        if ("list".equals(action)) {
            // 一覧表示
            request.setAttribute("reservations", reservations);
            request.getRequestDispatcher("/jsp/list.jsp").forward(request, response);
        } else {
            // 予約入力画面
            request.getRequestDispatcher("/jsp/reservation.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String username = (String) session.getAttribute("username");
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String name = request.getParameter("name");
            String reservationTime = request.getParameter("reservation_time");

            // 予約追加
            int id = reservations.size() + 1;
            reservations.add(new Reservation(id, name, username, reservationTime));

            // 成功メッセージをリクエスト属性にセットして同じ画面へ
            request.setAttribute("successMessage", "予約を追加しました");
            request.getRequestDispatcher("/jsp/reservation.jsp").forward(request, response);
            return;

        } else if ("import_csv".equals(action)) {
            // CSVインポート処理（省略）
            request.setAttribute("successMessage", "CSVをインポートしました");
            request.getRequestDispatcher("/jsp/reservation.jsp").forward(request, response);
            return;
        }

        // その他は入力画面に戻す
        request.getRequestDispatcher("/jsp/reservation.jsp").forward(request, response);
    }

    // 仮の予約クラス
    public static class Reservation {
        private int id;
        private String name;
        private String username;
        private String reservationTime;

        public Reservation(int id, String name, String username, String reservationTime) {
            this.id = id;
            this.name = name;
            this.username = username;
            this.reservationTime = reservationTime;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public String getUsername() { return username; }
        public String getReservationTime() { return reservationTime; }
    }
}
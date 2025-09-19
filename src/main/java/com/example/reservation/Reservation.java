package com.example.reservation;

import java.time.LocalDateTime;

public class Reservation {
    private int id;
    private String name;
    private LocalDateTime reservationTime;
    private String username; // ログインユーザー情報

    public Reservation(int id, String name, LocalDateTime reservationTime, String username) {
        this.id = id;
        this.name = name;
        this.reservationTime = reservationTime;
        this.username = username;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getReservationTime() { return reservationTime; }
    public String getUsername() { return username; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setReservationTime(LocalDateTime reservationTime) { this.reservationTime = reservationTime; }
    public void setUsername(String username) { this.username = username; }
}
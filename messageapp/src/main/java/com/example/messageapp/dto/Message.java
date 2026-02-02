package com.example.messageapp.dto;

import java.time.LocalDateTime;

public class Message {
    private int id;
    private String title;
    private String text;
    private LocalDateTime time;

    // Конструкторы
    public Message() {}

    public Message(int id, String title, String text, LocalDateTime time) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.time = time;
    }

    // Геттеры
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getText() { return text; }
    public LocalDateTime getTime() { return time; }

    // Сеттеры
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setText(String text) { this.text = text; }
    public void setTime(LocalDateTime time) { this.time = time; }
}
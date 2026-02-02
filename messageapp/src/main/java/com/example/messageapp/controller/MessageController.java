package com.example.messageapp.controller;

import com.example.messageapp.dto.Message;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/message")
public class MessageController {

    private final List<Message> messages = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    // Инициализация
    public MessageController() {
        messages.add(new Message(idCounter.getAndIncrement(), "Приветствие",
                "Добро пожаловать в наше приложение!",
                LocalDateTime.now().minusDays(2)));
        messages.add(new Message(idCounter.getAndIncrement(), "Уведомление",
                "Завтра собрание в 09:00",
                LocalDateTime.now().minusHours(5)));
    }

    @GetMapping
    public List<Message> getAllMessages() {
        return messages;
    }

    @GetMapping("/{id}")
    public Message getMessageById(@PathVariable int id) {
        for (Message message : messages) {
            if (message.getId() == id) {
                return message;
            }
        }
        return null;
    }

    @PostMapping
    public Message addMessage(@RequestBody Message message) {
        message.setId(idCounter.getAndIncrement());
        message.setTime(LocalDateTime.now());
        messages.add(message);
        return message;
    }

    @PutMapping("/{id}")
    public Message updateMessage(@PathVariable int id, @RequestBody Message updatedMessage) {
        for (int i = 0; i < messages.size(); i++) {
            Message message = messages.get(i);
            if (message.getId() == id) {
                updatedMessage.setId(id);
                // Сохраняем время, если не указано новое
                if (updatedMessage.getTime() == null) {
                    updatedMessage.setTime(message.getTime());
                }
                messages.set(i, updatedMessage);
                return updatedMessage;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteMessage(@PathVariable int id) {
        messages.removeIf(message -> message.getId() == id);
        return "Message with id " + id + " deleted";
    }
}
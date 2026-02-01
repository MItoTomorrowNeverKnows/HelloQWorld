package com.quiz.entity.room;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

public class Room {
    private final String roomId;
    private String password;
    private final AtomicBoolean isActive = new AtomicBoolean(false);
    private final Queue<String> participants = new ConcurrentLinkedQueue<>();

    public Room(String roomId) {
        this.roomId = roomId;
    }

    // 最初の一人だけが部屋をセットアップできる
    public boolean setup(String password, String creatorHandle) {
        if (isActive.compareAndSet(false, true)) {
            this.password = password;
            this.participants.add(creatorHandle);
            return true;
        }
        return false;
    }

    // パスワードが合っていれば参加できる
    public boolean join(String password, String handle) {
        if (isActive.get() && this.password.equals(password)) {
            participants.add(handle);
            return true;
        }
        return false;
    }

    public List<String> getParticipantsList() {
        return List.copyOf(participants);
    }

    public String getRoomId() { return roomId; }
    public boolean isActive() { return isActive.get(); }
    public int getParticipantCount() { return participants.size(); }
}
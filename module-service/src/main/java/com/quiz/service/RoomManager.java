package com.quiz.service;

import com.quiz.entity.room.Room;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.IntStream;

public class RoomManager {
    // スレッドセーフなMap。Java Gold頻出の「ConcurrentHashMap」を使用。
    private static final Map<String, Room> rooms = new ConcurrentHashMap<>();

    // 静的初期化ブロックで、最初に10個の部屋を用意しておく
    static {
        IntStream.rangeClosed(1, 10).forEach(i -> {
            String id = "ROOM-" + String.format("%03d", i);
            rooms.put(id, new Room(id));
        });
    }

    /**
     * 全ての部屋IDを取得する
     */
    public List<String> getAllRoomIds() {
        return rooms.keySet().stream().sorted().toList();
    }

    /**
     * 指定した部屋を取得する
     */
    public Room getRoom(String roomId) {
        return rooms.get(roomId);
    }

    /**
     * 入室処理（ロジック）
     * 仮想スレッドから呼ばれることを想定
     */
    public String processJoin(String roomId, String password, String handle) {
        Room room = rooms.get(roomId);
        if (room == null) return "エラー：部屋が存在しません。";

        // 部屋がまだ使われていない場合（初期化）
        if (!room.isActive()) {
            boolean success = room.setup(password, handle);
            return success ? "部屋を作成しました！" : "作成に失敗しました（誰かが先に作成した可能性があります）。";
        }

        // 部屋が使用中の場合（参加）
        boolean success = room.join(password, handle);
        return success ? "入室に成功しました！" : "パスワードが間違っています。";
    }
}
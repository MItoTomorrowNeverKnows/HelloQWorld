package com.quiz.controller;

import com.quiz.service.RoomManager;
import com.quiz.entity.room.Room;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/HelloQWorld")
public class IndexServlet extends HttpServlet {
    private final RoomManager roomManager = new RoomManager();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. データの準備
        List<Room> rooms = roomManager.getAllRoomIds().stream()
                .map(roomManager::getRoom)
                .collect(Collectors.toList());

        // 2. JSPにデータを渡す (リクエストスコープ)
        req.setAttribute("rooms", rooms);

        // 3. index.jsp へ画面表示を依頼
        req.getRequestDispatcher("/WEB-INF/jsp/index.jsp").forward(req, resp);
    }
}
package com.quiz.controller;

import com.quiz.service.RoomManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.Executors;

@WebServlet("/join")
public class JoinServlet extends HttpServlet {
    private final RoomManager roomManager = new RoomManager();

    long startTime = System.nanoTime(); // ナノ秒単位でより精密に計測

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String roomId = req.getParameter("roomId");
        String handle = req.getParameter("handle");
        String pass = req.getParameter("pass");
        String mode = req.getParameter("mode");

        if ("stress".equals(mode)) {
        // 💡 1万個の仮想スレッドを生成・実行
            try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                for (int i = 0; i < 100000; i++) {
                    final String botName = String.format("test%04d", i);
                    executor.submit(() -> {
                        // 各仮想スレッドが RoomManager を通じて入室
                        roomManager.processJoin(roomId, pass, botName);
                    });
                }
            } // ここで全仮想スレッドの完了を待機（Closeable）
        }

        // 通常の入室処理（自分の分）
        roomManager.processJoin(roomId, pass, handle);

        long endTime = System.nanoTime();
        // ミリ秒に変換してセット（1,000,000ナノ秒 = 1ミリ秒）
        double durationMillis = (endTime - startTime) / 1_000_000.0;
        req.setAttribute("processTime", String.format("%.2f", durationMillis));

        // 部屋画面へフォワード
        req.setAttribute("room", roomManager.getRoom(roomId));
        req.getRequestDispatcher("/WEB-INF/jsp/room.jsp").forward(req, resp);

        // 💡 仮想スレッドの投入ポイント！
        // 仮想スレッド内で処理を行い、その完了を待機する（またはメインスレッドで実行）
        // 今回は「入室処理」自体を確実に終わらせてから次へ進みます
        // String result = roomManager.processJoin(roomId, pass, handle);

        // if (result.contains("成功") || result.contains("作成")) {
        //     // 成功したら、その部屋の情報を取得して room.jsp へ
        //     req.setAttribute("room", roomManager.getRoom(roomId));
        //     req.getRequestDispatcher("/WEB-INF/jsp/room.jsp").forward(req, resp);
        // } else {
        //     // 失敗したらロビーにリダイレクト（本当はエラーメッセージを出したいところ）
        //     resp.sendRedirect("HelloQWorld");
        // }
    }
}
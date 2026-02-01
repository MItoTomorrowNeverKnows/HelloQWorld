<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.quiz.entity.room.Room" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>クイズロビー</title>
    <style>
        .room-card { border: 1px solid #ccc; padding: 10px; margin: 10px; display: inline-block; width: 250px; }
        .active { background-color: #e7f3ff; }
        .empty { background-color: #f9f9f9; }
    </style>
</head>
<body>
    <h1>早押しクイズ 待機ロビー</h1>
    <div class="container">
        <%
            List<Room> rooms = (List<Room>) request.getAttribute("rooms");
            for (Room room : rooms) {
        %>
            <div class="room-card <%= room.isActive() ? "active" : "empty" %>">
                <h3><%= room.getRoomId() %></h3>
                <p>状態: <%= room.isActive() ? "使用中" : "空き" %></p>
                <p>参加人数: <%= room.getParticipantCount() %>名</p>
                
                <form action="join" method="post">
                    <input type="hidden" name="roomId" value="<%= room.getRoomId() %>">
                    <input type="text" name="handle" placeholder="ハンドルネーム" required><br>
                    <input type="password" name="pass" placeholder="パスワード" required><br>
                    <button type="submit">
                        <%= room.isActive() ? "入室する" : "部屋を作成する" %>
                    </button>
                </form>
            </div>
        <% } %>
    </div>
</body>
</html>
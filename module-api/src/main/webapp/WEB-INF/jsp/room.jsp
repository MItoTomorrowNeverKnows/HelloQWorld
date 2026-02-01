<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.quiz.entity.room.Room" %>
<html>
<head>
    <title>部屋: <%= ((Room)request.getAttribute("room")).getRoomId() %></title>
    <style>
        .participant-badge { 
            display: inline-block; 
            padding: 8px 15px; 
            margin: 5px; 
            background-color: #4CAF50; 
            color: white; 
            border-radius: 20px; 
            font-family: sans-serif;
        }
        .lobby-link { display: block; margin-top: 20px; color: #666; }
        .participant-list {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(100px, 1fr));
            gap: 5px;
            font-size: 0.8em;
        }
    </style>
</head>
<body>
    <% Room room = (Room) request.getAttribute("room"); %>
    
    <h1>ルーム: <%= room.getRoomId() %></h1>
    <div style="background: #333; color: #fff; padding: 15px; border-radius: 8px; margin-bottom: 20px;">
        <h2 style="margin: 0; color: #00ff00;">⚡ Virtual Thread Performance</h2>
        <p style="font-size: 1.2em; margin: 10px 0 0 0;">
            <%= room.getParticipantCount() %>件の入室処理にかかった時間: 
            <strong style="font-size: 1.5em; color: #ffcc00;"><%= request.getAttribute("processTime") %></strong> ms
        </p>
    </div>
    <h3>参加者一覧 (<%= room.getParticipantCount() %>名)</h3>

    <div class="participant-list">
        <%-- Roomエンティティに保持されている参加者リストをループで表示 --%>
        <% for (String handle : room.getParticipantsList()) { %>
            <div class="participant-badge">
                👤 <%= handle %>
            </div>
        <% } %>
    </div>

    <a href="HelloQWorld" class="lobby-link">← ロビーに戻る</a>
</body>
</html>
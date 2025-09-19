<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<html>
<head>
    <title>ログイン</title>
    <link rel="stylesheet" href="../../style.css">
</head>
<body>
<div class="login-container">
    <h2>管理者ログイン</h2>

    <c:if test="${not empty errorMessage}">
        <p class="error-message">${errorMessage}</p>
    </c:if>

    <form method="post" action="login">
        <p>
            <label>ユーザー名:</label>
            <input type="text" name="username" required>
        </p>
        <p>
            <label>パスワード:</label>
            <input type="password" name="password" required>
        </p>
        <p>
            <button type="submit" class="button">ログイン</button>
        </p>
    </form>
</div>
</body>
</html>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>新規登録</title>
<link rel="stylesheet" href="<c:url value='/style.css' />">
</head>
<body>
<div class="login-container">
    <h2>新規登録</h2>
    <c:url var="registerUrl" value="/user" />
    <form action="${registerUrl}" method="post">
        <input type="hidden" name="action" value="register">
        <p>
            <label for="username">ユーザー名:</label>
            <input type="text" id="username" name="username" required>
        </p>
        <p>
            <label for="password">パスワード:</label>
            <input type="password" id="password" name="password" required>
        </p>
        <input type="submit" value="登録" class="button">
        <span class="error-message"><c:out value="${errorMessage}" /></span>
        <span class="success-message"><c:out value="${successMessage}" /></span>
    </form>
    <div style="margin-top:20px; text-align:center;">
        <a href="<c:url value='/login.jsp' />" class="button secondary">ログイン画面に戻る</a>
    </div>
</div>
</body>
</html>
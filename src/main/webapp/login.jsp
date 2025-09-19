<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ログイン</title>
<link rel="stylesheet" href="<c:url value='/style.css' />">
</head>
<body>
<div class="login-container">
    <h2>ログイン</h2>
    <c:url var="loginUrl" value="/user" />
    <form action="${loginUrl}" method="post">
        <input type="hidden" name="action" value="login">
        <p>
            <label for="username">ユーザー名:</label>
            <input type="text" id="username" name="username" required>
        </p>
        <p>
            <label for="password">パスワード:</label>
            <input type="password" id="password" name="password" required>
        </p>
        <input type="submit" value="ログイン" class="button">
        <span class="error-message"><c:out value="${errorMessage}" /></span>
        <span class="success-message"><c:out value="${successMessage}" /></span>
    </form>

    <!-- 新規登録リンク -->
    <div class="register-link" style="margin-top:20px; text-align:center;">
        <p>アカウントをお持ちでない場合はこちらから新規登録してください。</p>
        <a href="<c:url value='/register.jsp' />" class="button secondary">新規登録</a>
    </div>
</div>
</body>
</html>
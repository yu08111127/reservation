<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>ユーザーログイン・新規登録</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="container">

<h1>ログイン / 新規登録</h1>

<!-- ログインフォーム -->
<h2>ログイン</h2>
<form action="${pageContext.request.contextPath}/login" method="post">
    <input type="hidden" name="action" value="login">
    <p>
        <label for="username">ユーザー名:</label>
        <input type="text" id="username" name="username" value="<c:out value='${param.username}'/>" required>
    </p>
    <p>
        <label for="password">パスワード:</label>
        <input type="password" id="password" name="password" required>
    </p>
    <span class="error-message"><c:out value="${errorMessage}" /></span>
    <div class="button-group">
        <input type="submit" value="ログイン">
    </div>
</form>

<hr>

<!-- 新規登録フォーム -->
<h2>新規登録</h2>
<form action="${pageContext.request.contextPath}/login" method="post">
    <input type="hidden" name="action" value="register">
    <p>
        <label for="new_username">ユーザー名:</label>
        <input type="text" id="new_username" name="username" required>
    </p>
    <p>
        <label for="new_password">パスワード:</label>
        <input type="password" id="new_password" name="password" required>
    </p>
    <div class="button-group">
        <input type="submit" value="登録">
    </div>
</form>

</div>
</body>
</html>
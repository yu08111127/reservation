<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>管理者ログイン</title>
</head>
<body>
    <h2>管理者ログイン</h2>
    <form action="<%=request.getContextPath()%>/admin" method="post">
        <label>ユーザー名: <input type="text" name="username" required /></label><br>
        <label>パスワード: <input type="password" name="password" required /></label><br>
        <input type="submit" value="ログイン" />
    </form>
    <p style="color:red;">
        ${error != null ? error : ""}
    </p>
</body>
</html>
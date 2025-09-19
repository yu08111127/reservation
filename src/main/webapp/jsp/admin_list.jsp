<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>管理画面 - 予約一覧</title>
    <link rel="stylesheet" type="text/css" href="../../style.css">
</head>
<body>
<h2>管理画面 - 予約一覧</h2>

<!-- ログアウトリンク -->
<div style="text-align:right;">
    <a href="${pageContext.request.contextPath}/logout">ログアウト</a>
</div>

<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>予約名</th>
        <th>ユーザー名</th>
        <th>予約日時</th>
        <th>操作</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="reservation" items="${reservations}">
        <tr>
            <td><c:out value="${reservation.id}" /></td>
            <td><c:out value="${reservation.name}" /></td>
            <td><c:out value="${reservation.username}" /></td>
            <td><c:out value="${reservation.reservationTime}" /></td>
            <td>
                <form action="${pageContext.request.contextPath}/admin" method="post" style="display:inline">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${reservation.id}">
                    <input type="submit" value="削除">
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<br>
<a href="../../index.jsp">トップへ戻る</a>
</body>
</html>
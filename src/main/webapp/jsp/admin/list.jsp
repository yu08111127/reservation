<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 
<!DOCTYPE html> 
<html lang="ja"> 
<head> 
<meta charset="UTF-8"> 
<title>予約一覧</title> 
<link rel="stylesheet" href="style.css"> 
</head> 
<body> 
<div class="container"> 

<h1>予約一覧</h1> 

<!-- ログアウトリンク（管理者画面と同じ方式） -->
<div style="text-align:right;">
    <a href="${pageContext.request.contextPath}/logout">ログアウト</a>
</div>

<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>名前</th>
            <th>予約日時</th>
            <th>操作</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="reservation" items="${reservations}">
            <tr>
                <td><c:out value="${reservation.id}" /></td>
                <td><c:out value="${reservation.name}" /></td>
                <td><c:out value="${reservation.reservationTime}" /></td>
                <td>
                    <form action="${pageContext.request.contextPath}/reservation" method="post" style="display:inline">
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
<a href="reservation.jsp">予約入力画面に戻る</a>

</div> 
</body> 
</html>
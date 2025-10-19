<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Danh sách bài hát</title>
</head>
<body>
<h2>Danh sách bài hát</h2>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Tên bài hát</th>
        <th>Tác giả</th>
        <th>Thời lượng</th>
        <th>Giá</th>
        <th>Ngày ra mắt</th>
    </tr>

    <c:forEach var="bh" items="${listBaiHat}">
        <tr>
            <td>${bh.id}</td>
            <td>${bh.tenBaiHat}</td>
            <td>${bh.tenTacGia}</td>
            <td>${bh.thoiLuong}</td>
            <td>${bh.gia}</td>
            <td>${bh.ngayRaMat}</td>
        </tr>
    </c:forEach>
</table>

</body>
</html>

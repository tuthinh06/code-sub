<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 30/09/2025
  Time: 10:20 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Quan ly banh trung thu</title>
</head>
<body>
<h1>Quản lý Bánh Trung Thu</h1>

<form action="${pageContext.request.contextPath}/banh/search" method="get">
    <input type="text" name="ma" placeholder="Nhập mã bánh cần tìm"/>
    <button type="submit">Tìm kiếm</button>
</form>

<a href="${pageContext.request.contextPath}/banh/view-add">Thêm mới Bánh</a>

<table border="1" cellpadding="5">
    <tr>
        <th>STT</th>
        <th>Mã</th>
        <th>Loại bánh</th>
        <th>Nhân bánh</th>
        <th>Số lượng</th>
        <th>Giá tiền</th>
        <th>Action</th>
    </tr>
    <c:forEach items="${list}" var="b" varStatus="st">
        <tr>
            <td>${st.index + 1}</td>
            <td>${b.ma}</td>
            <td>${b.loaiBanh}</td>
            <td>${b.nhanBanh}</td>
            <td>${b.soLuong}</td>
            <td>${b.giaTien}</td>
            <td>
                <a href="${pageContext.request.contextPath}/banh/detail?ma=${b.ma}">Detail</a>
                <a href="${pageContext.request.contextPath}/banh/view-edit?ma=${b.ma}">Edit</a>
                <a href="${pageContext.request.contextPath}/banh/remove?ma=${b.ma}"
                   onclick="return confirm('Bạn có chắc chắn muốn xóa?')">Remove</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>

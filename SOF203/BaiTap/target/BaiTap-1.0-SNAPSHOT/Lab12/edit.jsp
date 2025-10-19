<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 30/09/2025
  Time: 10:21 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Cap nhat</title>
</head>
<body>
<h1>Cập nhật bánh trung thu</h1>

<form action="${pageContext.request.contextPath}/banh/edit" method="post">
    Mã: <input type="text" name="ma" value="${banh.ma}" readonly/><br/><br/>
    Loại bánh:
    <select name="loaiBanh">
        <option value="Bánh nướng" <c:if test="${banh.loaiBanh == 'Bánh nướng'}">selected</c:if>>Bánh nướng</option>
        <option value="Bánh dẻo" <c:if test="${banh.loaiBanh == 'Bánh dẻo'}">selected</c:if>>Bánh dẻo</option>
    </select><br/><br/>
    Nhân bánh: <input type="text" name="nhanBanh" value="${banh.nhanBanh}" required/><br/><br/>
    Số lượng: <input type="number" name="soLuong" value="${banh.soLuong}" required/><br/><br/>
    Giá tiền: <input type="number" name="giaTien" value="${banh.giaTien}" required/><br/><br/>
    <button type="submit">Cập nhật</button>
    <a href="${pageContext.request.contextPath}/banh/get-all">Quay lại</a>
</form>
</body>
</html>

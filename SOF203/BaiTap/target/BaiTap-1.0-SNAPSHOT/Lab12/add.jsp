<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 30/09/2025
  Time: 10:21 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Them</title>
</head>
<body>
<h1>Thêm bánh trung thu mới</h1>

<form action="${pageContext.request.contextPath}/banh/add" method="post">
    Mã: <input type="text" name="ma" required/><br/><br/>
    Loại bánh:
    <select name="loaiBanh">
        <option value="Bánh nướng">Bánh nướng</option>
        <option value="Bánh dẻo">Bánh dẻo</option>
    </select><br/><br/>
    Nhân bánh: <input type="text" name="nhanBanh" required/><br/><br/>
    Số lượng: <input type="number" name="soLuong" required/><br/><br/>
    Giá tiền: <input type="number" name="giaTien" required/><br/><br/>
    <button type="submit">Thêm</button>
    <a href="${pageContext.request.contextPath}/banh/get-all">Quay lại</a>
</form>
</body>
</html>

<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 30/09/2025
  Time: 10:22 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Chi tiet</title>
</head>
<body>
<h1>Chi tiết bánh trung thu</h1>

<table border="1" cellpadding="5">
    <tr>
        <th>Mã</th>
        <td>${banh.ma}</td>
    </tr>
    <tr>
        <th>Loại bánh</th>
        <td>${banh.loaiBanh}</td>
    </tr>
    <tr>
        <th>Nhân bánh</th>
        <td>${banh.nhanBanh}</td>
    </tr>
    <tr>
        <th>Số lượng</th>
        <td>${banh.soLuong}</td>
    </tr>
    <tr>
        <th>Giá tiền</th>
        <td>${banh.giaTien}</td>
    </tr>
</table>
<br/>
<a href="${pageContext.request.contextPath}/banh/get-all">Quay lại</a>
</body>
</html>

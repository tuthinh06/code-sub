<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Danh sách máy tính</title>
</head>
<body>
<h2>Thêm máy tính</h2>
<form action="maytinh/add" method="post">
    <table>
        <tr>
            <td>Tên:</td>
            <td><input type="text" name="ten" required></td>
        </tr>
        <tr>
            <td>Giá:</td>
            <td><input type="number" name="gia" step="0.01" required></td>
        </tr>
        <tr>
            <td>Bộ nhớ:</td>
            <td><input type="text" name="boNho" required></td>
        </tr>
        <tr>
            <td>Màu sắc:</td>
            <td>
                <input type="radio" name="mauSac" value="Đen" checked> Đen
                <input type="radio" name="mauSac" value="Bạc"> Bạc
            </td>
        </tr>
        <tr>
            <td>Hãng:</td>
            <td>
                <select name="hang">
                    <option value="Dell">Dell</option>
                    <option value="HP">HP</option>
                    <option value="Apple">Apple</option>
                    <option value="MSI">MSI</option>
                    <option value="Lenovo">Lenovo</option>
                    <option value="Acer">Acer</option>
                </select>
            </td>
        </tr>
        <tr>
            <td>Miêu tả:</td>
            <td><input type="text" name="mieuTa"></td>
        </tr>
        <tr>
            <td colspan="2">
                <button type="submit">Thêm</button>
            </td>
        </tr>
    </table>

</form>

<hr>

<h2>Danh sách máy tính</h2>
<table border="1" cellpadding="5">
    <tr>
        <th>Mã</th>
        <th>Tên</th>
        <th>Giá</th>
        <th>Bộ nhớ</th>
        <th>Màu sắc</th>
        <th>Hãng</th>
        <th>Miêu tả</th>
    </tr>
    <c:forEach var="mt" items="${listMT}">
        <tr>
            <td>${mt.ma}</td>
            <td>${mt.ten}</td>
            <td>${mt.gia}</td>
            <td>${mt.boNho}</td>
            <td>${mt.mauSac}</td>
            <td>${mt.hang}</td>
            <td>${mt.mieuTa}</td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
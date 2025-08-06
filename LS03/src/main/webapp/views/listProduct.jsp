<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Danh sách sản phẩm</title>
</head>
<body>
<h2>Danh sách 10 sản phẩm</h2>

<p>
    <a href="${pageContext.request.contextPath}/add">
        <button>Thêm mới sản phẩm</button>
    </a>
</p>

<table border="1" cellpadding="8" cellspacing="0">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên sản phẩm</th>
        <th>Giá</th>
        <th>Mô tả</th>
        <th>Hình ảnh</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="p" items="${productList}">
        <tr>
            <td>${p.id}</td>
            <td>${p.productName}</td>
            <td>${p.price} VND</td>
            <td>${p.description}</td>
            <td>
                <img src="${pageContext.request.contextPath}/images/${p.image}" alt="Ảnh sản phẩm" width="100"/>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>

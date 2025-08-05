<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 8/5/2025
  Time: 8:22 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Categories</title>
</head>
<body>
<h2>Danh sách danh mục sản phẩm</h2>
<%--Lấy dữ liệu listCategories trong request ra và hiển thị--%>
<table border="1">
    <thead>
    <tr>
        <th>STT</th>
        <th>Mã danh mục</th>
        <th>Tên danh mục</th>
        <th>Mô tả</th>
        <th>Trạng thái</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listCategories}" var="catalog" varStatus="loop">
        <tr>
            <td>${loop.index+1}</td>
            <td>${catalog.catalogId}</td>
            <td>${catalog.catalogName}</td>
            <td>${catalog.description}</td>
            <td>${catalog.status}</td>
            <td>
                <a href="/CategoryServlet?catalogId=${catalog.catalogId}&action=initUpdate">Cập nhật</a>
                <a href="/CategoryServlet?catalogId=${catalog.catalogId}&action=Delete">Xóa</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<a href="/views/newCatalog.jsp">Thêm mới danh mục</a>
</body>
</html>

<%--
  Created by IntelliJ IDEA.
  User: Tân
  Date: 9/26/2025
  Time: 5:29 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Danh Sách Điện Thoại</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="text-center mb-4">Danh Sách Điện Thoại Theo Nhà Cung Cấp</h2>

    <form action="${pageContext.request.contextPath}/danhSachDienThoai" method="get">
        <div class="input-group mb-3">
            <input type="text" class="form-control me-3" id="search" name="search" placeholder="Nhập mã, tên nhà cung cấp, địa chỉ hoặc số điện thoại">
            <button class="btn btn-primary" type="submit">Tìm kiếm</button>
        </div>
    </form>

    <c:forEach var="entry" items="${dienThoaiMap}">
        <h3>${entry.key.tenNCC}</h3>
        <table class="table table-bordered mb-5">
            <thead>
            <tr>
                <th>Mã Điện Thoại</th>
                <th>Tên Điện Thoại</th>
                <th>Năm Sản Xuất</th>
                <th>Cấu Hình</th>
                <th>Hình Ảnh</th>
            </tr>
            </thead>
            <tbody>
            <c:if test="${empty entry.value}">
                <tr>
                    <td colspan="6" class="text-center">Không có điện thoại nào từ nhà cung cấp này.</td>
                </tr>
            </c:if>
            <c:forEach var="dienThoai" items="${entry.value}">
                <tr>
                    <td>${dienThoai.maDT}</td>
                    <td>${dienThoai.tenDT}</td>
                    <td>${dienThoai.namSX}</td>
                    <td>${dienThoai.cauHinh}</td>
                    <td><img src="${pageContext.request.contextPath}/${dienThoai.hinhAnh}" alt="Hình ảnh điện thoại" width="100"></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:forEach>
    <a href="${pageContext.request.contextPath}/views/Home.jsp" class="btn btn-primary mt-3">Quay về trang chính</a>
</div>
</body>
</html>


<%--
  Created by IntelliJ IDEA.
  User: Tân
  Date: 9/26/2025
  Time: 5:28 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Điện Thoại</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function confirmDelete() {
            return confirm("Bạn có chắc chắn muốn xóa điện thoại này không?");
        }
    </script>
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="text-center">Danh Sách Điện Thoại</h2>
    <table class="table table-bordered">
        <thead>
        <tr>
            <th>Mã Điện Thoại</th>
            <th>Tên Điện Thoại</th>
            <th>Năm Sản Xuất</th>
            <th>Cấu Hình</th>
            <th>Hình Ảnh</th>
            <th>Nhà Cung Cấp</th>
            <th>Thao Tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="dienThoai" items="${dienThoaiList}">
            <tr>
                <td>${dienThoai.maDT}</td>
                <td>${dienThoai.tenDT}</td>
                <td>${dienThoai.namSX}</td>
                <td>${dienThoai.cauHinh}</td>
                <td><img src="${pageContext.request.contextPath}/${dienThoai.hinhAnh}" alt="Hình ảnh điện thoại" width="100"></td>
                <td>${dienThoai.nhaCungCap.tenNCC}</td>
                <td>
                    <form action="quanLyDienThoai" method="post" style="display:inline;" onsubmit="return confirmDelete();">
                        <input type="hidden" name="maDT" value="${dienThoai.maDT}" />
                        <button type="submit" class="btn btn-danger">Hủy</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/views/Home.jsp" class="btn btn-primary mt-3">Quay về trang chính</a>
</div>
</body>
</html>

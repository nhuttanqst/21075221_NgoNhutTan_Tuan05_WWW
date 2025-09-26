<%--
  Created by IntelliJ IDEA.
  User: Tân
  Date: 9/26/2025
  Time: 5:28 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Thêm Điện Thoại</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        span {
            color: red;
        }
    </style>
    <script>
        function hideAsterisk(inputId) {
            const inputField = document.getElementById(inputId);
            const asterisk = document.getElementById(inputId + 'Asterisk');

            inputField.addEventListener('input', function() {
                if (inputField.value.trim() !== '') {
                    asterisk.style.display = 'none';
                } else {
                    asterisk.style.display = 'inline';
                }
            });
        }

        window.onload = function() {
            hideAsterisk('maDT');
            hideAsterisk('tenDT');
            hideAsterisk('namSX');
            hideAsterisk('cauHinh');
            hideAsterisk('hinhAnh');
            hideAsterisk('nhaCungCap');
        };
    </script>
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-primary text-white">
                    <h2 class="mb-0 text-center">Thêm Điện Thoại Mới</h2>
                </div>
                <div class="card-body">
                    <c:if test="${not empty errors}">
                        <div class="alert alert-danger" role="alert">
                                ${errors}
                        </div>
                    </c:if>
                    <form action="${pageContext.request.contextPath}/dienThoai" method="post" enctype="multipart/form-data">
                        <div class="mb-3">
                            <label for="maDT" class="form-label">Mã Điện Thoại</label> <span id="maDTAsterisk">*</span>
                            <input type="text" class="form-control" id="maDT" name="maDT">
                        </div>
                        <div class="mb-3">
                            <label for="tenDT" class="form-label">Tên Điện Thoại</label> <span id="tenDTAsterisk">*</span>
                            <input type="text" class="form-control" id="tenDT" name="tenDT">
                        </div>
                        <div class="mb-3">
                            <label for="namSX" class="form-label">Năm Sản Xuất</label> <span id="namSXAsterisk">*</span>
                            <input type="number" class="form-control" id="namSX" name="namSX">
                        </div>
                        <div class="mb-3">
                            <label for="cauHinh" class="form-label">Cấu Hình</label> <span id="cauHinhAsterisk">*</span>
                            <textarea class="form-control" id="cauHinh" name="cauHinh" rows="4"></textarea>
                        </div>
                        <div class="mb-3">
                            <label for="hinhAnh" class="form-label">Hình Ảnh</label> <span id="hinhAnhAsterisk">*</span>
                            <input type="file" class="form-control" id="hinhAnh" name="hinhAnh" accept=".png, .jpg, .jpeg">
                        </div>
                        <div class="mb-3">
                            <label for="nhaCungCap" class="form-label">Nhà Cung Cấp</label> <span id="nhaCungCapAsterisk">*</span>
                            <input type="text" class="form-control" id="nhaCungCap" name="nhaCungCap">
                        </div>
                        <button type="submit" class="btn btn-primary">Thêm</button>
                    </form>
                    <a href="${pageContext.request.contextPath}/views/Home.jsp" class="btn btn-secondary mt-3">Quay về trang chính</a>
                </div>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>


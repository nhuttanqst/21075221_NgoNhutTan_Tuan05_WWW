<%--
  Created by IntelliJ IDEA.
  User: Tân
  Date: 9/26/2025
  Time: 5:26 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
    <style>
        .container {
            width: 900px;
            margin: 0 auto;
            border: 1px solid #000;
        }
        .header {
            width: 100%;
            height: 100px;
            border-bottom: 1px solid #000;
        }
        img {
            width: 100%;
            height: 100px;
        }
        nav {
            width: 100%;
            height: 30px;
            text-align: center;
            border-bottom: 1px solid #000;
            line-height: 30px;
        }
        .center {
            width: 100%;
            height: 500px;
            border-bottom: 1px solid #000;
        }
        footer {
            width: 100%;
            height: 30px;
            text-align: center;
            line-height: 30px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <img alt="logo" src="${pageContext.request.contextPath}/resources/images/Logo.png">
    </div>

    <nav>
        <a href="${pageContext.request.contextPath}/danhSachDienThoai">Danh sách sản phẩm</a> |
        <a href="${pageContext.request.contextPath}/dienThoai">Thêm mới sản phẩm</a> |
        <a href="${pageContext.request.contextPath}/quanLyDienThoai">Chức năng quản lý</a>
    </nav>

    <div class="center"></div>

    <footer>
        <span>Ngo Nhut Tan - 21075221 - DHKTPM17TT</span>
    </footer>
</div>
</body>
</html>

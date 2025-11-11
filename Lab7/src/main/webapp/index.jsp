<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Management System</title>
<style>
    body { font-family: Arial, sans-serif; margin: 50px; text-align: center; }
    h1 { margin-bottom: 40px; }
    .menu { display: flex; justify-content: center; gap: 50px; }
    .menu a {
        display: block;
        padding: 20px 40px;
        text-decoration: none;
        color: white;
        background-color: #4CAF50;
        border-radius: 8px;
        font-size: 20px;
        transition: background 0.3s;
    }
    .menu a:hover { background-color: #45a049; }
</style>
</head>
<body>
    <h1>Management System</h1>
    <div class="menu">
        <a href="${pageContext.request.contextPath}/department/index">Department</a>
        <a href="${pageContext.request.contextPath}/employee/index">Employee</a>
    </div>
</body>
</html>

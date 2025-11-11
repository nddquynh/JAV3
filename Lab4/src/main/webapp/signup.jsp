<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
<head>
    <title>Sign Up</title>
    <meta charset="UTF-8">
</head>
<body>
    <h2>Đăng ký tài khoản</h2>

    <c:if test="${not empty message}">
        <p style="color: green">${message}</p>
    </c:if>
    <c:if test="${not empty errors}">
        <p style="color: red">${errors}</p>
    </c:if>

    <form action="signup" method="post">
        Tài khoản: <input name="account" value="${user.account}"><br><br>
        Mật khẩu: <input type="password" name="password"><br><br>

        Giới tính:
        <label><input type="radio" name="gender" value="true" ${user.gender ? "checked" : ""}> Nam</label>
        <label><input type="radio" name="gender" value="false" ${!user.gender ? "checked" : ""}> Nữ</label>
        <br><br>

        Tình trạng hôn nhân:
        <label><input type="checkbox" name="married" ${user.married ? "checked" : ""}> Đã kết hôn</label>
        <br><br>

        Quốc gia:
        <select name="country">
            <option value="VN" ${user.country == "VN" ? "selected" : ""}>Việt Nam</option>
            <option value="US" ${user.country == "US" ? "selected" : ""}>Mỹ</option>
            <option value="JP" ${user.country == "JP" ? "selected" : ""}>Nhật</option>
        </select>
        <br><br>

        Sở thích:
        <label>
        <input type="checkbox" name="hobbies" value="Đọc sách"
               <c:if test="${fn:contains(fn:join(user.hobbies, ','), 'Đọc sách')}">checked</c:if>> Đọc sách
    	</label>
    	<label>
        <input type="checkbox" name="hobbies" value="Du lịch"
               <c:if test="${fn:contains(fn:join(user.hobbies, ','), 'Du lịch')}">checked</c:if>> Du lịch
    	</label>
    	<label>
        <input type="checkbox" name="hobbies" value="Âm nhạc"
               <c:if test="${fn:contains(fn:join(user.hobbies, ','), 'Âm nhạc')}">checked</c:if>> Âm nhạc
    	</label>
    	<label>
        <input type="checkbox" name="hobbies" value="Khác"
               <c:if test="${fn:contains(fn:join(user.hobbies, ','), 'Khác')}">checked</c:if>> Khác
    	</label>	
        <br><br>

        Ghi chú: <br>
        <textarea name="note" rows="3" cols="30">${user.note}</textarea>
        <br><br>

        <button type="submit">Đăng ký</button>
    </form>
</body>
</html>
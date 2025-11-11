<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="menu.jsp"></jsp:include>
<h1>ĐÂY LÀ BÀI 3</h1>
	<form method="post">
		<button formaction="/Lab_1/nv/insert">Thêm</button>
		<button formaction="/Lab_1/nv/delete">Xóa</button>
		<button formaction="/Lab_1/nv/update">Sửa</button>
	</form>
</body>
</html>
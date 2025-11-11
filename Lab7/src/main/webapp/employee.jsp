<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt"%> 
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Management</title>
<style>
	body { font-family: Arial; margin: 20px; }
	form { margin-bottom: 20px; }
	input, select, textarea { width: 100%; padding: 6px; margin: 5px 0; }
	button { margin-right: 10px; }
	table { width: 100%; border-collapse: collapse; }
	th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
	th { background-color: #f2f2f2; }
</style>
</head>
<body>
	<c:url var="path" value="/employee" /> 
	
	<!-- ================= FORM ================= -->
	<h2>Employee Form</h2>
	<form action="${pageContext.request.contextPath}/employee/create"
      method="post"
      enctype="multipart/form-data">

	    <label>Employee ID:</label>
	    <input name="id" value="${item.id}"><br>
	
	    <label>Password:</label>
	    <input name="password" type="password" value="${item.password}"><br>
	
	    <label>Full Name:</label>
	    <input name="fullname" value="${item.fullname}"><br>
	
	    <label>Photo:</label>
	    <input type="file" name="photo_file"><br>
	    <c:if test="${not empty item.photo}">
	        <img src="${pageContext.request.contextPath}/uploads/${item.photo}" width="100" height="100">
	    </c:if>
	
	    <label>Gender:</label>
	    <input type="radio" name="gender" value="true" ${item.gender ? 'checked' : ''}> Male
	    <input type="radio" name="gender" value="false" ${!item.gender ? 'checked' : ''}> Female<br>
	
	    <label>Birthday:</label>
	    <input name="birthday" type="date" 
	           value="<fmt:formatDate value='${item.birthday}' pattern='yyyy-MM-dd'/>"><br>
	
	    <label>Salary:</label>
	    <input name="salary" type="number" step="0.01" value="${item.salary}"><br>
	
	    <label>Department ID:</label>
	    <input name="departmentId" value="${item.departmentId}"><br>
	
	    <hr>
	    <!-- Các nút gửi form, chỉ cần set action cụ thể nếu cần -->
	    <button formaction="${pageContext.request.contextPath}/employee/create">Create</button>
	    <button formaction="${pageContext.request.contextPath}/employee/update">Update</button>
	    <button formaction="${pageContext.request.contextPath}/employee/delete">Delete</button>
	    <button formaction="${pageContext.request.contextPath}/employee/reset">Reset</button>
	</form>

	<hr>
	
	<!-- ================= TABLE ================= -->
	<h2>Employee List</h2>
	<table border="1">
		<thead>
			<tr>
				<th>No.</th>
				<th>ID</th>
				<th>Full Name</th>
				<th>Photo</th>
				<th>Gender</th>
				<th>Birthday</th>
				<th>Salary</th>
				<th>Department ID</th>
				<th></th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="e" items="${list}" varStatus="vs">
				<tr>
					<td>${vs.count}</td>
					<td>${e.id}</td>
					<td>${e.fullname}</td>
					<td>
					  <c:if test="${not empty e.photo}">
					    <img src="${pageContext.request.contextPath}/uploads/${e.photo}" width="60" height="60">
					  </c:if>
					</td>
					<td><c:out value="${e.gender ? 'Male' : 'Female'}"/></td>
					<td><fmt:formatDate value="${e.birthday}" pattern="dd/MM/yyyy"/></td>
					<td>${e.salary}</td>
					<td>${e.departmentId}</td>
					<td><a href="${path}/edit/${e.id}">Edit</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>

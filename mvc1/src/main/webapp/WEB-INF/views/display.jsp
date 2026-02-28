<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



	<h2>id:${id}</h2>
	<h2>name:${name}</h2>
	<h2>email: ${email}</h2>

	<form action="update" method="post">
		<input type="hidden" name="id" value="${id }"> 
		<input type="submit" value="updateData" />

	</form>
	
		<form action="delete" method="post">
		<input type="hidden" name="id" value="${id }"> 
		<input type="submit" value="DeleteData" />

	</form>
	


</body>
</html>
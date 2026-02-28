<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Employees</title>
</head>
<body>

<h2>All Employees</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Action</th>
    </tr>

    <c:forEach var="e" items="${list}">
        <tr>
            <td>${e.id}</td>
            <td>${e.name}</td>
            <td>${e.email}</td>
            <td>
                <form action="update" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${e.id}">
                    <input type="submit" value="Update">
                </form>

                <form action="delete" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${e.id}">
                    <input type="submit" value="Delete">
                </form>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
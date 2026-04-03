<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contacts</title>
    <jsp:include page="menu.jsp"></jsp:include>
</head>
<body>
    <h3>Contacts</h3>
    <table border="1">
        <tr>
            <th>Id</th>
            <th>Name</th>
            <th>Email</th>
        </tr>
        <c:forEach items="${contacts}" var="c">
            <tr>
                <td>${c.id}</td>
                <td>${c.name}</td>
                <td>${c.email}</td>
            </tr>
        </c:forEach>
        <form action="contacts/add" method="post">
            <tr>
                <td><input type="text" name="id" placeholder="Id"></td>
                <td><input type="text" name="name" placeholder="Name"></td>
                <td><input type="email" name="email" placeholder="Email"></td>
            </tr>
            <tr>
                <th colspan="3"><button type="submit">Add</button></th>
            </tr>
        </form>
    </table>
</body>
</html>

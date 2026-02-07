<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<style>
.main{
text-align:center;
border: 2px solid;
border-radius:10px; 

padding: 50px;
margin: 100px;
background-color: #AFEEEE;
}
</style>
</head>
<body>
<div class="main">
<form action="success">
<table border="2" class= "table table-hover">
 <thead>
   <tr class="table-info">
   <th>RollNo</th>
   <th>Name</th>
   <th>Username</th>
   <th>Password</th>
   <th colspan="2">Action</th>
   </tr>
  </thead>
  <tbody>
<c:forEach items="${stulist}" var="s">
  <tr>
  <td class="table-info">${s.rollno}</td>
  <td>${s.name}</td>
  <td>${s.username}</td>
  <td>${s.password}</td>
  <td> <a href="delete?rollno=${s.rollno}">Delete</a> </td>
  <td> <a href="edit?rollno=${s.rollno}">Edit</a> </td>
  </tr>
</c:forEach>
</tbody>
</table>
</form>
</div>
</body>
</html>
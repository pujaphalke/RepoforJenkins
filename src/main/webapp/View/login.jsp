<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<style type="text/css">
.main{
text-align:center;
border: 2px solid;
border-radius:10px; 
width: 500px;
height:500px;
padding: 50px;
margin: 100px;
background-color: #E0ffff;
}
label {
	width:100px;
	display: inline-block;
	font-weight: bold;
}
</style>
</head>
<body>
<div class="main">
<h1>Login here !!!</h1>
<form action="login">
<label>Username : </label>
 <input type="text" name="username" size="30"> <br><br>
 <label>Password :</label>
 <input type="text" name="password" size="30"> <br><br>
<input class="btn btn-primary" type="submit" value="Login">
<a href="register">Register here...</a>

</form>
</div>
</body>
</html>

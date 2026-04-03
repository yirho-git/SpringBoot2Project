<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h3>GET 방식의 register 요청</h3>
	<form action="/chapt03/http/register">
		<input type="submit" value="register(GET)"> 
	</form>
	<h3>POST 방식의 register 요청</h3>
	<form action="/chapt03/http/register" method="post">
		<input type="submit" value="register(POST)"> 
	</form>
	<h3>GET 방식의 modify 요청</h3>
	<form action="/chapt03/http/modify">
		<input type="submit" value="moidfy(GET)"> 
	</form>
	<h3>POST 방식의 modify 요청</h3>
	<form action="/chapt03/http/modify">
		<input type="submit" value="moidfy(POST)"> 
	</form>
	<h3>POST 방식의 remove 요청</h3>
	<form action="/chapt03/http/remove">
		<input type="submit" value="remove(POST)"> 
	</form>
	<h3>GET 방식의 list 요청</h3>
	<form action="/chapt03/http/list">
		<input type="submit" value="list(GET)"> 
	</form>
	
</body>
</html>
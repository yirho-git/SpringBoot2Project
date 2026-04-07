<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Hello World!</h1>
	<p>The time on the server is ${serverTime}</p>

	<!-- 로그인 하지 않은 겨우 -->
	<sec:authorize access="isAnonymous()">
		<a href="/login">로그인</a>
	</sec:authorize>

	<!-- 인증된 사용자인 경우 -->
	<sec:authorize access="isAuthenticated()">
		<a href="/login">로그아웃</a>
	</sec:authorize>

	<h3>MAIN MENU</h3>
	<a href="/security/board/list">Board List</a> /
	<a href="/security/notice/list">Notice List</a>

</body>
</html>
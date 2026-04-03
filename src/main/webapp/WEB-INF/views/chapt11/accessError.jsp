<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Access Denied</h1>
	<hr/>
	<h5>SPRING SECURITY MSG : ${SPRING_SECURITY_403_EXCEPTION.message }</h5>
	<h5>SERVER MSG : ${msg }</h5>
</body>
</html>
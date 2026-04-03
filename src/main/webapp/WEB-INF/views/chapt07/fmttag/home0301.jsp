<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<style>
</style>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>FMTTAG</h1>
	<hr/>
	<p>type 속성을 date로 지정하여 날짜 포매팅을 한다.</p>
	<p>now : ${now }</p>
	<p>date default : <fmt:formatDate value="${now }" type="date" dateStyle="default"/></p>
	<p>date short: <fmt:formatDate value="${now }" type="date" dateStyle="short"/></p>
	<p>date medium: <fmt:formatDate value="${now }" type="date" dateStyle="medium"/></p>
	<p>date long : <fmt:formatDate value="${now }" type="date" dateStyle="long"/></p>
	<p>date full : <fmt:formatDate value="${now }" type="date" dateStyle="full"/></p>
	<br/>
		
	<p>type 속성을 time로 지정하여 날짜 포매팅을 한다.</p>
	<p>now : ${now }</p>
	<p>time default : <fmt:formatDate value="${now }" type="both" timeStyle="default"/></p>
	<p>time short: <fmt:formatDate value="${now }" type="both" timeStyle="short"/></p>
	<p>time medium: <fmt:formatDate value="${now }" type="both" timeStyle="medium"/></p>
	<p>time long : <fmt:formatDate value="${now }" type="both" timeStyle="long"/></p>
	<p>time full : <fmt:formatDate value="${now }" type="both" timeStyle="full"/></p>
	<br/>
	
	<p>type 속성을 both로 지정하여 날짜 포매팅을 한다.</p>
	<p>now : ${now }</p>
	<p>both default : <fmt:formatDate value="${now }" type="time" dateStyle="default" timeStyle="default"/></p>
	<p>both short: <fmt:formatDate value="${now }" type="time" dateStyle="short" timeStyle="short"/></p>
	<p>both medium: <fmt:formatDate value="${now }" type="time" dateStyle="medium" timeStyle="medium"/></p>
	<p>both long : <fmt:formatDate value="${now }" type="time" dateStyle="long" timeStyle="long"/></p>
	<p>both full : <fmt:formatDate value="${now }" type="time" dateStyle="full" timeStyle="full"/></p>
	<p>type 속성을 both로 지정하여 날짜 포매팅을 한다.</p>
	<br/>
	<!--
		y : 년
		M : 월
		d : 일
		H : 시간
		m : 분
		s : 초
		z : 나라 표기 시
		a : 오전/오후 
	 -->
	<p>pattern속성을 지정하여 날짜를 포맷팅한다.</p>
	<p>now : ${now }</p>
	<p>pattern : <fmt:formatDate value="${now }" pattern="yyyy-MM-dd HH:mm:ss"/></p>
	<p>pattern : <fmt:formatDate value="${now }" pattern="a h:mm"/></p>
	<p>pattern : <fmt:formatDate value="${now }" pattern="z a h:mm"/></p>
	<br/>
</body>
</html>
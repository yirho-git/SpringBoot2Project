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
	<h2>List</h2>
	<a href="/my/board/register">등록</a>		
	<table border="1">
		<c:choose>
			<c:when test="${empty boardList}">
				게시글이 없습니다.
			</c:when>		
			<c:otherwise>
					<tr>
						<th>제목</th>
						<th>작성자</th>
						<th>내용</th>
					</tr>
				<c:forEach var="b" items="${boardList}">
					<tr>
						<td>${b.title }</td>
						<td>${b.writer }</td>
						<td>${b.content }</td>
					</tr>
				</c:forEach>
			</c:otherwise>
		</c:choose>
	</table>
</body>
</html>
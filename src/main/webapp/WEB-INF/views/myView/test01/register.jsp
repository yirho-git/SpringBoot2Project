<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
</head>
<body>	
	<h2>Register</h2>
	<form action="/my/board/register" method="post">	
		<table border="1">
			<tr>
				<th>제목</th>
				<td>
					<input type="text" name="title" value="" />
				</td>
			</tr>
			<tr>
				<th>작성자</th>
				<td>
					<input type="text" name="writer" value="" />
				</td>
			</tr>
			<tr>
				<th>내용</th>
				<td>
					<textarea rows="10" cols="25" name="content"></textarea>
				</td>
			</tr>
		</table>
			<button type="submit" id="regBtn">등록</button>
			<button type="button" id="listBtn">목록</button>
	</form>
</body>
<script type="text/javascript">
$(function(){
	
	const listBtn = $("#listBtn"); 
	
	listBtn.on("click", function(){
		location.href = "/my/board/list";
	});
});
</script>
</html>
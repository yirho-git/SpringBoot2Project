<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
</head>
<body>	
	<h2>Read</h2>
		<table border="1">
			<tr>
				<td>제목</td>
				<td>${board.title }</td>
			</tr>
			<tr>
				<td>작성자</td>
				<td>${board.writer }</td>
			</tr>
			<tr>
				<td>내용</td>
				<td>${board.content }</td>
			</tr>
			<tr>
				<td>작성일</td>
				<td>${board.regDate }</td>
			</tr>
		</table>
		<div>
			<input type="button" id="modifyBtn" value="수정" />
			<input type="button" id="deleteBtn" value="삭제" />
			<input type="button" id="listBtn" value="목록" />
		</div>
		<form action="/crud/board/delete" method="post" id="delForm">
			<input type="hidden" name="boardNo" value="${board.boardNo }">
		</form>
</body>
<script type="text/javascript">
$(function(){
	let modifyBtn = $("#modifyBtn");
	let deleteBtn = $("#deleteBtn");
	let listBtn = $("#listBtn");
	let delForm = $("#delForm");
	
	// 수정 버튼 이벤트
	modifyBtn.on("click",function(){
		// 수정 화면으로 이동(필요한 파라미터 : boardNo)	
		delForm.attr("action", "/crud/board/modify");
		delForm.attr("method", "get");
		delForm.submit();
	});
	
	// 삭제 버튼 이벤트
	deleteBtn.on("click",function(){
		// 삭제 기능을 요청(필요한 파라미터 : boardNo)
		if(confirm("정말로 삭제하시겠습니까?")){
			delForm.submit();
		}
	});
	
	// 목록 버튼 이벤트
	listBtn.on("click",function(){
		location.href = "/crud/board/list"
	});
	
});
</script>
</html>
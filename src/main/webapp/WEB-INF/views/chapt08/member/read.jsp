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
				<td>userId</td>
				<td>${member.userId }</td>
			</tr>
			<tr>
				<td>userName</td>
				<td>${member.userName }</td>
			</tr>
			<tr>
				<td>auth - 1</td>
				<td>${member.authList[0].auth}</td>
			</tr>
			<tr>
				<td>auth - 2</td>
				<td>${member.authList[1].auth}</td>
			</tr>
			<tr>
				<td>auth - 3</td>
				<td>${member.authList[2].auth}</td>
			</tr>
		</table>
		<div>
			<input type="button" id="modifyBtn" value="수정" />
			<input type="button" id="deleteBtn" value="삭제" />
			<input type="button" id="listBtn" value="목록" />
		</div>
		<form action="/crud/member/delete" method="post" id="delForm">
			<input type="hidden" name="userNo" value="${member.userNo }">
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
		// 수정 화면으로 이동(필요한 파라미터 : userNo)	
		delForm.attr("action", "/crud/member/modify");
		delForm.attr("method", "get");
		delForm.submit();
	});
	
	// 삭제 버튼 이벤트
	deleteBtn.on("click",function(){
		// 삭제 기능을 요청(필요한 파라미터 : userNo)
		if(confirm("정말로 삭제하시겠습니까?")){
			delForm.submit();
		}
	});
	
	// 목록 버튼 이벤트
	listBtn.on("click",function(){
		location.href = "/crud/member/list"
	});
	
});
</script>
</html>
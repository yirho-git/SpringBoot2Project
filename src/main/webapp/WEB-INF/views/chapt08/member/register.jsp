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
	<form action="/crud/member/register" method="post" id="member">
		<table border="1">
			<tr>
				<td>userId</td>
				<td>
					<input type="text" id="userId" name="userId" value=""/>
				</td>
			</tr>
			<tr>
				<td>userPw</td>
				<td>
					<input type="text" id="userPw" name="userPw" value=""/>
				</td>
			</tr>
			<tr>
				<td>userName</td>
				<td>
					<input type="text" id="userName" name="userName" value=""/>
				</td>
			</tr>
		</table>
		<div>
			<input type="button" id="registerBtn" value="Register" />
			<input type="button" id="listBtn" value="List" />
		</div>
	</form>
</body>
<script type="text/javascript">
$(function(){
	let registerBtn = $("#registerBtn");
	let listBtn = $("#listBtn");
	let board = $("#member");
	
	registerBtn.on("click", function(){
		console.log("registserBtn click...!");
		
		let userId = $("#userId").val();		
		let userPw = $("#userPw").val();
		let userName = $("#userName").val();
		
		if(userId == null || userId == ""){
			alert("아이디를 입력해주세요!");
			return false;
		}
		if(userPw == null || userPw == ""){
			alert("비밀번호를 입력해주세요!");
			return false;
		}
		if(userName == null || userName == ""){
			alert("이름을 입력해주세요!");
			return false;
		}
			
		member.submit();
	});
	
	// 목록 버튼 이벤트
	listBtn.on("click", function(){
		console.log("listBtn click...!");
		location.href = "/crud/member/list";
	});
});

</script>
</html>
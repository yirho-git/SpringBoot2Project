<%@page import="kr.or.ddit.vo.test.TestMemberVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<style>
.card{
	
}
</style>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.0/jquery.min.js"></script>
<body>
	<%
		TestMemberVO m = (TestMemberVO)request.getAttribute("memberVO");
		
// 		out.println(m.getProfImg().getOriginalFilename());
		
		pageContext.setAttribute("m", m);
	%>
		<div class="container">
		<!-- model.addAttribute("memberVO", memberVO); -->
		<!--  
		<p>${memberVO } </p>
		<hr />
		<p>${memberVO.profImg}</p>
		<hr />
		<p> <img src="/upload/${memberVO.profImg.originalFilename}" /></p>
		<p>${memberVO.profImg.size}</p>
		<p>${memberVO.profImg.contentType}</p>
		-->
		<div class="row mt-3">
			<div class="col-md-8">
				<div class="card">
					<div class="card-header" style="text-align: center;">
						<h3>결과 페이지</h3>
					</div>
					<div class="card-body">
						<form action="/chapt05/test02/insert" method="post" enctype="multipart/form-data">
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">프로필</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" name="profImg" value="${m.profImg.getOriginalFilename() }" disabled="disabled">
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">아이디</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="id" name="id" value="${m.id }" readonly>
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">비밀번호</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="pw" name="pw" value="${m.pw }" readonly>
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">이름</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="name" name="name" value="${m.name }" readonly>
								</div>
							</div>
							<div class="mb-3 row">
								<label for="gender" class="col-sm-2 col-form-label">성별</label>
								<div class="col-sm-10">
									<c:choose>
									<c:when test="${m.gender eq 'M' }">
										<div class="form-check form-check-inline">
											<input class="form-check-input" type="radio" name="gender" id="genderM" value="M" checked="checked" readonly="readonly">
											<label class="form-check-label" for="genderM">남자</label>
										</div>
									</c:when >
									<c:otherwise>
										<div class="form-check form-check-inline">
											<input class="form-check-input" type="radio" name="gender" id="genderG" value="F" readonly="readonly">
											<label class="form-check-label" for="genderG">여자</label>
										</div>
									</c:otherwise>
									</c:choose>
								</div>
							</div>
							<div class="mb-3 row">
								<label for="phone" class="col-sm-2 col-form-label">연락처</label>
								<div class="col-sm-3">
									<input type="text" class="form-control" id="phone1" name="tel1" maxlength="3" size="3" value="${m.tel1 }" readonly="readonly">
								</div>-
								<div class="col-sm-3">
									<input type="text" class="form-control" id="phone2" name="tel2" maxlength="4" size="4" value="${m.tel2 }" readonly="readonly">
								</div>-
								<div class="col-sm-3">
									<input type="text" class="form-control" id="phone3" name="tel3" maxlength="4" size="4" value="${m.tel3 }" readonly="readonly">
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">이메일</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="pw" name="email" value="${m.email }" readonly="readonly">
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">우편번호</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="pw" name="address.postCode" value="${m.address.postCode }" readonly="readonly">
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">기본주소</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="pw" name="address.location" value="${m.address.location }" readonly="readonly">
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">상세주소</label>
								<div class="col-sm-10">
									<input type="text" class="form-control" id="pw" name="address.detail" value="${m.address.detail }" readonly="readonly">
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">자기소개</label>
								<div class="col-sm-10">
									<textarea rows="10" cols="50" name="introduce" wrap="soft" readonly="readonly">${m.introduce }</textarea>
								</div>
							</div>
							<div class="mb-3 row">
								<label for="id" class="col-sm-2 col-form-label">첨부파일</label>
									<c:choose>
										<c:when test="${empty m.attachList }">
											<p>첨부된 파일이 없습니다.</p>
										</c:when>
										<c:otherwise>
											<c:forEach var="att" items="${m.attachList }">
												<div class="card">
													파일명: ${att.getOriginalFilename() } <br/>
													크기:	${att.getSize() }kb<br/>
												</div>
											</c:forEach>
										</c:otherwise>
									</c:choose>
							</div>
						</form>
					</div>
				</div>
			</div>
			<div class="col-md-4"></div>
		</div>
	</div>
	
</body>
</html>
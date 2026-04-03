<%@page import="java.awt.print.Printable"%>
<%@page import="kr.or.ddit.vo.Member"%>
<%@page import="org.springframework.ui.Model"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
		Member member = (Member)request.getAttribute("member");
// 		out.println("<p>"+ member.getUserId() +"</p>");
		
		String dateOfBirth = sdf.format(member.getDateOfBirth());
	
		String[] hobby = member.getHobby().split(",");
		
		for(int i = 0 ; i<hobby.length; i++){
			
			if("sports".equals(hobby[i])){
				hobby[i] = "운동";
			}else if("music".equals(hobby[i])){
				hobby[i] = "음악감상";
			}else if("movie".equals(hobby[i])){
				hobby[i] = "영화감상";
			}else if("book".equals(hobby[i])){
				hobby[i] = "독서";
			}else{
				hobby[i] = hobby[i];
			}
			
		}
		
		String[] validMonth = new String[2];
		validMonth[1]= sdf.format(member.getCardList().get(0).getValidMonth());
		validMonth[0]= sdf.format(member.getCardList().get(1).getValidMonth());
		pageContext.setAttribute("dateOfBirth", dateOfBirth);
		pageContext.setAttribute("validMonth", validMonth);
		pageContext.setAttribute("hobby", hobby);
	%>
	<!-- 
		[아래 결과처럼 출력해주세요.]
	  
		유저 ID : a001
		패스워드 : 1234
		이름 : 조현준
		E-Mail : wh-guswns123@hanmail.net
		생년월일 : 어떤 날짜 규격이든 날짜 데이터면 됨
		성별 : 남자 or 여자
		개발자 여부 : 개발자 or 비개발자
		외국인 여부 : 외국인 or 내국인
		국적 : 대한민국 or 캐나다 or 호주
		소유차량 : 수유차량 없음 or AUDI, BMW or AUDI, BMW, VOLVOL 
		취미 : 취미 없음 or 운동 영화시청 or 운동 영화시청 음악감상 
		우편번호 : 123456
		주소 : 대전광역시 종구 오류동 112
		카드1(번호) : 1451-1234-1234-1234
		카드1(유효년월) : 어떤 날짜 규격이든 날짜 데이터면 됨
		카드2(번호) : 1451-1234-1234-1234
		카드2(유효년월) : 어떤 날짜 규격이든 날짜 데이터면 됨
		소개 : 반갑습니다!
	 -->
	 유저 ID : ${member.userId}<br/>
	 패스워드 : ${member.password}<br/>
		이름 : ${member.userName}<br/>
	 E-Mail : ${member.email}<br/>
<%-- 	 생년월일 : ${member.getDateOfBirth()}<br/> --%>
	 생년월일 : ${dateOfBirth}<br/>
		성별 : ${member.gender}<br/>
		개발자 여부 : ${member.developer}<br/>
		외국인 여부 : 
		<c:choose>
			<c:when test="${member.foreigner}">
				외국인
			</c:when>
			<c:otherwise>
				내국인
			</c:otherwise>
		</c:choose><br/>
		국적 :
		<c:choose>
			<c:when test="${member.nationality eq 'korea' }">
			한국
			</c:when>
			<c:when test="${member.nationality eq 'germany' }">
			독일
			</c:when>
			<c:when test="${member.nationality eq 'canada' }">
			캐나다
			</c:when>
			<c:when test="${member.nationality eq 'usa' }">
			미국
			</c:when>
		 </c:choose><br/>
		<c:set var="c" value="${member.carList}"/>
		소유차량 : 
		<c:forEach var="car" items="${c}" varStatus="vs">
			<c:choose>
				<c:when test="${!vs.last }">
				${car},
				</c:when>
				<c:otherwise>
				${car }
				</c:otherwise>
			</c:choose>
		</c:forEach><br/>
		취미 :
		<c:forEach var="h" items="${hobby}" varStatus="vs"> 
			<c:choose>
				<c:when test="${!vs.last }">
					${h},
				</c:when>
				<c:otherwise>
					${h }
				</c:otherwise>
			</c:choose>
		</c:forEach><br/>
		우편번호 : ${member.address.postCode }<br/>
		주소 : ${member.address.location }<br/>
		
		카드1(번호) : ${member.cardList.get(0).no}<br/>
<%-- 		카드1(유효년월) : ${member.getCardList().get(0).getValidMonth()}<br/> --%>
		카드1(유효년월) : ${validMonth[0]}<br/>
		카드2(번호) : ${member.cardList.get(1).no}<br/>
<%-- 		카드2(유효년월) : ${member.getCardList().get(1).getValidMonth()}<br/> --%>
		카드2(유효년월) : ${validMonth[1]}<br/>
		소개 : ${member.introduction}

</body>
</html>
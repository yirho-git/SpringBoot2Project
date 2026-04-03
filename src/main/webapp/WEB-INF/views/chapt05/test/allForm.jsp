<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입 양식</title>
</head>
<body>
	<!-- 
		문제01) 회원가입 양식을 만들고 서버로 전송해주세요.

	항목			|		name						|		value
────────────────────────────────────────────────────────────────────────────────────────────
	아이디		|	userId							|
	비밀번호		|	password						|
	이름			|	userName						|
	이메일		|	email							|
	생년월일		|	dateOfBirth						|
	성별			|	gender							|	남자(male), 여자(female)
	개발자 여부		|	developer						|	개발자(Y), 비개발자(null)
	외국인 여부		|	foreigner						|	외국인(true), 내국인(false)
	국적			|	nationality						|	대한민국(korea), 독일(germany), 캐나다(canada), 미국(usa)
	소유차량		|	cars, carArray, carList	[택1]	|	BMW,AUDI,VOLVO,JEEP
	취미			|	hobby, hobbyArray, hobbyList	|	운동(sports),독서(book),영화감상(movie),음악감상(music)
	우편번호		|	postCode						|		
	주소			|	location						|
	카드1-번호		|	no								|
	카드1-유효년월	|	validMonth						|	날짜 데이터 
	카드2-번호		|	no								|
	카드1-유효년월	|	validMonth						|	날짜 데이터
	소개			|	introduction					|
────────────────────────────────────────────────────────────────────────────────────────────
** 사용 변수 및 타입은 자유

문제02) 입력한 데이터를 '/chapt05/test/result' 로 전송해주세요. (result.jsp는 'chapt05/test/result.jsp')
		
	 -->
	 <h1>Register All Form</h1>
	 <div>
	 	<form action="/chapt05/test/result" method="post">
		아이디 : <input type="text" name="userId" /><br/>
		비밀번호 : <input type="password" name="password"><br/>
		이름 : <input type="text" name="name"><br/>
		이메일 : <input type="text" name="email"><br/>
		생년월일 : <input type="text" name="dateOfBirth"><br/>
		성별 : 남<input type="radio" name="gender" value="male" checked="checked">
			  여<input type="radio" name="gender" value="female"><br/>
		개발자 여부 :<input type="checkbox" name="developer" value="Y"><br/>
		외국인 여부 :<input type="checkbox" name="foreigner" value="true"><br/>
		국적 : <select name="nationality">
				<option value="korea">한국</option>							
				<option value="germany">독일</option>					
				<option value="canada">캐나다</option>
				<option value="usa">미국</option>							
			  </select><br/>
			
		소유차량 : BMW<input type="checkbox" name="carList" value="BMW">
		 		AUDI<input type="checkbox" name="carList" value="AUDI">
		 		VOLVO<input type="checkbox" name="carList" value="VOLVO">
		 		JEEP<input type="checkbox" name="carList" value="JEEP"><br/>
				
		취미 : 운동<input type="checkbox" name="hobby" value="sports">
			 독서<input type="checkbox" name="hobby" value="book">
			 영화감상<input type="checkbox" name="hobby" value="movie">
			 음악감상<input type="checkbox" name="hobby" value="music"><br/>
		우편번호 : <input type="text" name="address.postCode"><br/>
		주소 :	<input type="text" name="address.location"><br/>
		카드1-번호 : <input type="text" name="cardList[0].no"><br/>
		카드1-유효년월 : <input type="text" name="cardList[0].validMonth"><br/>
		카드2-번호 : <input type="text" name="cardList[1].no"><br/>
		카드2-유효년월 : <input type="text" name="cardList[1].validMonth"><br/>
		소개 : <textarea rows="6" cols="50" name="introduction"></textarea><br/>
		<input type="submit" value="전송">
	 	</form>
	 </div>

</body>
</html>
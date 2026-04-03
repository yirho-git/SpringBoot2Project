<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>10. 파일업로드 Ajax방식 요청 처리</h1>
	<hr/>
	
	<p>Ajax방식으로 전달한 파일 요소값을 스프링 MVC가 지원하느 MultipartFile 매개변수로 처리한다.</p>
	<p>
		Open File을 통해서 이미지 파일을 선택합니다.<br/>
		선택한 이미지 파일을 서버로 업로드 후, 업로드가 성공했을 때 'OK'라는 결과를 받아옵니다.
		업로드했던 파일 데이터를 이용해 이미지 썸네일 및 파일 정보를 출력합니다. 
	</p>
	
	<div>
		<input type="file" id="inputFile" /> <br/>
		<hr/>
		<div id="view"></div>
		<img id="preview" width="500px" />
	</div>
	
</body>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<script type="text/javascript">
$(function(){
	
	let inputFile = $("#inputFile");
	
	// Open File을 통해서 파일을 선택시
	inputFile.on("change", function(event){
		console.log("change event...!");
		
		let files = event.target.files;
		let file = files[0];
		
		// 이미지 파일을 선택했을 때
		if(isImageFile(file)){
			// 파일이 포함된 데이터라면 FormData() 객체를 생성하여 데이터 전송 준비를 합니다.
			let formData = new FormData();
			formData.append("file", file);
			
			// formData는 key/value 형식으로 데이터가 저장됩니다.
			// dataType : 응답(responses) 데이터를 내보낼 때 보내줄 데이터 타입
			// processData : 데이터 파라미터를 data라는 속성으로 넣는데, jQuery가 데이터를 문자열로 변환하려고
			//				하는걸 막기 위해 false로 설정 (기본값은 true)
			//				 비동기 방식이면서 일반 데이터를 보낼 때에는 해당 속성의 값이 기본적으로 JSON문자열
			//				 또는 URL 인코딩된 상태로 넘어가므로 상관없지만, 파일은 binary가 넘어가므로, 해당
			//				 설정을 false로 두어 변환을 방지합니다.
			// contentType : Content-Type을 설정 시, 사용하는데 해당 설정의 기본값은 'application/x-www
			//				-form-urnlencoded;charset=utf-8'입니다. 하여, 기본값으로 나가지 안혹 또는
			//	 			 직접 설정한 media tpye으로 나가지 않고 'multipart/form-data'형식 이면ㄴ서
			//				 boundary 이후 요청본문에 데이터를 기반으로 만들어질 HashKey가 포함된 경계 문자열로
			//				 나갈 수 있도록 설정을 false합니다.
			// request 요청에서 Content-Type을 확인해 보면 'multipart/form-data;boundary===WebKitForm...'
			// 와 같은 값으로 전송된 것을 확인할 수 있습니다
			
			
			$.ajax({
				url : "/chapt05/ajax/uploadFile",
				type : "post",
				contentType : false,
				processData : false,
				data : formData,
				dataType : "json", 
				success : function(result) {
					console.log(result);
					
					// javascript와 jQuery에서의 Scope 및 Closure 정책
					// 기본적으로 Event란 스크립트 내부의 클릭(Click), 변경(Change) 등과 같은 이벤트를 지칭합니다.
					// 해당 이벤트가 실행되면 메모리의 스택에 이벤트가 할당됩니다.
					// 우리가 현재 만든 Change이벤트도 마찬가지로 메모리 스택에 이벤트가 등록되어 있습니다.
					// 그리고 해당 이벤트 내, ajax 비동기 이벤트도 같이 올라가 있습니다.
					// 하지만, Change 이벤트가 끝나면 change에서 사용하고 있는 Event 객체는 사라집니다.
					// 그리고 Change 이벤트 내 비동기 이벤트만 남게 되는 셈이죠.
					// 여기서 다양한 상황잉 벌어질 수 있습니다. Change 이벤트 내 선언한 local variable파라미터를
					// 가용할 수 있느냐 또는 Event객체를 ajax 이벤트 내에서 재활용 할 수 있느냐가 포커스입니다.
					// 순수 네이티브 Dom 이벤트 객체를 기준 정책 사항으로 이벤트를 들여다보면 이미 끝난 Event 객체에
					// 데이터를 재활용하기란 불가능합니다. (요즘은 불가능하다?라는 표현도 브라우저마다 정책사항이며 캐시며
					// 하도 각자의 정책이 강한지라.. '누군되는데요? 누군안되는데요?'와 같은 클라이언트가 더 많아지고 있습니다.)
					// jQuery에서는 내부 이벤트에서 가용할 여러 값들을 랩핑하여 가지고 있으려고 하기 때문에 재활용하는데에
					// 큰 문제는 없습니다. 그렇다면 어떻게 사용하는게 바람직할까?
					// 그래서 이를 해결하기 위해 유능한 사람들이 권장하는 내용들이 있습니다.
					// 네이티브 Dom 환경이든 jQuery환경이든 관계없이, 비동기 콜백 함수(Ajax의 success, setTimeOut의
					// 콜백 등) 내에서 데이터를 안전하게 사용하려면 이벤트가 발생할 떄 데이터를 로컬
					// 변수에 미리 추출하여 저장하고, 이 변수를 클로져(Closure)를 통해 재활용하는 방식이 가장 권장하는
					// 방법이라고 공유합니다.
					// (그렇기 때문에 개발자는 문서, 책도 읽어보면서 여러 사례를 접하는 것도 물론 중요하지만, 여러분들이
					// 겪게 될 도메인 환경에서 터득하는 지혜와 같은 여러 상황들을 피부로 느끼면서 경험하는게 제일 베스트
					console.log("local variable hisotry");
					console.log("event : " + event.target.files);
					console.log("files : " + files);
					console.log("file : " + file);
					
					if(result.status == "OK"){
						let html = `
							<table border="1">
								<tr>
									<th>파일명</th>
									<td>\${result.data.fileName}</td>
								</tr>
								<tr>
									<th>파일크기</th>
									<td>\${result.data.fileSize}</td>
								</tr>
								<tr>
									<th>파일타입</th>
									<td>\${result.data.fileType}</td>
								</tr>
							</table>
						`;
						$("#view").html(html);
						
						let reader = new FileReader();
						reader.onload = function(e){
							$("#preview").attr("src", e.target.result);
						};
						// 이미지 파일의 binary data를 Base64 인코딩 설정으로  문자열을 만들어 추출
						reader.readAsDataURL(file);
					}
				},
				error : function (error, status, thrown){
					console.log(error);
					console.log(status);
					console.log(thrown);
				}
			});
		}else{
			alert("이미지 파일만 선택 가능합니다");
		}
	});
});

// Change 이벤트가 발생했을 때 선택된 파일이 이미지인지 검증
function isImageFile(file){
	// .pop() : 배열의 마지막 요소 꺼내기
	let ext = file.name.split(".").pop().toLowerCase();	// 파일명에서 확장자를 가져온다.
	// $.inArray : 배열 검색함수
	// 자바스크립트의 Array.prototype.indexOf()와 유사함
	// 확장자 중 이미지에 해당하는 확장자가 아닌 경우 포함되어 있는 문자가 없으니까 -1(false)가 리턴
	// 확장자 중 이미지 확장자가 포함되어 있다면 0보다 큰 수 일테니 true가 리턴
	return ($.inArray(ext, ["jpg","jpeg","png","gif"]) === -1) ? false : true;
}

</script>
</html>
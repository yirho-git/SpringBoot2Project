<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<body>
	<div>
		<input type="file" id="inputFile" /> <br />
		<hr />
		<div id="view"></div>
		<img id="preview" width="500px" />
	</div>
</body>
<script>
$(function(){
	
	let inputFile = $("#inputFile");
	
	inputFile.on("change", function(event){
		console.log("change event...!");
		let files = event.target.files;	// 파일 인풋은 멀티플이든 아니든 무조건 배열로 반환한다
		let file = files[0];			// 따라서 배열로 접근을 한다.
		
		if(isImageFile(file)){
			let formData = new FormData();
			formData.append("file", file);
			
			$.ajax({
				url : "/my/ajax/uploadFile",
				type : "post",
				contentType : false,	// jQuery가 기본적으로 header를 application/x-www-form-urlencoded로설정
										// 하지만 파일업로드는 multipart/form-data형식, 즉 false하는 이유는 jQuery가 디폴트설정하는걸 막고
										// 브라우저가 자동으로 타입을 설정하게 하기 위해서이다
				processData : false,	// processData가 true설정이면 data를 queryString으로 변환한다
										// (ex. data : {name:"hong", age:20} => name=hong&age=20 이런식으로 변환)
										// data : formData 에서 formData는 문자열 변환이 불가능(파일이 binary데이터이기때문)
										// 따라서 false로 설정해야 formData를 그대로 전송한다.									
				data : formData,
				dataType: "json",
				success : function(rslt){
					console.log(rslt);
					
					if(rslt.status == "OK"){
						let html=`
							<table border="1">
								<tr>
									<th>파일명</th>
									<td>\${rslt.data.fileName}</td>
								</tr>
								<tr>
									<th>파일크기</th>
									<td>\${rslt.data.fileSize}</td>
								</tr>
							</table>
						`;
						$("#view").html(html);	// view에는 파일정보를 출력
						let reader = new FileReader();	// FileReader() 는 브라우저 API객체 
						reader.onload = function(e){		// onload는 파일 읽기가 끝나면 실행된다. 함수지정을 해줘야하고 안하면 아무일도 안일어남
							$("#preview").attr("src", e.target.result);	// preview의 src에는 reader.onload의 결과를
						};
						reader.readAsDataURL(file);		// readAsDataURL() 파일을 base64문자열로 변환해준다, file객체를 얻어서 파일 읽기 시작
					}
				},
				error : function(err, status, thrown){
					console.log(err);
					console.log(status);
					console.log(thrown);
				}
			});
		}else{
			alert("이미지 파일만 선택 가능합니다.");
		}
	});
});

function isImageFile(file){
	let ext = file.name.split(".").pop().toLowerCase();
	
	return ($.inArray(ext, ["jpg", "jpeg", "png", "gif"]) === -1) ? false : true;
}

</script>
</html>
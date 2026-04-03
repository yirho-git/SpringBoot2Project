package kr.or.ddit.controller.chapt05;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.controller.chapt03.Chapter03Controller;
import kr.or.ddit.controller.chapt04.Chapter04Controller;
import kr.or.ddit.controller.chapt04.Chapter04RestController;
import kr.or.ddit.vo.Address;
import kr.or.ddit.vo.Card;
import kr.or.ddit.vo.FileMember;
import kr.or.ddit.vo.Member;
import kr.or.ddit.vo.MultiFileMember;

@Controller
@RequestMapping("/chapt05")
public class Chapter05Controller {

	private final Chapter04RestController chapter04RestController;

	private final Chapter04Controller chapter04Controller;

	private final Chapter03Controller chapter03Controller;

	/*
	 * [5장 : 컨트롤러 요청 처리] 클라이언트로부터 들어오 ㄴ요청을 컨트롤러 메소드의 매개변수 영역에서 다양한 데이터 타입으로 데이터를 바인딩
	 * 할 수 있습니다. 이와 같은 데이터 타입은 다양한 어노테이션을 통해서도 요청처리를 담당합니다.
	 * 
	 * 1. 컨트롤러 메서드 매개변수 - Model : 이동 대상에 전달할 데이터를 가지고 있는 인터페이스 - RedirectAttributes
	 * : 리다이렉트 대상에 전달할 데이터를 가지고 있는 인터페이스 - 자바빈즈 클래스 : 요청 파라미터를 가지고 있는 자바빈즈 클래스 -
	 * MultipartFile : 멀티파트 요청을 사용해 업로드 된 파일 정보를 가지고 있는 인터페이스 - BindingResult : 도메인
	 * 클래스의 입력값 검증 결과를 가지고있는 인터페이스 - Locale : 클라이언트 Locale - Principal : 클라이언트 인증을
	 * 위한 사용자 정보를 가지고 있는 인터페이스
	 */

	private static final Logger log = LoggerFactory.getLogger(Chapter04Controller.class);

	Chapter05Controller(Chapter03Controller chapter03Controller, Chapter04Controller chapter04Controller,
			Chapter04RestController chapter04RestController) {
		this.chapter03Controller = chapter03Controller;
		this.chapter04Controller = chapter04Controller;
		this.chapter04RestController = chapter04RestController;
	}

	// 요청 처리 페이지
	@GetMapping("/registerForm")
	public String registerForm() {
		log.info("registerForm() 실행...!");
		return "chapt05/registerForm";
	}

	// 1) URL 경로 상의 쿼리 파라미터 정보로부터 요청 데이터를 취득할 수 있다.
	@GetMapping("/register")
	public String registerByParameter(String userId, String password) {
		log.info("registerByParameter() 실행...!");
		log.info("Chapter05Controller.registerByParameter->userId : " + userId);
		log.info("Chapter05Controller.registerByParameter->password : " + password);
		return "chapt05/success";
	}

//	
	// 2) HTML Form 필드명과 컨트롤러 매개변수명이 일치하면 요청데이터를 취득할 수 있다.
	@PostMapping("/register01")
	public String register01(String password, String userId, int coin) {
		log.info("register01() 실행...!");
		log.info("Chapter05Controller.registerByParameter->userId : " + userId);
		log.info("Chapter05Controller.registerByParameter->password : " + password);
		log.info("Chapter05Controller.registerByParameter->coin : " + coin);
		return "chapt05/success";
	}

	/*
	 * 2. 요청 데이터 처리 어노테이션 - @PathVariable : URL에서 경로 변수 값을 가져오기 위한 어노테이션
	 * - @RequestParam : 요철 파라미터 값을 가져오기 위한 어노테이션 - @RequestHeader : 요청 헤더 값을 가져오기
	 * 위한 어노테이션 - @RequestBody : 요청 본문 내용을 가져오기 위한 어노테이션 - @CookieValue : 쿠키 값을 가져오기
	 * 위한 어노테이션
	 */

	// 1) URL 경로 상의 경로 변수가 여러개일때 @PathVariable 어노테이션을 사용하여 특정한 경로 변수명을 지정해준다
	@GetMapping("/register/{userId}/{coin}")
	public String registerByPath(@PathVariable String userId, @PathVariable int coin) {
		log.info("registerByPath() 실행...!");
		log.info("Chapter05Controller.registerByPath->userId: " + userId);
		log.info("Chapter05Controller.registerByPath->coin: " + coin);
		return "chapt05/success";
	}

	// 2) @RequestParma 어노테이션을 사용하여 특정한 HTML Form의 필드명을 지정하여 요청을 처리한다
	@PostMapping("/register0201")
	public String register0201(@RequestParam(name = "userId") String username,
			@RequestParam(name = "pw", defaultValue = "9999") String password, int coin) {
		log.info("register0201() 실행...!");
		log.info("Chapter05Controller.register0201->userId : " + username);
		log.info("Chapter05Controller.register0201->password : " + password);
		log.info("Chapter05Controller.register0201->coin : " + coin);
		return "chapt05/success";
	}

	@GetMapping("/register0202")
	public String register0202(@RequestHeader("Accept") String accept, @RequestHeader("User-Agent") String userAgent,
			@RequestHeader HttpHeaders headers, @CookieValue("JSESSIONID") String sessionId) {

		log.info("register0202() 실행...!");
		log.info("## 낱개의 헤더 정보 출력하기 --------");
		log.info("accept : " + accept);
		log.info("userAgent : " + userAgent);

		log.info("## 반복문을 통해 헤더 정보 모두 출력하기");
		Set<String> sets = headers.headerNames();
		Iterator<String> ite = sets.iterator();
		while (ite.hasNext()) {

			String key = ite.next();
			log.info(key + " : " + headers.get(key));

		}

		log.info("session" + sessionId);

		return "chapt05/success";
	}

	/*
	 * 3. 요청 처리 자바빈즈
	 */
	// 1) 폼 텍스트 필드 요소값을 자바빈즈 매개변수로 기본 데이터 타입인 정수 타입 매개변수로 처리한다.
	@PostMapping("/beans/register01")
	public String registerJavaBeans01(Member member, int coin) {
		log.info("registerJavaBeans01() 실행...!");
		// 동기방식의 요청으로 들어온 데이터를 Member와 같은 객체로 받는 경우 , 별다른 어노테이션 없이도 클라이언트로
		// 부터 넘긴 name의 key가 매개변수로 설정된 Member 클래스의 필드와 같다면 데이터가 바인딩 된다.
		// 그리고 전달받은 데이터 중, member 클래스 안에도 coin이라는 필드가 존재하고,파라미터 변수도 coin으로
		// 같기 때문에 이름이 같은 key가 존재한다면 모두 데이터 바인딩이 진행된다.
		log.info("member.userId : " + member.getUserId());
		log.info("member.password : " + member.getPassword());
		log.info("member.coin : " + member.getCoin());
		log.info("coin : " + coin);
		return "chapt05/success";

	}

	/*
	 * 4. Date 타입 처리
	 * 
	 * - 스프링 MVC는 Date타입의 데이터를 처리하는 여러 방법을 제공한다.
	 */
	// 1) 쿼리 파라미터(dateOfBirth)로 전달받은 값은 Date타입으로 데이터를 받을 수 있는가?
	@GetMapping("/registerByGet01")
	public String registerByGet01(String userId, Date dateOfBirth) {
		log.info("registerByGet01() 실행...!");
		log.info("userId : " + userId);
		// Date 타입의 데이터는 기본적으로 '26/03/29'와 같은 '/'의 형태가 포함된 데이터만 받을 수 있습니다.
		// 하지만, Date타입의 데이터를 직접 받는거 보다 특정 형식을 갖춘 문자열의 날짜 데이터를 받는게 더 효과적!
		log.info("dateOfBirth : " + dateOfBirth);

		return "chapt05/success";
	}

	@PostMapping("/registerByGet02")
	public String registerByGet02(Member member) {
		log.info("registerByGet02() 실행...!");
		log.info("userId : " + member.getUserId());
		log.info("dateOfBirth : " + member.getDateOfBirth());
		return "chapt05/success";
	}

	/*
	 * 5. @DateTimeFormat 어노테이션
	 * 
	 * - @DateTimeFormat 어노테이션의 pattern 속성값에 원하는 날짜형식을 지정할 수 있다.
	 */
	@PostMapping("/registerByGet03")
	public String registerByGet03(String userId, @DateTimeFormat(pattern = "yyyyMMdd") Date dateOfBirth) {
		log.info("registerByGet03() 실행...!");
		log.info("userId : " + userId);
		log.info("dateOfBirth : " + dateOfBirth);
		return "chapt05/success";
	}

	/*
	 * 6. 폼 방식 요청 처리
	 */
	// 1) 폼 텍스트 필드 요소값, 비밀번호 필드 요소값을 기본 자바빈즈 매개변수로 처리한다.
	@PostMapping("/registerMemberUserId")
	public String registerMemberUserId(Member member) {
		log.info("registermemberuserId() 실행....!");
		log.info("member.userId : " + member.getUserId());
		log.info("member.password : " + member.getPassword());
		return "chapt05/success";
	}

	// 2) 폼 라디오 버튼 요소값을 기본 데이터 타입인 문자열 타입 매개변수로 처리한다.
	@PostMapping("/registerRadio")
	public String registerRadio(String gender) {
		log.info("registerRadio() 실행...!");
		log.info("gender : " + gender);
		return "chapt05/success";
	}

	// 3) 폼 셀렉트 박스 요소값을 기본 데이터 타입인 문자열 타입 매개변수로 처리한다.
	@PostMapping("/registerSelect")
	public String registerSelect(String nationality) {
		log.info("registerSelect() 실행...!");
		log.info("nationality : " + nationality);
		return "chapt05/success";
	}

	// 4) 복수 선택이 가능한 폼 셀렉트 박스 요소값을 기본 데이터 타입인 문자열 타입 매개변수,
	// 문자열 배열 타입 매개변수, 문자열 요소를 가진 리스트 컬렉션 타입 매개변수로 처리한다

	@PostMapping("/registerMultiSelect01")
	public String registerMultiSelect01(String cars, String[] carArray, @RequestParam List<String> carList) {
		log.info("registerMultiSelect01() 실행...!");
		log.info("cars : " + cars);
		log.info("carArray : " + carArray);
		if (carArray != null) {
			log.info("carArray.length : " + carArray.length);
			for (int i = 0; i < carArray.length; i++) {
				log.info("cararray[" + i + "] : " + carArray[i]);
			}
		} else {
			log.info("carArray is null");
		}

		// 문자열 요소를 가진 리스트 컬렉션 타입으로 출력
		// 일반적으로 Collection 타입의 데이터는 일반적인 선언으로는 값을 가져올 수 없다.
		// Collection 타입의 데이터를 받아오기 위해서는 @Requestparam 어노테이션을 설정한다.
		log.info("carList : " + carList);
		if (carList != null && carList.size() > 0) {
			log.info("carList.size() : " + carList.size());
			for (int i = 0; i < carList.size(); i++) {
				log.info("carList.get(" + i + ") : " + carList.get(i));
			}
		} else {
			log.info("carList is null");
		}
		return "chapt05/success";
	}

	// 5) 폼 체크박스 요소값을 기본 데이터 타입인 문자열 매개변수, 문자열 배열 타입 매개변수, 문자여 ㄹ요소를 가진 리스트
	// 컬렉션 타입 매개변수로 처리한다.

	@PostMapping("/registerCheckbox01")
	public String registerCheckbox01(String hobby, String[] hobbyArray, @RequestParam List<String> hobbyList) {
		log.info("registerCheckbox01() 실행...1");

		// 기본 문자열 데이터 타입으로 출력
		// 여러개의 체크 된 데이터를 기본 데이터 타입으로 받는 경우 'sports, movie'와 같이 ','를 기준으로
		// 하나의 문자의 값이 들어온다
		log.info("hobby : " + hobby);

		// 문자열 배열 타입으로 출력
		log.info("hobbyArray : " + hobbyArray);
		if (hobbyArray != null) {
			log.info("hobbyArray.length :" + hobbyArray.length);

			for (int i = 0; i < hobbyArray.length; i++) {
				log.info("hobbyArray[" + i + "] : " + hobbyArray[i]);
			}
		} else {
			log.info("hobbyArray is null");
		}

		// 문자열 요소를 가진 리스트 컬렉션 타입으로 출력
		// @RequestParam 어노테이션 없이 List 타입으로 데이터를 받는 경우엔,
		// 'No primary or default constructor found for interface java.util.List]' 에러 발생
		// List 타입으로 받기 위한 기본 또는 고유 생성자를 확인할 수 없어 데이터를 받을 수 없다.
		// 물론 ArrayList 타입으로 받는 경우도 마찬가지이다. 데이터를 바인딩 할 수 없다.
		// 컬렉션 타입은 특수한 경우다 보니 @RequestParam 어노테이션을 이용하는 방법으로 데이터를 받을 수 있다.
		log.info("hobbyLsit : " + hobbyList);
		if (hobbyList != null && hobbyList.size() > 0) {
			log.info("hobbyList.size() : " + hobbyList.size());
			for (int i = 0; i < hobbyList.size(); i++) {
				log.info("hobbyList.get(" + i + ") : " + hobbyList.get(i));
			}
		} else {
			log.info("hobbyList is null");
		}
		return "chapt05/success";
	}

	// 6) 폼 체크박스 요소값을 기본 데이터 타입인 문자열 타입 매개변수, 불리언 타입 매개변수로 처리한다.
	@PostMapping("/registerCheckbox04")
	public String registercheckbox04(String developer, boolean foreigner) {
		log.info("registerCheckbox04() 실행...!");
		// 값이 존재하면 value 속성 안에 들어있는 값이 넘어오고 값이 존재하지 않으면 null이 넘어온다.
		// 이때, null은 받는 데이터 타입 String 타입의 기본 default값이 매핑된다
		log.info("developer : " + developer);
		// 개인정보 동의와 같은 기능(스위칭 역할0을 만들 때 사용합니다.
		// 체크된 값이 존재하면 value 속성에 설정된 true가 넘어오고, 체크된 값이 존재하지 않으면 false가 넘어온다.
		// 여기서도 마찬가지로 true의 반대는 false이지만 클라이언트쪽에서 넘어오느 데이터가 없다면 받는 데이터 타입인
		// boolean의 default값 false가 매핑된다.
		log.info("foreigner : " + foreigner);
		return "chapt05/success";
	}

	// 7) 폼 텍스트 필드 요소값을 중첩된 자바빈즈 매개변수로 처리한다.
	@PostMapping("/registerUserAddress")
	public String regiserUserAddress(Member member) {
		log.info("registerUserAddress() 실행...!");

		Address address = member.getAddress();
		if (address != null) {
			log.info("address.postCode :" + address.getPostCode());
			log.info("address.location :" + address.getLocation());
		} else {
			log.info("address is null");
		}

		log.info("member.postCode : " + member);
		return "chapt05/success";
	}

	// 8) 폼 텍스트 필드 요소값을 중첩된 자바빈즈 매개변수로 처리한다.
	@PostMapping("/registerUserCardList")
	public String regiserUserCardList(Member member) {
		log.info("registerUserAddress() 실행...!");

		List<Card> cardList = member.getCardList();
		if (cardList != null && cardList.size() > 0) {
			log.info("cardList.size : " + cardList.size());
			for (int i = 0; i < cardList.size(); i++) {
				Card card = cardList.get(i);
				log.info("card.no : " + card.getNo());
				log.info("card.validMonth : " + card.getValidMonth());
			}
		} else {
			log.info("cardList is null");
		}
		return "chapt05/success";
	}

	// 9) 폼 텍스트 영역 요소값을 기본 데이터 타입인 문자열 타입 매개변수로 처리한다.
	@PostMapping("/registerTextArea")
	public String registerTextArea(String introduction) {
		log.info("registerTextArea() 실행...!");
		log.info("introduction : " + introduction);
		return "chapt05/success";
	}

	// ----------------- 지금까지 배운거 종합 테스트 -------------------------
	@GetMapping("/test/allForm")
	public String testAllform() {
		log.info("testAllForm() 실행...!");
		return "chapt05/test/allForm";
	}

	@PostMapping("/test/result")
	public String result(Member member, Model model, @RequestParam String name) {

		// 전체 폼 페이지에서 넘겨받은 데이터 모두를 콘솔에 출력해주세요
		// 전달받은 데이터를 chapt05/test 폴더 아래에 있는 result.jsp페이지로 전달해주세요.
		// result 페이지에서 넘긴 모든 데이터를 value에 설정된 영문 값이 아닌 한글로 변환 후 출력해주세요
		// > result.jsp 페이지에서 출력은 JSTL과 EL로 출력해주세요.
		//
		// 현재 메서드인 result() 안에서도 전달받은 모든 데이터를 아래 규격에 맞춰 출력해주세요
		/*
		 * [아래 결과처럼 출력해주세요.]
		 * 
		 * 유저 ID : a001 패스워드 : 1234 이름 : 조현준 E-Mail : wh-guswns123@hanmail.net 생년월일 : 어떤
		 * 날짜 규격이든 날짜 데이터면 됨 성별 : 남자 or 여자 개발자 여부 : 개발자 or 비개발자 외국인 여부 : 외국인 or 내국인 국적 :
		 * 대한민국 or 캐나다 or 호주 소유차량 : 수유차량 없음 or AUDI, BMW or AUDI, BMW, VOLVOL 취미 : 취미 없음
		 * or 운동 영화시청 or 운동 영화시청 음악감상 우편번호 : 123456 주소 : 대전광역시 종구 오류동 112 카드1(번호) :
		 * 1451-1234-1234-1234 카드1(유효년월) : 어떤 날짜 규격이든 날짜 데이터면 됨 카드2(번호) :
		 * 1451-1234-1234-1234 카드2(유효년월) : 어떤 날짜 규격이든 날짜 데이터면 됨 소개 : 반갑습니다!
		 */
		member.setUserName(name);

		if (member.getDeveloper() == "Y") {
			member.setDeveloper("개발자");
		} else {
			member.setDeveloper("비개발자");
		}

		String foreigner = "";
		if (member.isForeigner()) {
			foreigner = "외국인";
		} else {
			foreigner = "내국인";
		}

		if (member.getCarList() == null) {
			List<String> car = new ArrayList<String>();
			car.add("소유차량없음");
			member.setCarList(car);
		}

		if (member.getHobby() == null) {
			member.setHobby("취미없음");
		}

		if (member.getGender().equals("male")) {
			member.setGender("남자");
		} else {
			member.setGender("여자");
		}

		log.info("유저 ID : " + member.getUserId());
		log.info("패스워드 : " + member.getPassword());
		log.info("이름 : " + member.getUserName());
		log.info("이메일 : " + member.getEmail());
		log.info("생년월일 : " + member.getDateOfBirth());
		log.info("성별 : " + member.getGender());
		log.info("개발자 여부 : " + member.getDeveloper());
		log.info("외국인 여부 : " + foreigner);
		log.info("국적 : " + member.getNationality());
		log.info("소유차량 : " + member.getCarList());
		log.info("취미 : " + member.getHobby());
		log.info("우편번호 : " + member.getAddress().getPostCode());
		log.info("주소 : " + member.getAddress().getLocation());
		log.info("카드1번호 : " + member.getCardList().get(0).getNo());
		log.info("카드1유효년월 : " + member.getCardList().get(0).getValidMonth());
		log.info("카드2번호 : " + member.getCardList().get(1).getNo());
		log.info("카드2유효년월 : " + member.getCardList().get(1).getValidMonth());
		log.info("소개 : " + member.getIntroduction());

		return "chapt05/test/result";
	}

	/*
	 * 8. 파일 업로드 폼 방식 요청 처리
	 * 
	 * 파일 업로드를 설정하기 위해서는 form 태그 내, method방식은 'POST'로 설정하고 encType을
	 * 'multipart/form-data'로 설정합니다. 클라이언트에서 서버로 파일 데이터를 전송 시, 스프링 부트 내 내장된 톰캣 서블릿
	 * 컨테이너의 제약 사항을 이용해 검토를 진행합니다. 업로드 가능한 최대 파일 크기를 넘었는지, 요청 전체의 최대 크기를 넘었는ㄴ지 등등
	 * 설정된 제약 사항안에서 검토를 진행합니다. - 파일 업로드 설정 > application.properties 파일 내, 업로드 파일 용량
	 * 설정 - IOUtils 사용과 파일 핸들링을 위한, pom.xml 내 의존 라이브러리 추가 > commons-io,
	 * commons-fileupload 라이브러리 의존 관계 등록 : 해당 라이브러리 파일 업로드시, 필요로 하는 기능을 가지고 있는 객체
	 * 사용을 위함
	 * 
	 * ** 파일 업로드 설정 - max-file-size : 업로드 가능한 최대 파일 크기(기본값은 1MB) - max-request-size
	 * : 요청 전체의 최대 크기(파일+ 파라미터 포함, 기본값은 10MB) - file-size-threshold : 파일이 디스크에 기록되는
	 * 크기 임계값을 지정합니다.(기본값은 0) - location : 업로드 된 파일이 저장될 디렉토리를 지정합니다. 지정하지 않으면 임시
	 * 디렉토리가 사용
	 */
	 
	//1) 파일 업로드 폼 파일 요소값과 텍스트 필드 요소값을 MultipartFile 매개변수와 자바빈즈 매개변수로 처리한다.
	@PostMapping("/registerFile03")
	public String registerFile03(Member member, MultipartFile picture) {
		log.info("registerFile03() 실행...!");
		log.info("userId : " + member.getUserId());
		log.info("password : " + member.getPassword());

		// 기본적으로 파일 데이터를 바인딩 하기 위해서는 MultipartFile 타입으로 데 이터를 바인딩 할 수 있습니다.
		log.info("originaFileName : " + picture.getOriginalFilename()); // 파일명
		log.info("size : " + picture.getSize()); // 파일크기
		log.info("ContentType : " + picture.getContentType()); // 파일 MimeType
		return "chapt05/success";
	}
	
	// 2) 파일 업로드 폼 파일 요소값과 텍스트 필드 요소값을 FileMember 타입의 자바빈즈 매개변수로 처리한다.
	@PostMapping("/registerFile04")
	public String registerFile04(FileMember fileMember) {
		log.info("registerFile04() 실행...!");
		log.info("userId : "   + fileMember.getUserId());
		log.info("password : "  + fileMember.getPassword());

		MultipartFile picture = fileMember.getPicture();

		// 기본적으로 파일 데이터를 바인딩 하기 위해서는 MultipartFile 타입으로 데이터를 바인딩 할 수 있습니다.
		log.info("originalFileName : "  + picture.getOriginalFilename());  // 파일명
		log.info("size : "   + picture.getSize());  // 파일크기
		log.info("ContentType : "  + picture.getContentType()); // 파일 MimeType

		return "chapt05/success";
	}


	// 3)파일업로드 폼 파일 요소값을 여러 개의 MultipartFile매개변수로 처리한다
	@PostMapping("/registerFile05")
	public String registerFile05(
			String userId, String password,
			MultipartFile picture, MultipartFile picture2
			) {
		log.info("registerFile05() 실행...!");
		log.info("userId : " + userId);
		log.info("password : " + password);

		// 기본적으로 파일 데이터를 바인딩 하기 위해서는 MultipartFile 타입으로 데 이터를 바인딩 할 수 있습니다.
		log.info("originaFileName : " + picture.getOriginalFilename()); // 파일명
		log.info("size : " + picture.getSize()); // 파일크기
		log.info("ContentType : " + picture.getContentType()); // 파일 MimeType
		return "chapt05/success";
	}

	// 4)파일업로드 폼 파일 요소값과 텍스트 필드 요소값을 MultipartFile 타입의 요소를 가진 리스트 컬렉션 타입 매개변수로 처리한다
	@PostMapping("/registerFile06")
	public String registerFile06(
			String userId, String password,
			List<MultipartFile> pictureList) {
		// 일반데이터와 파일데이터를 받을 떄, Collection 데이터 타입으로 받을 때 차이가 발생합니다.
		// (객체가 아닌 단일 List 타입으로 받는 경우)
		// 일반 데이터를 Collection 타입으로 받기 위해서는 @RequestParam 어노테이션을 붙여 데이터를 바인딩합니다.
		// 파일 데이터를 Collection 타입으로 받기 위해서는 @RequestParam 어노테이션의 사용 여부와 관계 없이
		// List 컬렉션으로 데이터를 바인딩 할 수 있습니다.
		// 여기서 MultipartFile 타입을 List와 같은 컬렉션으로 받을 때, 클라이언트에서 보내는 name 설정이 중요한
		// 포인트가 됩니다
		// 기본적으로 중첩된 자바빈즈 객체에 데이터를 바인딩 하기 위해서는 List타입에 대해서면 exam[index].field
		// 와 같은 형태로 구성하여 객체에 데이터를 바인딩했습니다.
		// 하지만, 파일 타입에 해당하는 MultipartFile타입인 경우라면 exam의 형태로만 설정 후 전송해야 데이터가
		// 바인딩됩니다.
		// 데이터를 전송했을 떄 보냈던 pictureList[], pictureList[1]과 같이 설정 후 보낸다면 Spring MVC는
		// picureList[0], pictureList[1]과 같은 이름으로 받는것처럼 인식됩니다.
		// 그렇기 때문에  pictureList 이름으로 설정해야만 데이터를 받을 수 있습니다.
		// (파일의 형태가 이러니 꼭 참고!!)
		log.info("registerFile05() 실행...!");
		log.info("userId : " + userId);
		log.info("password : " + password);

		for(int i = 0; i<pictureList.size();i++) {
			MultipartFile picture = pictureList.get(i);
			log.info("originaFileName : " + picture.getOriginalFilename()); // 파일명
			log.info("size : " + picture.getSize()); // 파일크기
			log.info("ContentType : " + picture.getContentType()); // 파일 MimeType
		}
		
		return "chapt05/success";
	}
	
	// 5)여러 개의 파일 업로드 폼 파일 요소값과 텍스트 필드 요소값을 MultiFileMember타입의 자바빈즈 매개변수로 처리한다
	@PostMapping("/registerFile07")
	public String registerFile07(MultiFileMember multiFileMember) {
		log.info("registerFile05() 실행...!");
		// 자바빈즈 클래스 객체 내, Collection 타입으로 받는 경우에는 name의 값을 index처리하거나 하지 않아도
		// 받을 수 있습니다. pictureList or pictureList[0]와 같이 설정ㅎ나다 하더라도 데이터를 바인딩 할 수
		// 있습니다. 자바빈즈 내부 컬렉션은 MultiFileMember 클래스에 필드인 List<MultipartFile> pictureList
		// 로 자바빈즈 바인딩 규칙에 따라 필드명 or 필드명[index] 형태로 찾을 수 있기 떄문입니다. 
		log.info("userId : " + multiFileMember.getUserId());
		log.info("password : " + multiFileMember.getPassword());

		List<MultipartFile> pictureList = multiFileMember.getPictureList();
		
		for(int i = 0; i<pictureList.size();i++) {
			MultipartFile picture = pictureList.get(i);
			log.info("originaFileName : " + picture.getOriginalFilename()); // 파일명
			log.info("size : " + picture.getSize()); // 파일크기
			log.info("ContentType : " + picture.getContentType()); // 파일 MimeType
		}
		
		return "chapt05/success";
	}
}
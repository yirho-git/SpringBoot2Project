package kr.or.ddit.controller.chapt09.item01;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.controller.chapt09.item01.service.IItemService;
import kr.or.ddit.controller.chapt09.item01.service.ItemServiceImpl;
import kr.or.ddit.vo.Item;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/item")
public class chapter09FileUploadController {

    private final ItemServiceImpl itemServiceImpl;	
	/*
	 * 	[ 9장 : 파일업로드 ]
	 * 	1. 파일업로드 설명
	 * 	- 서블릿 3.0에서 지원하는 파일 업로드 기능과 스프링 웹에서 제공하는 컴포넌트를 사용하여 파일을 업로드한다
	 * 	
	 * 		# 파일 업로드 설정
	 * 			
	 * 			1) 서블릿 3.0 이상 지원
	 * 			2) 서블릿 표준 파일 업로드 기능을 활성화
	 * 			3) 스프링 MVC와 연계
	 * 			4) 업로드 된 파일 저장 위치 설정
	 * 
	 * 		# 환경 설정
	 * 			
	 * 			1) 의존 관계 정의
	 * 			- 파일을 처리하기 위해서 의존 라이브러리를 추가한다.
	 * 			> pom.xml commons-io 추가
	 * 			> pom.xml commons-fileupload 추가
	 * 
	 * 			2) application.properties 설정
	 * 			> spring.servlet.multipart.max-file-size=10MB
	 * 			> spring.servlet.multipart.max-request-size=20MB
	 * 			> spring.servlet.multipart.file.size-threshold=20MB
	 * 			
	 * 		# 파일 업로드 경로 설정
	 * 
	 * 			1) 파일 업로드 외부 local 경로 설정
	 * 			- config 패키지 내, FileConfiguration 클래스 생성
	 * 			> 파일업로드 외부 local 경로와 웹 경로를 맵핑하기 위한 설정
	 * 		
	 * 		# 데이터베이스 준비
	 * 			- item 테이블 생성(item, item2, item2_attach)
	 * 
	 * 	2. 이미지 업로드
	 * 	- 한기의 이미지를 업로드 하는 기본 파일 업로드 기능을 구현합니다.
	 * 		
	 * 			# 파일 업로드 구현 설명
	 * 			
	 * 			- 파일업로드 등록 화면 컨트롤러 만들기 (FileUploadController)
	 * 			- 파일업로드 등록 화면 컨트롤러 메소드 만들기 (itemRegisterForm:get)
	 * 			- 파일업로드 등록 화면 만들기 (item/register.jsp)
	 * 
	 * 			- 파일 업로드 목록 화면 컨트롤러 메소드 만들기 (itemList:get)
	 * 			- 파일 업로드 목록 화면 서비스 인터페이스 메소드 만들기
	 * 			- 파일 업로드 목록 화면 서비스 클래스 메소드 만들기
	 * 			- 파일 업로드 목록 화면 Mapper 인터페이스 메소드 만들기
	 * 			- 파일 업로드 목록 화면 Mapper xml 쿼리 만들기
	 * 			- 파일 업로드 목록 화면 만들기 (item/list.jsp)
	 */
	
	// DI 적용
	@Autowired
	private IItemService itemService;
	
	@Value("${kr.or.ddit.upload.path}")
	private String localPath;

    chapter09FileUploadController(ItemServiceImpl itemServiceImpl) {
        this.itemServiceImpl = itemServiceImpl;
    }
	
	// 등록 화면 요청
	@GetMapping("/register")
	public String itemRegisterForm() {
		log.info("itemRegisterForm() 실행...!");
		return "chapt09/item/register";
	}
	
	// 등록 기능 요청
	@PostMapping("/register")
	public String itemRegister(Item item, Model model) throws Exception, Exception {
		log.info("itemRegister() 실행...!");
		// Controller > Service 상품 등록 요청(일반Data + 파일Data)
		MultipartFile file = item.getPicture();
		log.info("fileName: " + file.getOriginalFilename());
		
		// 파일 업로드 진행(uploadFile method)
		// 넘겨받은 파일을 이용하여 파일 업로드를 진행 후 , 업로드 시 생성한 파일명을 응답으로 받아온다.
		// return UUID + "_" + 원본 파일명
		
		String createdFileName = uploadFile(file.getOriginalFilename(), file.getBytes());
		item.setPictureURL(createdFileName);
		itemService.register(item);
		model.addAttribute("msg", "상품 등록이 완료되었습니다.!");
		return "chapt09/item/success";
	}
	
	// 목록 화면 요청
	@GetMapping("/list")
	public String itemList(Model model) {
		log.info("itemList() 실행...!");
		List<Item> itemList = itemService.list();
		model.addAttribute("itemList", itemList);
		return "chapt09/item/list";
	}
	
	// 수정 화면 요청
	@GetMapping("/modify")
	public String itemModifyForm(int itemId, Model model ) {
		log.info("itemModifyForm() 실행...!");
		Item item = itemService.read(itemId);
		model.addAttribute("item",item);
		return "chapt09/item/modify";
	}
	
	// 수정 요청
	@PostMapping("/modify")
	public String itemModify(Item item, Model model ) throws Exception {
		log.info("itemModify() 실행...!");
		MultipartFile file = item.getPicture();
		
		if(file!=null && file.getSize()>0) {
			log.info("fileName : " + file.getOriginalFilename());
			
			String createFileName = uploadFile(file.getOriginalFilename(), file.getBytes());
			item.setPictureURL(createFileName);
		}
		
		itemService.modify(item);
		model.addAttribute("msg", "수정이 완료되었습니다.");
		return "chapt09/item/success";
	}
	
	// 삭제 화면 요청
	@GetMapping("/remove")
	public String itemRemoveForm(int itemId, Model model) {
		Item item =  itemService.read(itemId);
		model.addAttribute("item", item);
		return "chapt09/item/remove";
	}
	
	// 삭제 기능 요청
	@PostMapping("/remove")
	public String itemRemove(int itemId, Model model) {
		itemService.remove(itemId);
		model.addAttribute("msg", "삭제 완료");
		return "chapt09/item/success";
	}
	
	// 썸네일 이미지 요청
	@ResponseBody
	@GetMapping("/display")
	public ResponseEntity<byte[]> display(int itemId) throws Exception{
		InputStream in = null;
		ResponseEntity<byte[]> entity = null;
		
		String fileName = itemService.getPicture(itemId);
		log.info("# fileName : " + fileName);
		
		try {
			// 확장자 추출
			String formatName = fileName.substring(fileName.lastIndexOf(".") + 1);
			MediaType mType =  getMediaType(formatName); // 추출한 확장자로 마임타입 설정
			
			HttpHeaders headers = new HttpHeaders();
			in = new FileInputStream(localPath + File.separator + fileName);
			if(mType != null) {
				headers.setContentType(mType);
			}
			entity = new ResponseEntity<byte[]>(IOUtils.toByteArray(in), headers, HttpStatus.CREATED);
			
		}catch(Exception e) {
			e.printStackTrace();
			entity = new ResponseEntity<byte[]>(HttpStatus.BAD_REQUEST);
			
		}finally {
			in.close();
		}
		return entity;
	}
	
	private MediaType getMediaType(String formatName) {
		if(formatName != null) {
			if(formatName.toUpperCase().equals("JPG")) {
				return MediaType.IMAGE_JPEG;
			}
			if(formatName.toUpperCase().equals("PNG")) {
				return MediaType.IMAGE_PNG;
			}
			if(formatName.toUpperCase().equals("GIF")) {
				return MediaType.IMAGE_GIF;
			}
		}
		return null;
	}

	// 파일 업로드 함수
	private String uploadFile(String originalFilename, byte[] bytes) throws Exception {
		// 수 많은 사람들이 한 공간에 파일을 업로드 시, 누군가의 파일은 이미 있는 이름을 사용할 수 있습니다.
		// 그렇기 때문에, 파일명은 중복되지 않도록 데이터 관리를 해주어야 합니다.
		// 그래서 중복된 파일명을 만들지 않도록 UUID를 활용합니다.
		UUID uuid = UUID.randomUUID();	// UUID 파일명을 생성
		String createdFilename = uuid + "_" + originalFilename; // UUID_원본 파일명
		
		// Local 경로로 설정한 localPath 변수를 활용하여 폴더 생성을 진행합니다.(C:/upload)
		// 서버 업로드 경로에 폴더가 존재하지 않을 때 새로 생성합니다.
		File file = new File(localPath);
		if(!file.exists()) {
			file.mkdirs();
		}
		
		// 파일 업로드 경로
		// 파일 업로드를 진행하기 위한 경로 설정에는 여러가지 방법이 존재하지만, 대표적인 방법 두가지를 살펴보도록 합시다.
		// 1) 첫번쨰는 서버 업로드 경로에 파일 업로드하는 방법입니다.
		// 서버 업로드 경로를 Root('/')의 'resources/upload' 폴더 경로로 설정했다고 가정한다면,
		// Source Package에 해당하는 resources/upload 폴더 경로로 파일이 업로드 되지만, BOOT에서는
		// 설정 경로가 조금 달라집니다. 서버 업로드 경로는 서버가 배포되어 동작하는 위치인 .metadata/.plugins로
		// 시작하는 경로로 이어진 경로의 upload폴더 안에 파일이 생길것 같지만, 실제로는 workspace/내프로젝트/webapp/
		// resources/upload로 파일 복사가 이뤄집니다.
		//
		// 2)외부 Local 경로에 파일 업로드 하는 방법입니다.
		// C:/upload 경로를 업로드 경로로 설정했다고 가정한다면, 파일 업로드시, 해당 경로에 파일이 복사될 것입니다.
		// 이때, 외부 Local경로는 웹 상에서 접근이 불가능합니다. 그렇기 떄문에 외부 local경로를 웹 상에서 접속이 가능하도록
		// 설정이 필요합니다.
		// 해당설정은 @Configuration 어노테이션과 WebMvConfigurer 객체를 상속받은 해당 클래스의
		// addResourceHandlers() 메소드를 재정의하여 설정할 수 있습니다. C:/upload 폴더 경로를 웹 상에서는
		// /upload/xxxx.jpg 와 같은 요청으로 파일에 접근할 수 있습니다.
		File target = new File(localPath, createdFilename);
		FileCopyUtils.copy(bytes, target);
		
		return createdFilename;
	}
	
	
}

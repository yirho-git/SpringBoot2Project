package kr.or.ddit.controller.chapt05;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import kr.or.ddit.vo.test.TestMemberVO;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/chapt05/test02")
public class Chapter05TestController {
	
	@GetMapping("/form")
	public String testForm() {
		return "chapt05/test02/form";
	}
	
	@PostMapping("/insert")
	public String testInsert(TestMemberVO memberVO, Model model) {
		
		
		log.info(memberVO.getAttachList().toString());
//		List<MultipartFile> attachList = memberVO.getAttachList();
		String path="D:\\upload";
		// , : 파일 세퍼레이터
		MultipartFile multipartFile = memberVO.getProfImg();
		File file = new File(path,multipartFile.getOriginalFilename());
		try {
			multipartFile.transferTo(file);
		} catch (IllegalStateException | IOException e) {
			e.printStackTrace();
		}
		
//		for(MultipartFile att : attachList) {
//			log.info("originaFileName : " + att.getOriginalFilename()); // 파일명
//			log.info("size : " + att.getSize()); // 파일크기
//			log.info("ContentType : " + att.getContentType()); // 파일 MimeType
//		}
		
		model.addAttribute("memberVO", memberVO);
		return "chapt05/test02/result";
	}
	
	// ------------------ 비동기 테스트 --------------------------
	@GetMapping("/ajaxForm")
	public String testAjaxForm() {
		return "chapt05/test02/ajaxForm";
	}
	
	@PostMapping(value="/upload", produces="application/json;charset=utf-8")
	public ResponseEntity<Map<String, Object>> testUpload(MultipartFile file) {
		Map<String, Object> param = new HashMap<>();
		param.put("code", HttpStatus.OK);
		param.put("fileName", file.getOriginalFilename());
		param.put("fileSize", file.getSize());
		param.put("contentType", file.getContentType());
		return new ResponseEntity<Map<String,Object>>(param,HttpStatus.OK);
	}
	// ------------------ 비동기 테스트 직접--------------------------
	private List<String> imageList;
	@PostConstruct
	public void init() {
		String[] imageFileName = {
			"audi01.png",
			"audi02.png",
			"audi03.png",
			"audi04.png",
			"bmw.png",
			"bmw01.jpg",
			"bmw02.jpg",
			"bmw03.jpg",
			"bmw04.jpg",
			"bmw05.jpg",
			"gif01.gif",
			"gif02.gif",
			"gif03.gif",
			"gif04.gif",
			"jeep01.jpg",
			"jeep02.jpg",
			"jeep03.jpg",
			"jeep04.jpg",
			"jeep05.jpg",
			"jeep06.jpg"
		};
		
		imageList = new ArrayList<>();
		for(int i = 0; i < imageFileName.length; i++) {
			imageList.add(imageFileName[i]);
		}
	}
	
	@GetMapping("/ajaxForm2")
	public String testAjaxForm2(Model model) {
		model.addAttribute("imageFileList", imageList);
		
		return "/chapt05/test02/ajaxForm2";
	}

	
	@GetMapping("/ajaxFilter")
	@ResponseBody
	public Map<String,Object> ajaxFilter(String filterType){
		List<String> filtered = new ArrayList<>();
		
		for(String file : imageList) {
			String ext = file.substring(file.lastIndexOf(".")+1).toLowerCase();
			
			if(filterType.equals("all") || ext.equals(filterType)) {
				filtered.add(file);
			}
		}
		
		Map<String, Object> result = new HashMap<>();
		result.put("status", "OK");
		result.put("data", filtered);
		
		return result;
	}
}

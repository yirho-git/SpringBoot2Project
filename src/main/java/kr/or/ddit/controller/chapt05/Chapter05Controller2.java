package kr.or.ddit.controller.chapt05;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/ch")
public class Chapter05Controller2 {

	@GetMapping("/test/allForm")
	public String testAllForm() {
		log.info("테스트 폼");
		return "chapt05/test/allForm2";
	}
	
	@PostMapping("/test/result2")
	public String result() {
		
		return "chapt05/test/result2";
	}
}

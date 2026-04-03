package kr.or.ddit.controller.my.board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import kr.or.ddit.controller.my.board.service.IMyService;
import kr.or.ddit.vo.crud.Board;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/my")
public class MyboardController {

	@Autowired
	private IMyService service;

	// 목록 페이지 요청
	@GetMapping("/board/list")
	public String getBoardList(Model model) {
		List<Board> boardList = service.getList();
		model.addAttribute("boardList", boardList);
		return "/myView/test01/list";
	}

	// 등록 페이지 요청
	@GetMapping("/board/register")
	public String boardRegisterForm() {
		return ("/myView/test01/register");
	}

	// 등록 요청
	@PostMapping("/board/register")
	public String boardRegister(Board board, Model model) {
		int rst = service.insert(board);
		if (rst > 0) {
			model.addAttribute("msg", "등록 성공");
			return "/myView/test01/success";
		} else {
			model.addAttribute("msg", "등록 실패");
			return "/myView/test01/success";
		}
	}

}

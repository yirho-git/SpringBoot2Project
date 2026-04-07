package kr.or.ddit.controller.chapt11.notice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/security/notice")
public class SecurityNoticeController {

    // 목록화면
    @PreAuthorize("permitAll()")
    @GetMapping("/list")
    public String noticeList(){
        return "chapt11/notice/list";
    }

    // 등록화면
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/register")
    public String noticeRegister(){
        return "chapt11/notice/register";
    }
}

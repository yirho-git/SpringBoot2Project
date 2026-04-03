package kr.or.ddit.vo.test;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.vo.Address;
import lombok.Data;

@Data
public class TestMemberVO {
	private MultipartFile profImg;
	private String id;
	private String pw;
	private String name;
	private String gender;
	private String tel1;	
	private String tel2;	
	private String tel3;
	private String email;
	private Address address;
	private String introduce;
	private List<MultipartFile> attachList;
}

package kr.or.ddit.vo;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class Member {
	private String userId;
	private String userName;
	private String password;
	private int coin;
	private Date dateOfBirth;
	private String email;
	private String gender;
	private boolean foreigner;
	private String developer;
	private String nationality;
	private Address address;
	private String hobby;
	private List<String> carList;
	private String[] hobbyArray;
	private List<String> hobbyList;
	private List<Card> cardList;
	
	private String introduction;
	private String birthDay;
	
}

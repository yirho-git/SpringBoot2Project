package kr.or.ddit.controller.chapt11.mapper;

import kr.or.ddit.vo.crud.CrudMember;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ISecMemberMapper {

    CrudMember readByUserInfo(String username);
}

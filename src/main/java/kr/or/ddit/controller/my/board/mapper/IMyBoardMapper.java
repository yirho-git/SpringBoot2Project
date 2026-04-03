package kr.or.ddit.controller.my.board.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.crud.Board;

@Mapper
public interface IMyBoardMapper {

	public List<Board> getList();

	public int insert(Board board);
}

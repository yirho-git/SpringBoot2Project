package kr.or.ddit.controller.my.board.service;

import java.util.List;

import kr.or.ddit.vo.crud.Board;


public interface IMyService {

	public List<Board> getList();

	public int insert(Board board);

}

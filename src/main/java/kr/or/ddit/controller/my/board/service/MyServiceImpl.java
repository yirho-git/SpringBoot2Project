package kr.or.ddit.controller.my.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.controller.my.board.mapper.IMyBoardMapper;
import kr.or.ddit.vo.crud.Board;

@Service
public class MyServiceImpl implements IMyService {

	@Autowired
	private IMyBoardMapper mapper;
	
	@Override
	public List<Board> getList() {
		return mapper.getList();
	}

	@Override
	public int insert(Board board) {
		return mapper.insert(board);
	}
	
}

package kr.or.ddit.controller.chapt08.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.controller.chapt08.board.mapper.IBoardMapper;
import kr.or.ddit.vo.crud.Board;

// 시스템은 @Service 어노테이션을 보고서 "너 서비스구나?" 하면서 서비스가 할 수 있는 일을
// 하도록 빈 등록 처리합니다.

@Service
public class BoardServiceImpl implements IBoardService {

	// DI 적용
	@Autowired
	private IBoardMapper mapper;

	
	
	@Override
	public List<Board> search(Board board) {
		return mapper.search(board);
	}

	@Override
	public void delete(int boardNo) {
		mapper.delete(boardNo);
	}

	@Override
	public void modify(Board board) {
		mapper.modify(board);
	}

	@Override
	public Board read(int boardNo) {
		return mapper.read(boardNo);
	}

	@Override
	public List<Board> list() {
		// Service > Mapper 호출
		return mapper.list();
	}

	@Override
	public void register(Board board) {
		// Service > Mapper 호출
		mapper.create(board);

	}
}

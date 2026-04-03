package kr.or.ddit.controller.chapt09.item02.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.controller.chapt09.item02.mapper.IItemMapper2;
import kr.or.ddit.vo.Item2;

@Service
public class ItemServiceImpl2 implements IItemService2{
	
	@Autowired
	private IItemMapper2 mapper;
	
	@Override
	public void register(Item2 item) {
		// Item 테이블에 데이터를 등록
		mapper.create(item);
		
		// 전달받은 파일 목록을 이용한 Item_Attach테이블에 데이터를 등록
		String[] files = item.getFiles();
		
		if(files==null) {
			return;
		}
		
		for(String fileName : files) {
			mapper.addAttach(fileName);
		}
	}

	@Override
	public List<Item2> list() {
		return mapper.list();
	}

	@Override
	public Item2 read(int itemId) {
		return mapper.read(itemId);
	}

	@Override
	public @Nullable List<String> getAttach(int itemId) {
		return mapper.getAttach(itemId);
	}

	@Override
	public void modify(Item2 item) {
		mapper.modify(item);
		
		int itemId = item.getItemId();
		mapper.deleteAttach(itemId);
		
		String[] files = item.getFiles();
		if(files == null) {
			return;
		}
		
		for(String fileName : files) {
			mapper.replaceAttach(fileName, itemId);
		}
		
	}
	
}

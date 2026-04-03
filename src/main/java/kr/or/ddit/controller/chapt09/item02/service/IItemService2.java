package kr.or.ddit.controller.chapt09.item02.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import kr.or.ddit.vo.Item2;

public interface IItemService2 {

	void register(Item2 item);

	List<Item2> list();

	Item2 read(int itemId);

	@Nullable
	List<String> getAttach(int itemId);

	void modify(Item2 item);

}

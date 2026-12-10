package br.dev.hygino.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IService<I, O> {
	O insert(I dto);

	O update(Long id, I dto);

	O findById(Long id);

	List<O> getList();

	Page<O> getPage(Pageable pageable, String name);

	void remove(Long id);
}

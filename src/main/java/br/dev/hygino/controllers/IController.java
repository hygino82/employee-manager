package br.dev.hygino.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface IController<I, O> {
    ResponseEntity<O> insert(I dto);

    ResponseEntity<O> update(Long id, I dto);

    ResponseEntity<O> findById(Long id);

    ResponseEntity<List<O>> getList();

    ResponseEntity<Page<O>> getPage(Pageable pageable, String name);

    ResponseEntity<Void> remove(Long id);
}

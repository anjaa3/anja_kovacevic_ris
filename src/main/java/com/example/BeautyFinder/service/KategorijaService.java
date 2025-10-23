package com.example.BeautyFinder.service;

import com.example.BeautyFinder.model.Kategorija;
import java.util.List;
import java.util.Optional;

public interface KategorijaService {
	List<Kategorija> findAll();

	Optional<Kategorija> findById(Long id);

	Kategorija save(Kategorija kategorija);

	void deleteById(Long id);
}
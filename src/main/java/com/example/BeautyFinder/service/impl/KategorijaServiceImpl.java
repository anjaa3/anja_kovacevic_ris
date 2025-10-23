package com.example.BeautyFinder.service.impl;

import com.example.BeautyFinder.model.Kategorija;
import com.example.BeautyFinder.repository.KategorijaRepository;
import com.example.BeautyFinder.service.KategorijaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KategorijaServiceImpl implements KategorijaService {

	@Autowired
	private KategorijaRepository kategorijaRepository;

	@Override
	public List<Kategorija> findAll() {
		return kategorijaRepository.findAll();
	}

	@Override
	public Optional<Kategorija> findById(Long id) {
		return kategorijaRepository.findById(id);
	}

	@Override
	public Kategorija save(Kategorija kategorija) {
		return kategorijaRepository.save(kategorija);
	}

	@Override
	public void deleteById(Long id) {
		kategorijaRepository.deleteById(id);
	}
}
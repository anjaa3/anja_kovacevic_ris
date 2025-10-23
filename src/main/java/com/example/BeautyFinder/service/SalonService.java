package com.example.BeautyFinder.service;

import com.example.BeautyFinder.model.Salon;
import java.util.List;
import java.util.Optional;

public interface SalonService {
	List<Salon> findAll();

	Optional<Salon> findById(Long id);

	Salon save(Salon salon);

	void deleteById(Long id);

	List<Salon> search(String grad, Long kategorijaId);
}
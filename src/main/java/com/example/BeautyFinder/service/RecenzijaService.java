package com.example.BeautyFinder.service;

import com.example.BeautyFinder.model.Recenzija;
import java.util.List;
import java.util.Optional;

public interface RecenzijaService {
	List<Recenzija> findBySalonId(Long salonId);

	List<Recenzija> findByKorisnikId(Long korisnikId);

	Recenzija save(Recenzija recenzija);

	Optional<Recenzija> findById(Long id);

	void deleteById(Long id);

	Double getAverageRatingForSalon(Long salonId);
}
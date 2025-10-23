package com.example.BeautyFinder.service.impl;

import com.example.BeautyFinder.model.Recenzija;
import com.example.BeautyFinder.model.Salon;
import com.example.BeautyFinder.repository.RecenzijaRepository;
import com.example.BeautyFinder.repository.SalonRepository;
import com.example.BeautyFinder.service.RecenzijaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecenzijaServiceImpl implements RecenzijaService {

	@Autowired
	private RecenzijaRepository recenzijaRepository;

	@Autowired
	private SalonRepository salonRepository; // Treba nam da nađemo salon

	@Override
	public List<Recenzija> findBySalonId(Long salonId) {
		Salon salon = salonRepository.findById(salonId).orElse(null);
		if (salon != null) {
			return recenzijaRepository.findBySalon(salon);
		}
		return List.of();
	}

	@Override
	public List<Recenzija> findByKorisnikId(Long korisnikId) {
		return recenzijaRepository.findByKorisnikId(korisnikId);
	}

	@Override
	public Recenzija save(Recenzija recenzija) {
		return recenzijaRepository.save(recenzija);
	}

	@Override
	public Optional<Recenzija> findById(Long id) {
		return recenzijaRepository.findById(id);
	}

	@Override
	public void deleteById(Long id) {
		recenzijaRepository.deleteById(id);
	}

	@Override
	public Double getAverageRatingForSalon(Long salonId) {
		Salon salon = salonRepository.findById(salonId).orElse(null);
		if (salon != null) {
			Double avg = recenzijaRepository.findAverageRatingBySalon(salon);
			return (avg != null) ? avg : 0.0;
		}
		return 0.0;
	}
}
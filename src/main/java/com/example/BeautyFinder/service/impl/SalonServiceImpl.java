package com.example.BeautyFinder.service.impl;

import com.example.BeautyFinder.model.Kategorija;
import com.example.BeautyFinder.model.Salon;
import com.example.BeautyFinder.repository.KategorijaRepository;
import com.example.BeautyFinder.repository.SalonRepository;
import com.example.BeautyFinder.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalonServiceImpl implements SalonService {

	@Autowired
	private SalonRepository salonRepository;

	@Autowired
	private KategorijaRepository kategorijaRepository;

	@Override
	public List<Salon> findAll() {
		return salonRepository.findAll();
	}

	@Override
	public Optional<Salon> findById(Long id) {
		return salonRepository.findById(id);
	}

	@Override
	public Salon save(Salon salon) {
		return salonRepository.save(salon);
	}

	@Override
	public void deleteById(Long id) {
		salonRepository.deleteById(id);
	}

	@Override
	public List<Salon> search(String grad, Long kategorijaId) {

		boolean imaGrad = (grad != null && !grad.trim().isEmpty());
		boolean imaKategoriju = (kategorijaId != null);

		if (imaGrad && imaKategoriju) {
			Kategorija kat = kategorijaRepository.findById(kategorijaId).orElse(null);
			if (kat != null) {
				return salonRepository.findByGradAndKategorijeContains(grad, kat);
			}
		} else if (imaGrad) {
			return salonRepository.findByGrad(grad);
		} else if (imaKategoriju) {
			Kategorija kat = kategorijaRepository.findById(kategorijaId).orElse(null);
			if (kat != null) {
				return salonRepository.findByKategorijeContains(kat);
			}
		}

		return salonRepository.findAll();
	}
}
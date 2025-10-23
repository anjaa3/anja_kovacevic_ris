package com.example.BeautyFinder.controller;

import com.example.BeautyFinder.model.Recenzija;
import com.example.BeautyFinder.model.Salon;
import com.example.BeautyFinder.service.KategorijaService;
import com.example.BeautyFinder.service.RecenzijaService;
import com.example.BeautyFinder.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class SalonController {

	private static final String ID2 = "id";

	@Autowired
	private SalonService salonService;

	@Autowired
	private KategorijaService kategorijaService;

	@Autowired
	private RecenzijaService recenzijaService;

	@GetMapping("/saloni")
	public String listSaloni(@RequestParam(required = false) String grad,
			@RequestParam(required = false) Long kategorijaId, Model model) {

		List<Salon> saloni = salonService.search(grad, kategorijaId);

		model.addAttribute("saloni", saloni);
		model.addAttribute("kategorije", kategorijaService.findAll());

		model.addAttribute("selectedGrad", grad);
		model.addAttribute("selectedKategorijaId", kategorijaId);

		return "lista_salona";
	}

	@GetMapping("/salon/{id}")
	public String salonDetails(@PathVariable(ID2) Long id, Model model) {

		Optional<Salon> salonOpt = salonService.findById(id);

		if (salonOpt.isPresent()) {
			Salon salon = salonOpt.get();
			List<Recenzija> recenzije = recenzijaService.findBySalonId(id);
			Double prosecnaOcena = recenzijaService.getAverageRatingForSalon(id);

			model.addAttribute("salon", salon);
			model.addAttribute("recenzije", recenzije);
			model.addAttribute("prosecnaOcena", prosecnaOcena);

			model.addAttribute("novaRecenzija", new Recenzija());

			return "detalji_salona";
		} else {
			return "redirect:/saloni";
		}
	}
}
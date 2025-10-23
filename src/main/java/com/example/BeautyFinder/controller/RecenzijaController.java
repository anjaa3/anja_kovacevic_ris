package com.example.BeautyFinder.controller;

import com.example.BeautyFinder.model.Korisnik;
import com.example.BeautyFinder.model.Recenzija;
import com.example.BeautyFinder.model.Salon;
import com.example.BeautyFinder.service.KorisnikService;
import com.example.BeautyFinder.service.RecenzijaService;
import com.example.BeautyFinder.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/recenzija")
public class RecenzijaController {

	private static final String SALON_ID = "salonId";

	@Autowired
	private RecenzijaService recenzijaService;

	@Autowired
	private KorisnikService korisnikService;

	@Autowired
	private SalonService salonService;

	@PostMapping("/dodaj/{salonId}")
	public String saveRecenzija(@PathVariable(SALON_ID) Long salonId,
			@ModelAttribute("novaRecenzija") Recenzija recenzija, Authentication authentication) {

		String username = authentication.getName();
		Korisnik korisnik = korisnikService.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen"));

		Optional<Salon> salonOpt = salonService.findById(salonId);
		if (salonOpt.isEmpty()) {
			return "redirect:/?error=SalonNotFound";
		}
		Salon salon = salonOpt.get();

		recenzija.setKorisnik(korisnik);
		recenzija.setSalon(salon);

		recenzijaService.save(recenzija);

		return "redirect:/salon/" + salonId;
	}

}
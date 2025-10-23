package com.example.BeautyFinder.controller;

import com.example.BeautyFinder.model.Korisnik;
import com.example.BeautyFinder.model.Recenzija;
import com.example.BeautyFinder.service.KorisnikService;
import com.example.BeautyFinder.service.RecenzijaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class KorisnikController {

	@Autowired
	private KorisnikService korisnikService;

	@Autowired
	private RecenzijaService recenzijaService;

	@GetMapping("/moj-profil")
	public String showMyProfile(Model model, Authentication authentication) {

		String username = authentication.getName();
		Korisnik korisnik = korisnikService.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen"));

		List<Recenzija> mojeRecenzije = recenzijaService.findByKorisnikId(korisnik.getId());

		model.addAttribute("korisnik", korisnik);
		model.addAttribute("recenzije", mojeRecenzije);

		return "moj_profil";
	}
}
package com.example.BeautyFinder.controller;

import com.example.BeautyFinder.model.Korisnik;
import com.example.BeautyFinder.service.KorisnikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

	private static final String KORISNIK2 = "korisnik";
	@Autowired
	private KorisnikService korisnikService;

	@GetMapping("/login")
	public String showLoginForm(@RequestParam(required = false) String error,
			@RequestParam(required = false) String logout, Model model) {

		if (error != null) {
			model.addAttribute("errorMessage", "Pogrešno korisničko ime ili lozinka.");
		}
		if (logout != null) {
			model.addAttribute("logoutMessage", "Uspešno ste se odjavili.");
		}

		return "login";
	}

	@GetMapping("/registracija")
	public String showRegistrationForm(Model model) {
		model.addAttribute(KORISNIK2, new Korisnik());
		return "registracija";
	}

	@PostMapping("/registracija")
	public String registerUser(@ModelAttribute(KORISNIK2) Korisnik korisnik, Model model) {

		if (korisnikService.findByUsername(korisnik.getUsername()).isPresent()) {
			model.addAttribute("errorMessage", "Korisničko ime već postoji!");
			return "registracija";
		}

		korisnik.setUloga("ROLE_KORISNIK");

		korisnikService.save(korisnik);

		return "redirect:/login?registrationSuccess=true";
	}
}